class Solution {
    public int findDuplicate(int[] nums) {
        int slow = nums[0], fast = nums[nums[0]];
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[nums[fast]];
        }
        int secSlow = 0;
        while (secSlow != slow) {
            secSlow = nums[secSlow];
            slow = nums[slow];
        }
        return secSlow;
    }
}
