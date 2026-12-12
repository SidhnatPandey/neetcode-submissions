class Solution {
    public int[] countBits(int n) {
        int ans[] = new int[n+1];
        for (int i = 0; i <= n; i++) {
            ans[i] = countBit(i);
        }
        return ans;
    }

    private int countBit(int n) {
        n = n - ((n >>> 1) & 0x55555555);
        n = (n & 0x33333333) + ((n >>> 2) & 0x33333333);
        n = (n + (n >>> 4)) & 0x0F0F0F0F;
        return (n * 0x01010101) >>> 24;
    }
}