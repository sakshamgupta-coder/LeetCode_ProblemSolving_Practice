class Solution {
    static class Pair{
        int f;
        int s;
        Pair(int f,int s){
            this.f=f;
            this.s=s;
        }
    }
    public int maxDistance(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        int cnt1=0;
        int cnt0=0;
        for(int c[]:grid){
            for(int d:c){
                if(d==1)cnt1++;
                else cnt0++;
            }
        }
        if(cnt1==n*m||cnt0==n*m)return -1;
    Queue<Pair> q=new LinkedList<>();
    int dis[][]=new int[n][m];
    for(int row[]:dis)Arrays.fill(row,-1);

    for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
            if(grid[i][j]==1){
                q.add(new Pair(i,j));
                dis[i][j]=0;
            }
        }
    }
    int dx[]={-1,1,0,0};
    int dy[]={0,0,-1,1};

    while(!q.isEmpty()){
        Pair p=q.poll();
        int i=p.f;
        int j=p.s;

        for(int k=0;k<4;k++){
            int ni=i+dx[k];
            int nj=j+dy[k];

            if(ni>=0&&ni<n&&nj>=0&&nj<m&&dis[ni][nj]==-1){
                dis[ni][nj]=dis[i][j]+1;
                q.add(new Pair(ni,nj));
            }
        }
    }
    int max=Integer.MIN_VALUE;
    for(int r[]:dis){
        for(int a:r){
            max=Math.max(max,a);
        }
    }
    
      return max;
   
        
    }
}