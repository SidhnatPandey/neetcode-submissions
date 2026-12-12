class Solution {
    public int[][] merge(int[][] intervals) {
        if (intervals.length == 1) return intervals;
        Arrays.sort(intervals, (int[] a, int[] b) -> (a[0]-b[0]));
        List<int[]> result =new ArrayList<>();
        result.add(new int[]{intervals[0][0], intervals[0][1]});
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] <= result.get(result.size()-1)[1]) {
                result.get(result.size()-1)[1] = Math.max(result.get(result.size()-1)[1], intervals[i][1]);
            } else {
                result.add(intervals[i]);
            }
        }
        int[][] ans = new int[result.size()][2];
        int i = 0;
        for (int[] p : result) {
            ans[i][0] = p[0];
            ans[i][1] = p[1];
            i++;
        }
        return ans;
    }
}
