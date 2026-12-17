class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            int l = i+1, r = n-1;
            while (l <= r) {
                int m = (l+r)>>>1;
                if (nums[i] + nums[m] == target) {
                    return new int[]{i+1, m+1};
                }
                if (nums[m] < target-nums[i]) {
                    l = m + 1;
                } else {
                    r = m - 1;
                }
            }
        }
        return new int[]{-1, -1};
    }
}