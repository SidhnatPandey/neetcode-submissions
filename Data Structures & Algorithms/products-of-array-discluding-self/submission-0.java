class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int leftMul[] = new int[n];
        int rightMul[] = new int[n];
        int mul = 1;
        for (int i = 0; i < n; i++) {
            leftMul[i] = mul;
            mul = mul*nums[i];
        }
        mul = 1;
        for (int i = n-1; i >= 0; i--) {
            rightMul[i] = mul;
            mul = mul*nums[i];
        }

        int result[] = new int[n];
        for (int i = 0; i < n; i++) {
            result[i] = leftMul[i]*rightMul[i];
        }
        return result;
    }
}