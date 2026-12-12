class Solution {
    public boolean canJump(int[] nums) {
        return solve(nums, nums.length-1);
    }

    public boolean solve(int[] nums, int idx) {
        if (idx <= 0) return true;
        for (int i = idx-1; i >= 0; i--) {
            if (i+nums[i] >= idx) {
                if (solve(nums, i)) return true;
            }
        }
        return false;
    }
}