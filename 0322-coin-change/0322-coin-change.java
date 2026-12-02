class Solution {
    int memo(int[] coins, int i, int amt, int cnt, int[][] dp){
        if(amt<0){
            return 10001;
        }
        if(amt==0){
            return 0;
        }
        if(i>=coins.length){
            return 10001;
        }
        if(dp[i][amt]!=-1){
            return dp[i][amt];
        }
        int take=10001;
        if(coins[i]<=amt){
            take=1+memo(coins, i, amt-coins[i], cnt+1,dp);
        }
        int nottake=memo(coins, i+1, amt,cnt, dp);
        return dp[i][amt]=Math.min(take, nottake);
    }
    public int coinChange(int[] coins, int amount) {
        int n=coins.length;
        int dp[][]=new int[n][amount+1];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i], -1);
        }
        int cnt=memo(coins,0, amount,0, dp);
        if(cnt>10000){
            return -1;
        }
        return cnt;
    }
}