class Solution {
    public int coinChange(int[] coins, int amount) {
        // int ans = solveUsingRec(coins, amount);
        // if (ans == Integer.MAX_VALUE || ans == Integer.MIN_VALUE) return -1;
        int dp[] = new int[amount+1];
        Arrays.fill(dp, -1);
        int ans = solveUsingMem(coins, amount, dp);
        if (ans == Integer.MAX_VALUE) return -1;
        return ans;
    }

    public int solveUsingMem(int coins[], int amount, int dp[]) {
        if (amount == 0) return 0;
        int ans = Integer.MAX_VALUE;
        if (dp[amount] != -1) return dp[amount];
        for (int i = 0; i < coins.length; i++) {
            if (coins[i] <= amount) {
                int recKaAns = solveUsingMem(coins, amount-coins[i], dp);
                if (recKaAns != Integer.MAX_VALUE) {
                    ans = Math.min(ans, 1+recKaAns);
                }
            }
        }
        return dp[amount] = ans;
    }

    public int solveUsingRec(int coins[], int amount) {
        if (amount == 0) return 0;
        int ans = Integer.MAX_VALUE;
        for (int i = 0; i < coins.length; i++) {
            if (coins[i] <= amount) {
                ans = Math.min(ans, 1+solveUsingRec(coins, amount-coins[i]));
            }
        }
        return ans;
    }
    
}
