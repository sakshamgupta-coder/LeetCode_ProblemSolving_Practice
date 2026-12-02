class Solution {
    static class pair{
        int f;
        int s;
        pair(int f,int s){
            this.f=f;
            this.s=s;
        }
    }
    public int[][] updateMatrix(int[][] mat) {
        int n=mat.length;
        int m=mat[0].length;
         Queue<pair> q=new LinkedList<>();
          int dis[][]=new int[n][m];
          for(int row[]:dis){
            Arrays.fill(row,-1);
          }

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(mat[i][j]==0){
                    q.add(new pair(i,j));
                    dis[i][j]=0;
                }
            }   
        }
         int[] dx={-1,1,0,0};
        int[] dy={0,0,-1,1};

        while(!q.isEmpty()){
            pair p=q.poll();
            int i=p.f;
            int j=p.s;

            for(int k=0;k<4;k++){
                int ni=i+dx[k];
                int nj=j+dy[k];
                if(ni>=0&&ni<n&&nj>=0&&nj<m&&dis[ni][nj]==-1){
                    dis[ni][nj]=dis[i][j]+1;
                    q.add(new pair(ni,nj));
                }
            }
 
        }
        return dis;
    }
}