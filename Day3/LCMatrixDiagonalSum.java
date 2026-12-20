package Day3;

class Solution {
    public int diagonalSum(int[][] mat) {
        if(mat.length != mat[0].length){
            return 0;
        }
        int sum = 0;
        for(int i=0;i<mat.length;i++){
            sum+=mat[i][i];
        }
        int i=0;
        while(i<mat.length){
            if(i == mat.length - 1 -i){
                i++;
                continue;
            }
            sum+=mat[i][mat.length - 1 - i];
            i++;
        }
        return sum;
    }
}
