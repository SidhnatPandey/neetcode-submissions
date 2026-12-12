class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        generateCombinations(0, candidates, target, temp, ans);
        return ans;
    }

    private void generateCombinations(int idx, int[] nums, int target, List<Integer> temp, List<List<Integer>> ans) {
        if (target == 0) {
            ans.add(new ArrayList<>(temp));
            return;
        }
        if (target < 0) {
            return;
        }
        for (int i = idx; i < nums.length; i++) {
            if (nums[i] > target) break;
            if (i > idx && nums[i] == nums[i-1]) continue;
            temp.add(nums[i]);
            generateCombinations(i+1, nums, target-nums[i], temp, ans);
            temp.remove(temp.size()-1);
        }
    }
}
