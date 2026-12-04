class Solution {
    boolean check(int[] nums, int i, int sum, int[][] dp){
        if(sum==0){
            return true;
        }
        if(sum<0 || i>=nums.length){
            return false;
        }
        if(dp[i][sum]==1){
            return true;
        }
        else if(dp[i][sum]==0){
            return false;
        }
        boolean take=check(nums, i+1, sum-nums[i], dp);
        boolean nottake=check(nums, i+1, sum, dp);
        boolean ans=take || nottake;
        if(ans){
            dp[i][sum]=1;
        }
        else{
            dp[i][sum]=0;
        }
        return take|| nottake;
    }
    public boolean canPartition(int[] nums) {
        int n=nums.length;
        int sum=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];

        }
        if(sum%2!=0){
            return false;
        }
        sum=sum/2;
        int dp[][]=new int[n][sum+1];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i], -1);
        }
        return check(nums, 0, sum, dp);
    }
}