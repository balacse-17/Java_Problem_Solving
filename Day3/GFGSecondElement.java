package Day3;

import java.util.*;
class Solution {
    public int getSecondLargest(int[] arr) {
        Arrays.sort(arr);
        int n = arr.length-1;
        int t = 1;
        while(arr[n]==arr[n-t]){
            t++;
            if(t>n){
                return -1;
            }
        }
        return arr[n-t];
    }
}
