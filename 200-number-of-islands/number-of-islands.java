class Solution {
    private void dfs(char[][] grid,boolean[][] vis,int i,int j) {
        if (i<0||i>=grid.length||j<0||j>=grid[0].length||vis[i][j]|| grid[i][j]=='0') return;
        vis[i][j] = true;
        
         dfs(grid, vis, i - 1, j);
         dfs(grid, vis, i + 1, j);
         dfs(grid, vis, i, j - 1);
         dfs(grid, vis, i, j + 1);
    }
    public int numIslands(char[][] grid) {
       int n=grid.length;
       int m=grid[0].length;
         boolean vis[][]=new boolean[n][m];

         int cnt=0;
         for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]=='1'&&!vis[i][j]){
                    dfs(grid,vis,i,j);
                    cnt++;
                }
            }
         }
         return cnt;

        
    }
}