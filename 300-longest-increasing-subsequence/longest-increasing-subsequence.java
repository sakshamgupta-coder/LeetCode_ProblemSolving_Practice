class Solution {
    public int lengthOfLIS(int[] nums) {
        int n=nums.length;
        int dp[][]=new int[n+1][n+1];
        for(int row[]:dp){
            Arrays.fill(row,-1);
        }
        return lis(0,-1,nums,dp );   
    }
    private int lis(int i,int p,int arr[],int dp[][]){
        if(i==arr.length)return 0;
        if(dp[i][p+1]!=-1)return dp[i][p+1];


        int not=lis(i+1,p,arr,dp);
        int take=0;
       if(p==-1||arr[i]>arr[p]){
           take=1+lis(i+1,i,arr,dp);
       }
       return dp[i][p+1]= Math.max(take,not);

    }
}