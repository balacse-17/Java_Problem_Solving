package Day3;

class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k=k%n;
        int[] temp = new int[n];
        int i=0;
        int j=n-k;
        while(j<n){
            temp[i] = nums[j];
            i++;j++;
        }
        for(j=0;j<n-k;j++){
            temp[i] = nums[j];
            i++;
        }
        for(j=0;j<n;j++){
            nums[j] = temp[j];
        }
    }
}
