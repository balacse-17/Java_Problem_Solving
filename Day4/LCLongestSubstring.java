package Day4;
import java.util.*;

class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set = new HashSet<>();
        int n = s.length();
        int left = 0;
        int len = 0;
        int right = 0;
        int max = 0;
        while(right<n){
            if(set.contains(s.charAt(right))){
                set.remove(s.charAt(left));
                left++;
                if(max<len){
                    max = len;
                }
                len--;
            }
            else{
                set.add(s.charAt(right));
                right++;
                len++;
            }
        }
        if(max<len){
            max = len;
        }
        return max;
    }
}