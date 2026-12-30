class Solution {
    public int numDecodings(String s) {
        // int n = s.length();
        // int dp[] = new int[n];
        // Arrays.fill(dp, -1);
        // int ans = solveUsingRec(s, 0, s.length());
        // int ans = solveUsingTab(s, 0, n, dp);
        int ans = solveUsingTabMO(s);
        return ans;
    }

    private int solveUsingTabMO(String s) {
        int n = s.length();
        int[] dp = new int[n + 1];
        dp[n] = 1;

        for (int idx = n - 1; idx >= 0; idx--) {
            if (s.charAt(idx) == '0') {
                dp[idx] = 0;
            } else {
                int ways = dp[idx + 1];
                if (idx + 1 < n) {
                    int number = (s.charAt(idx) - '0') * 10 + (s.charAt(idx + 1) - '0');
                    if (number <= 26) {
                        ways += dp[idx + 2];
                    }
                }
                dp[idx] = ways;
            }
        }
        return dp[0];
    }

    private int solveUsingTab(String s, int idx, int n, int dp[]) {
        if (idx == n) return 1;
        if (s.charAt(idx) == '0') return 0;
        if (idx == n-1) return 1;
        if (dp[idx] != -1) return dp[idx];
        int ways = solveUsingTab(s, idx+1, n, dp);
        if (idx + 1 < n) {
            int number = (s.charAt(idx)-'0') * 10 + (s.charAt(idx+1) - '0');
            if (number <= 26) {
                ways += solveUsingTab(s, idx+2, n, dp);
            }
        }
        return dp[idx] = ways;
    }

    private int solveUsingRec(String s, int idx, int n) {
        if (idx == n) return 1;
        if (s.charAt(idx) == '0') return 0;
        if (idx == n-1) return 1;
        int ways = solveUsingRec(s, idx+1, n);
        if (idx + 1 < n) {
            int number = (s.charAt(idx)-'0') * 10 + (s.charAt(idx+1) - '0');
            if (number <= 26) {
                ways += solveUsingRec(s, idx+2, n);
            }
        }
        return ways;
    }
}
