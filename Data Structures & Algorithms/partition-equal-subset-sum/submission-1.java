class Solution {
    public boolean canPartition(int[] nums) {
        int sum = 0;
        for (int p : nums) {
            sum += p;
        }
        
        // Odd sum cannot be partitioned into two equal subsets
        if (sum % 2 != 0) return false;
        
        int target = sum / 2;
        Boolean[][] dp = new Boolean[nums.length][target + 1];
        
        return solveUsingMemo(nums, 0, target, dp);
    }

    private boolean solveUsingMemo(int[] nums, int idx, int target, Boolean[][] dp) {
        if (target == 0) return true;
        if (idx == nums.length || target < 0) return false;
        
        if (dp[idx][target] != null) {
            return dp[idx][target];
        }
        
        // Include current element
        boolean include = solveUsingMemo(nums, idx + 1, target - nums[idx], dp);
        // Exclude current element
        boolean exclude = solveUsingMemo(nums, idx + 1, target, dp);
        
        return dp[idx][target] = include || exclude;
    }
}
