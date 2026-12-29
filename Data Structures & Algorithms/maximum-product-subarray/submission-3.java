class Solution {
    public int maxProduct(int[] nums) {
        int res = Integer.MIN_VALUE, currMin = 1, currMax = 1;
        for (int p : nums) {
            int tmp = currMax * p;
            currMax = Math.max(tmp, Math.max(currMin * p, p));
            currMin = Math.min(tmp, Math.min(currMin * p, p));
            res  = Math.max(res, currMax);
        }
        return res;
    }
}