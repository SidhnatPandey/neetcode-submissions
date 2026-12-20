class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int p : nums) {
            if (!set.contains(p)) {
                set.add(p);
            } else {
                return true;
            }
        }
        return false;
    }
}