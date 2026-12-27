class Solution {
    public int countSubstrings(String s) {
        int ans = 0;
        for (int i = 0; i < s.length(); i++) {
            // Case 1: For Odd length string
            ans += solve(s, i, i);
            // Case 2: For Even length string
            ans += solve(s, i, i+1);
        }
        return ans;
    }

    public int solve(String s, int start, int end) {
        if (start < 0 || end == s.length() || s.charAt(start) != s.charAt(end)) return 0;
        return 1 + solve(s, start-1, end+1);
    }
}
