class Solution {
    public int lengthOfLIS(int[] nums) {
        // int ans = solveUsingRec(nums, 0, -1);
        // int n = nums.length;
        // int dp[][] = new int[n][n+1];
        // for (int p[] : dp) {
        //     Arrays.fill(p, -1);
        // }
        // int ans = solveUsingDP(nums, 0, -1, dp);
        int ans = solveUsingTab(nums);
        return ans;
    }

    private int solveUsingTab(int[] nums) {
        int n = nums.length;
        int dp[][] = new int[n+1][n+1];
        for (int idx = n - 1; idx >= 0; idx--) {
            for (int prev = idx - 1; prev >= -1; prev--) {
                int notInc = dp[idx + 1][prev + 1];
                int inc = 0;
                if (prev == -1 || nums[idx] > nums[prev]) {
                    inc = 1 + dp[idx + 1][idx + 1];
                }
                dp[idx][prev + 1] = Math.max(inc, notInc);
            }
        }
        
        return dp[0][0];
    }

    private int solveUsingDP(int[] nums, int idx, int prev, int[][] dp) {
        if (idx >= nums.length) return 0;

        if (dp[idx][prev+1] != -1) return dp[idx][prev+1];
        int notInc = solveUsingDP(nums, idx+1, prev, dp);
        int inc = 0;
        if (prev == -1 || nums[idx] > nums[prev]) {
            inc = 1 + solveUsingDP(nums, idx+1, idx, dp);
        }

        return dp[idx][prev+1] = Math.max(inc, notInc);
    }
    
    private int solveUsingRec(int[] nums, int idx, int prev) {
        if (idx >= nums.length) return 0;

        int notInc = solveUsingRec(nums, idx+1, prev);
        int inc = 0;
        if (prev == -1 || nums[idx] > nums[prev]) {
            inc = 1 + solveUsingRec(nums, idx+1, idx);
        }

        return Math.max(inc, notInc);
    }
}