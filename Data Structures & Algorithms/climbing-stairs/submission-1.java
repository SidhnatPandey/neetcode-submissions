class Solution {
    public int climbStairs(int n) {
        int dp[] = new int[n+1];
        Arrays.fill(dp, -1);
        return solveUsingTab(n, dp);
    }

    public int solveUsingTab(int n, int[] dp) {
        if (n == 1 || n == 2) return n;
        if (dp[n] != -1) return dp[n];
        dp[n] = solveUsingTab(n-1, dp) + solveUsingTab(n-2, dp);
        return dp[n];
    }
}
