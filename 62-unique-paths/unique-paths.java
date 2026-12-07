class Solution {
    static final int MOD = 2_000_000_009;
    public int uniquePaths(int m, int n) {
        int dp[][]=new int[m][n];
        for(int row[]:dp){
            Arrays.fill(row,-1);
        }
        return u(0,0,dp,m,n);
        
    }
    private int u(int i,int j,int dp[][],int m,int n){
        if(i>=m||j>=n)return 0;
        if(i==m-1&&j==n-1)return 1;

        if(dp[i][j]!=-1)return dp[i][j];
        return  dp[i][j]=(int )(((long)u(i+1,j,dp,m,n)+u(i,j+1,dp,m,n))%MOD);

    }
}