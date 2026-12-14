class Solution {
    public int countPyramids(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        if(m<2 || n<3){
            return 0;
        }
        int total=0;
        int down[][]=new int[m][n];
        for(int r=m-1;r>=0;r--){
            for(int c=0;c<n;c++){
                if(grid[r][c]==0){
                    continue;
                }
                if(r==m-1 || c==0 || c==n-1){
                    down[r][c]=1;
                }
                else{
                    down[r][c]=1+Math.min(down[r+1][c],Math.min(down[r+1][c+1],down[r+1][c-1]));
                    total+=down[r][c]-1;
                }
            }
        }
        int up[][]=new int[m][n];
        for(int r=0;r<m;r++){
            for(int c=0;c<n;c++){
                if(grid[r][c]==0){
                    continue;
                }
                if(r==0 || c==0 || c==n-1){
                    up[r][c]=1;
                }
                else{
                    up[r][c]=1+Math.min(up[r-1][c],Math.min(up[r-1][c-1],up[r-1][c+1]));
                    total+=up[r][c]-1;
                }
            }
        }
        return total;
    }
}