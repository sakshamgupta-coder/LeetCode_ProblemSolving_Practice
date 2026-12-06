class Solution {
    public int findNumberOfLIS(int[] nums) {
        int n=nums.length;
        int dp[]=new int[n+1];Arrays.fill(dp,1);
        int cnt[]=new int[n+1]; Arrays.fill(cnt,1);
        for(int i=0;i<n;i++){
            for(int p=0;p<=i-1;p++){
                if(nums[i]>nums[p]&&dp[i]<dp[p]+1){
                    cnt[i]=cnt[p];
                    dp[i]=dp[p]+1;
                }
                else if(dp[i]==dp[p]+1&&nums[i]>=nums[p]){
                    cnt[i]+=cnt[p];

                }
            }
        }
        int max=1;
        for(int a:dp){if(a>max)max=a;}
        int counts=0;
        for(int i=0;i<n;i++){
            if(dp[i]==max)counts+=cnt[i];
        }
        return counts;
        
    }
}