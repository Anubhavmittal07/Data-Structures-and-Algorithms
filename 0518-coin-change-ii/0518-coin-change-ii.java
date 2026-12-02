class Solution {
    int comp(int[] coins, int amt, int i, int[][] dp){
        if(amt==0){
            return 1;
        }
        if(amt<0 || i>=coins.length){
            return 0;
        }
        if(dp[i][amt]!=-1){
            return dp[i][amt];
        }
        int take=0;
        if(amt>=coins[i]){
            take=comp(coins, amt-coins[i], i, dp);
        }
        int nottake=comp(coins, amt, i+1, dp);
        return dp[i][amt]=take+nottake;
    }
    public int change(int amount, int[] coins) {
        int n=coins.length;
        int dp[][]=new int[n][amount+1];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i], -1);
        }
        return comp(coins, amount, 0, dp);
    }
}