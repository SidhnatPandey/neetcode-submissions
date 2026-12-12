class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        if (h < piles.length) return -1;
        int max = 0;
        for (int p : piles) {
            max = Math.max(p, max);
        }
        int l = 1, r = max;
        int ans = -1;
        while (l <= r) {
            int mid = l + (r-l)/2;
            if (possibleToEat(piles, h, mid)) {
                ans = mid;
                r = mid-1;
            } else {
                l = mid+1;
            }
        }
        return ans;
    }

    public boolean possibleToEat(int[] piles, int h, int mid) {
        long hours = 0;
        for (int i = 0; i < piles.length; i++) {
            hours += (piles[i] + mid - 1L) / mid;
        }
        return hours <= h;
    }
}
