class Solution {
    public int climbStairs(int n, int[] costs) {
        if(n==1)return costs[0]+1;
        
      int dp[]=new int[n+1];
      dp[0]=0;
      dp[1]=costs[0]+1;
      dp[2]=Math.min(costs[1]+4,dp[1]+costs[1]+1);
      for(int i=3;i<=n;i++){
        dp[i]=Math.min(costs[i-1]+1+dp[i-1],Math.min(costs[i-1]+4+dp[i-2],costs[i-1]+9+dp[i-3]));
      }
     
      return dp[n];
          
    }
}