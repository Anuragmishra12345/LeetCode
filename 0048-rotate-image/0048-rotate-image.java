class Solution {
    public void rotate(int[][] matrix) {
        
        for(int i=0;i<matrix.length;i++){
            for(int j=i+1;j<matrix.length;j++){
                matrix[j][i]=matrix[j][i]+matrix[i][j];
                matrix[i][j]=matrix[j][i]-matrix[i][j];
                matrix[j][i]=matrix[j][i]-matrix[i][j];
            }
        }
        for(int i=0;i<matrix.length;i++){
            int left=0;int right=matrix.length-1;
            while(left<right){
                matrix[i][right]=matrix[i][right]+matrix[i][left];
                matrix[i][left]=matrix[i][right]-matrix[i][left];
                matrix[i][right]=matrix[i][right]-matrix[i][left];
                left++;
                right--;
            }
        }
    }
}