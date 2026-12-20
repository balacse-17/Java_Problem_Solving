package Day2;

class Solution {
    public int subtractProductAndSum(int n) {
        int sum = 0;
        int res = 1;
        while(n!=0){
            int x = n%10;
            sum+=x;
            res*=x;
            n/=10;
        }
        return res-sum;
    }
}
