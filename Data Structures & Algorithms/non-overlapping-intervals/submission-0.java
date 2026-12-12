class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (int[] a, int[] b) -> a[0]-b[0]);
        int prev_start = intervals[0][0], prev_end = intervals[0][1], removedInterevalsCount = 0;
        for (int i = 1; i < intervals.length; i++) {
            int curr_start = intervals[i][0], curr_end = intervals[i][1];
            if (curr_start >= prev_end) {
                prev_end = curr_end;
            } else {
                prev_end = Math.min(prev_end, curr_end);
                removedInterevalsCount++;
            }
        }
        return removedInterevalsCount;
    }
}
