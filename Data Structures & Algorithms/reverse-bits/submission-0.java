class Solution {
    public int reverseBits(int n) {
        int temp[] = new int[32];
        int i = 31;
        while (n != 0) {
            if ((n & 1) == 1) temp[i] = 1;
            n = (n >>> 1);
            i--;
        }
        int l = 0, r = 31;
        while (l < r) {
            int p = temp[l];
            temp[l] = temp[r];
            temp[r] = p;
            l++;
            r--;
        }
        i = 31;
        int ans = 0;
        for (int p : temp) {
            if (p == 1) {
                ans |= (1 << i);
            }
            i--;
        }
        return ans;
    }
}
