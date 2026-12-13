class Solution {
    public int climbStairs(int n) {
        int[] dp=new int[n+1];
        return stair(n,dp);
    }
    int stair(int n,int[] dp){
        if(n<=2)return n;
        if(dp[n] !=0)return dp[n];
        return dp[n]=stair(n-1,dp)+stair(n-2,dp);
    }
}