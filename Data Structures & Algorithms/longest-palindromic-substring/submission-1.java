class Solution {
    int startIdx = 0, endIdx = 0, len = -1;
    public String longestPalindrome(String s) {
        int n = s.length();
        for (int i = 0; i < n; i++) {
            // Case 1: For Odd length string
            solve(s, i, i);
            // Case 2:  For Even length string
            solve(s, i, i+1);
        }
        return s.substring(startIdx, endIdx+1);
    }

    public void solve(String s, int start, int end) {
        if (start < 0 || end == s.length() || s.charAt(start) != s.charAt(end)) return;
        if (len < (end-start+1)) {
            startIdx = start;
            endIdx = end;
            len = end-start+1;
        }
        solve(s, start-1, end+1);
    }
}