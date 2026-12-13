class Solution {
    public int climbStairs(int n) {
        return solveUsingmo(n);
    }

    private int solveUsingmo(int n) {
        if (n == 1 || n == 2) return n;
        int dp[] = new int[n+1];
        dp[1] = 1;
        dp[2] = 2;
        for (int i = 3; i <= n; i++) {
            dp[i] = dp[i-1] + dp[i-2];
        }
        return dp[n];
    }
    public int solveUsingTab(int n, int[] dp) {
        if (n == 1 || n == 2) return n;
        if (dp[n] != -1) return dp[n];
        dp[n] = solveUsingTab(n-1, dp) + solveUsingTab(n-2, dp);
        return dp[n];
    }
}