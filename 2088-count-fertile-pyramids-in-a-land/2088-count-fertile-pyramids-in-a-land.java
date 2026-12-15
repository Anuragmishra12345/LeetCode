class Solution {
    int[][] dp;
    int m;
    int n;
    public int countPyramids(int[][] grid) {
        int count=0;
        m=grid.length;
        n=grid[0].length;
        dp=new int[m][n];

        for(int[] d:dp) Arrays.fill(d,-1);

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==0) continue;
                count+=solver(grid,i,j,1)-1;
            }
        }

        for(int[] d:dp) Arrays.fill(d,-1);

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]==0) continue;
                count+=solver(grid,i,j,-1)-1;
            }
        }
        return count;
    }

    int solver(int[][] grid, int i, int j, int dir){
        if(i<0 || j<0 || i>=m || j>=n || grid[i][j]==0) return 0;

        if(dp[i][j]!=-1) return dp[i][j];

        int left=solver(grid,i+dir,j-1,dir);
        int middle=solver(grid,i+dir,j,dir);
        int right=solver(grid,i+dir,j+1,dir);

        return dp[i][j]=1+Math.min(right,Math.min(left,middle));
    }
}