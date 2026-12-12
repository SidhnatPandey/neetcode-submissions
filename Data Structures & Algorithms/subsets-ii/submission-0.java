class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        generatePowerSet(0, nums, temp, result);
        return result;
    }
    public void generatePowerSet(int idx, int[] nums, List<Integer> temp, List<List<Integer>> result) {
        if (idx == nums.length) {
            if (!result.contains(temp)) {
                result.add(new ArrayList<>(temp));
            }
            return;
        }
        for (int i = idx; i < nums.length; i++) {
            // NOT-INCLUDE
            generatePowerSet(i+1, nums, temp, result);
            temp.add(nums[i]);
            generatePowerSet(i+1, nums, temp, result);
            temp.remove(temp.size()-1);
        }
    }
}
