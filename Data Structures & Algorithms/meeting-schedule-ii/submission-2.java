/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        if (intervals.size() <= 1) return intervals.size();
        Collections.sort(intervals, (Interval a, Interval b) -> a.start-b.start);
        PriorityQueue<Interval> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.end, b.end));
        pq.add(intervals.get(0));
        int ans = 1;
        for (int i = 1; i < intervals.size(); i++) {
            int currStart = intervals.get(i).start;
            while (!pq.isEmpty() && currStart >= (pq.peek()).end) {
                pq.poll();
            }
            pq.add(intervals.get(i));
            ans = Math.max(ans, pq.size());
        }
        return ans;
    }
}
