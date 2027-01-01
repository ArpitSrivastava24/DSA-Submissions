class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int col=matrix[0].length-1;
        int row=matrix.length;
        int targetRow=0;
        for(int i=0;i<row;i++){
            if(matrix[i][col]>=target && matrix[i][0]<=target){
                targetRow=i;
                break;
            }
        }
        for(int i=0;i<=col;i++){
            if(matrix[targetRow][i]==target){
                return true;
            }
        }
        return false;
    }
}
