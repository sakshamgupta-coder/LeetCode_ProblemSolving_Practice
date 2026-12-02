class Solution {
    static class pair{
        int f;
        int s;
        pair(int f,int s){
            this.f=f;
            this.s=s;
        }
    }
    public int orangesRotting(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        int cnt0=0;
        for(int r[]:grid){
            for(int s:r){
                if(s==0)cnt0++;
            }
        }
        if(cnt0==n*m)return 0;
        Queue<pair> q=new LinkedList<>();
        int dis[][]=new int[n][m];
        for(int row[]:dis)Arrays.fill(row,-1);

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==2){
                    q.add(new pair(i,j));
                    dis[i][j]=0;
                }
            }
        }
        int dx[]={-1,1,0,0};
        int dy[]={0,0,-1,1};
        while(!q.isEmpty()){
           pair p=q.poll();
           int i=p.f;
           int j=p.s;
           for(int k=0;k<4;k++){
              int ni=i+dx[k];
              int nj=j+dy[k];

              if(ni >= 0 && ni < n && nj>=0 && nj < m &&grid[ni][nj]==1){
                  dis[ni][nj]=dis[i][j]+1;
                  grid[ni][nj]=2;
                  q.add(new pair(ni,nj));
                }
            }
           
        }
        int val=Integer.MIN_VALUE;
       
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]!=1){
                 val=Math.max(dis[i][j],val);

                }
               
                else return -1;
 
            }
        }
       
        return val;
    }
}