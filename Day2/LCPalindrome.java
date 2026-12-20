package Day2;

class Solution {
    public boolean isPalindrome(int x) {
        int num = 0;
        int temp = x;
        if(x<0){
            return false;
        }
        while(x!=0){
            int y = x%10;
            num = num*10+y;
            x/=10;
        }
        if(temp == num){
            return true;
        }
        else{
            return false;
        }
    }
}