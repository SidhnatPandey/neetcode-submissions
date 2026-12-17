class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            for (int j = i+1; j < n; j++) {
                int l = j+1, r = n-1;
                while (l <= r) {
                    int m = (l+r)>>1;
                    int value = nums[i]+nums[j]+nums[m];
                    if (value == 0) {
                        List<Integer> temp = new ArrayList<>();
                        temp.add(nums[i]);
                        temp.add(nums[j]);
                        temp.add(nums[m]);
                        if (!result.contains(temp)) result.add(new ArrayList<>(temp));
                        break;
                    } 
                    if (value < 0) {
                        l = m+1;
                    } else {
                        r = m-1;
                    }
                }
            }
        }
        return result;
    }
}
