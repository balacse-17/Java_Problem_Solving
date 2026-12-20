package Day2;

class Solution {
    public boolean isHappy(int n) {
        int res = 0;
        while(n!=0){
            int x=n%10;
            res+=x*x;
            n/=10;
            if(n==0 && res>9){
                n = res;
                res = 0;
            }
        }
        if(res==1 || res==7){
            return true;
        }
        return false;
    }
}