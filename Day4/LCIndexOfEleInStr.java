package Day4;

class Solution {
    public int strStr(String haystack, String needle) {
        boolean occ = false;
        for(int i = 0;i<=haystack.length()-needle.length();i++){
            int n=i;
            occ =true;
            for(int j=0;j<needle.length();j++){
                if(haystack.charAt(n) == needle.charAt(j)){
                    n++;
                }
                else{
                    occ = false;
                    break;
                }
            }
            if(occ){
                return i;
            }
        }
        return -1;
    }
}
