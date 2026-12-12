class Solution {
    public boolean canJump(int[] nums) {
        Boolean[] memo = new Boolean[nums.length];
        return solve(nums, nums.length-1, memo);
    }

    public boolean solve(int[] nums, int idx, Boolean[] memo) {
        if (idx == 0) return true;
        if (memo[idx] != null) return memo[idx];

        for (int i = idx-1; i >= 0; i--) {
            if (i + nums[i] >= idx) {
                if (solve(nums, i, memo)) return memo[idx] = true;
            }
        }
        return memo[idx] = false;
    }
}
