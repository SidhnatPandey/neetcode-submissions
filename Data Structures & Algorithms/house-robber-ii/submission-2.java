class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if (n == 1) return nums[0];
        int[] dp = new int[n];
        Arrays.fill(dp, -1);
        int case1 = solveUsingDP(nums, 0, n - 2, dp);
        
        // Case 2: Rob houses from index 1 to n - 1 (reset dp first)
        Arrays.fill(dp, -1);
        int case2 = solveUsingDP(nums, 1, n - 1, dp);
        return Math.max(case1, case2);
    }

    public int solveUsingDP(int[] nums, int idx, int end, int dp[]) {
        if (idx > end) return 0;
        if (dp[idx] != -1) return dp[idx];
        return dp[idx] = Math.max(nums[idx]+solveUsingDP(nums, idx+2, end, dp), solveUsingDP(nums, idx+1, end, dp));
    }

    public int solveUsingRec(int[] nums, int idx, int end) {
        if (idx > end) return 0;
        return Math.max(nums[idx]+solveUsingRec(nums, idx+2, end), solveUsingRec(nums, idx+1, end));
    }
}
