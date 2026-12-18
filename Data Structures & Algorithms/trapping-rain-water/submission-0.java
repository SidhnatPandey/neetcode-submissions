class Solution {
    public int trap(int[] height) {
        int i = 0, j = height.length - 1;
        int maxL = 0, maxR = 0, water = 0;
        while (i <= j) {
            if (maxL < maxR) {
                maxL = Math.max(height[i], maxL);
                water += Math.max(maxL - height[i], 0);
                ++i;
            } else {
                maxR = Math.max(height[j], maxR);
                water += Math.max(maxR - height[j], 0);
                --j;
            }
        }
        return water;
    }
}
