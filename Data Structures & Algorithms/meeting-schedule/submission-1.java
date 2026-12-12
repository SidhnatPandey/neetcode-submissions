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
    public boolean canAttendMeetings(List<Interval> intervals) {
        if (intervals.size() == 0) return true;
        Collections.sort(intervals, (Interval a, Interval b) -> (a.start-b.start));
        int start = intervals.get(0).start, end = intervals.get(0).end, meetingCount = 1;
        for (int i = 1; i < intervals.size(); i++) {
            if (intervals.get(i).start >= end) {
                start = intervals.get(i).start;
                end = intervals.get(i).end;
                meetingCount++;
            }
        }
        return meetingCount == intervals.size();
    }
}
