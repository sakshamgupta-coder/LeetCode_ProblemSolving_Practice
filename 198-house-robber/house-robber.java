class Solution {
    public int rob(int[] nums) {
        int dp[]=new int[nums.length+1];
        Arrays.fill(dp,-1);
        return r(0,nums,dp);
        
    }
    private int r(int i,int []arr,int dp[]){
        if(i==arr.length-1)return arr[i];
        if(i==arr.length)return 0;
        if(dp[i]!=-1)return dp[i];
        int take=arr[i]+r(i+2,arr,dp);
        int skip=r(i+1,arr,dp);
        return dp[i]= Math.max(take,skip);

    }
}