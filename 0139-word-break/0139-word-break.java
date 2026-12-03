class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        int n=s.length();
        boolean dp[]=new boolean[n+1];
        for(int i=0;i<n+1;i++){
            dp[i]=false;
        }
        dp[0]=true;
        for(int i=0;i<n;i++){
            for(int j=i;j>=0;j--){
                if(wordDict.contains(s.substring(j,i+1))){
                    if(dp[j]){
                        dp[i+1]=true;
                        break;
                    }
                }
            }
        }
        return dp[n];
    }
}