class Solution {
    public int climbStairs(int n, int[] costs) {
      int dp[]=new int[n+1];
      Arrays.fill(dp,-1);
      return c(n,costs,dp);
          
    }
    private int c(int n,int costs[],int dp[]){

    if(n==0)return 0;
    if(dp[n]!=-1)return dp[n];
        
        int one=costs[n-1]+1+c(n-1,costs,dp);
        int t=Integer.MAX_VALUE;
        int th=Integer.MAX_VALUE;
        if(n>=2){
            t=costs[n-1]+4+c(n-2,costs,dp);
        }
        if(n>=3)
            th=costs[n-1]+9+c(n-3,costs,dp);
    
        return  dp[n]=Math.min(one,Math.min(t,th));

        
    }
}