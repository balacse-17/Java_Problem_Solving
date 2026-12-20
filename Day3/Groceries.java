package Day3;

class Solution {
    public int compute(int n, int x, int[] a, int[] b) {
        int sum = 0;
        for(int i=0;i<n;i++){
            if(x<=a[i]){
                sum+=b[i];
            }
        }
        return sum;
        
    }
}
