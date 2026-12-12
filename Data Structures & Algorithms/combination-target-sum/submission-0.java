class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        generateCombinations(0, nums, target, temp, ans);
        return ans;
    }

    public void generateCombinations(int idx, int[] nums, int target, List<Integer> temp, List<List<Integer>> ans) {
        if (target == 0) {
            ans.add(new ArrayList<>(temp));
            return;
        }
        if (target < 0) {
            return;
        }

        for (int i = idx; i < nums.length; i++) {
            temp.add(nums[i]);
            generateCombinations(i, nums, target-nums[i], temp, ans);
            temp.remove(temp.size()-1);
        }

    }
}
