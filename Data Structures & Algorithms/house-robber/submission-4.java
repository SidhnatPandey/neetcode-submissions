class Solution {
    public int rob(int[] nums) {
        // return solveUsingRec(nums, 0);
        // int dp[] = new int[nums.length];
        // Arrays.fill(dp, -1);
        // return solveUsingDP(nums, 0, dp);
        return solveUsingTabMO(nums);
    }

    public int solveUsingTab(int[] nums) {
        int n = nums.length;
        int dp[] = new int[n+2];
        for (int i = n-1; i >= 0; i--) {
            dp[i] = Math.max(nums[i]+dp[i+2], dp[i+1]);
        }
        return dp[0];
    }

    public int solveUsingTabMO(int[] nums) {
        int n = nums.length;
        int curr = 0, nex = 0, next = 0;
        for (int i = n-1; i >= 0; i--) {
            curr = Math.max(nums[i]+next, nex);
            next = nex;
            nex = curr;
        }
        return nex;
    }

    public int solveUsingDP(int[] nums, int idx, int[] dp) {
        if (idx >= nums.length) return 0;
        if (dp[idx] != -1) return dp[idx];
        dp[idx] = Math.max(nums[idx]+solveUsingDP(nums, idx+2, dp), solveUsingDP(nums, idx+1, dp));
        return dp[idx];
    }

    public int solveUsingRec(int[] nums, int idx) {
        if (idx >= nums.length) return 0;
        return Math.max(nums[idx]+solveUsingRec(nums, idx+2), solveUsingRec(nums, idx+1));
    }
}
