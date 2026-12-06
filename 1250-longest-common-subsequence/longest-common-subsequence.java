class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int dp[][]=new int[1001][1001];
        for(int row[]:dp)Arrays.fill(row,-1);
        return lcs(text1.length()-1,text2.length()-1,text1,text2,0,dp);
        
    }

    private int lcs(int i,int j,String t1,String t2,int cnt,int dp[][]){
        if(i<0||j<0)return 0;
        if(dp[i][j]!=-1)return dp[i][j];

        if(t1.charAt(i)==t2.charAt(j)){
            cnt+=1+lcs(i-1,j-1,t1,t2,cnt,dp);
        }
        else{
            cnt= Math.max(cnt,Math.max(lcs(i-1,j,t1,t2,cnt,dp),lcs(i,j-1,t1,t2,cnt,dp)));
        }
         return  dp[i][j]=cnt;
    }
   
}