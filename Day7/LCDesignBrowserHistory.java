package Day7;

class BrowserHistory {
    String[] homepage = new String[5001];
    int top = -1;
    int cur = -1;

    public BrowserHistory(String homepage) {
        this.homepage[++top] = homepage;
        cur++;
    }

    public void visit(String url) {
        homepage[++cur] = url;
        top = cur;
    }

    public String back(int steps) {
        cur = Math.max(0, cur - steps);
        return homepage[cur];
    }

    public String forward(int steps) {
        cur = Math.min(top, cur + steps);
        return homepage[cur];
    }
}

/**
 * Your BrowserHistory object will be instantiated and called as such:
 * BrowserHistory obj = new BrowserHistory(homepage);
 * obj.visit(url);
 * String param_2 = obj.back(steps);
 * String param_3 = obj.forward(steps);
 */