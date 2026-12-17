class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;

        int[] dp = new int[n+1];
        for(int i=0; i<=n; i++){
            if(i == 0 || i== 1){
                dp[i] = 0;
            }
            else{
                dp[i] = Math.min(cost[i-1] + dp[i-1], cost[i-2] + dp[i-2]);
            }
        }
        return dp[n];
    }
}