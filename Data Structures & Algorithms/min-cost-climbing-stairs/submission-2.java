class Solution {
    public int minCostClimbingStairs(int[] cost) {
        // int dp[] = new int[cost.length+1];
        // Arrays.fill(dp, -1);
        // int ans = Math.min(solveUsingRec(cost, 0), solveUsingRec(cost, 1));
        // int ans = Math.min(solveUsingMemo(cost, 0, dp), solveUsingMemo(cost, 1, dp));
        // return ans;
        return solveUsingTab(cost);
    }

    public int solveUsingMemo(int[] cost, int i, int[] dp) {
        if (i >= cost.length) return 0;
        if (dp[i] != -1) return dp[i];
        return dp[i] = cost[i] + Math.min(solveUsingMemo(cost, i+1, dp), solveUsingMemo(cost, i+2, dp));
    }

    public int solveUsingTab(int[] cost) {
        int n = cost.length;
        int dp[] = new int[n+3];
        for (int i = n-1; i >= 0; i--) {
            dp[i] = cost[i] + Math.min(dp[i+1], dp[i+2]);
        }
        return Math.min(dp[0], dp[1]);
    }

    public int solveUsingRec(int[] cost, int i) {
        if (i >= cost.length) return 0;
        return cost[i] + Math.min(solveUsingRec(cost, i+1), solveUsingRec(cost, i+2));
    }
}