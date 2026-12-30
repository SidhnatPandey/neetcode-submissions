class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        // Boolean[] memo = new Boolean[s.length()];
        // return solve(s, wordDict, 0, memo);
        // return solveUsingRec(s, wordDict, 0);
        return solveUsingTab(s, wordDict);
    }

    private boolean solveUsingRec(String s, List<String> wordDict, int idx) {
        if (idx == s.length()) return true;
        for (String word : wordDict) {
            if (s.startsWith(word, idx)) {
                if (solveUsingRec(s, wordDict, idx + word.length())) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean solveUsingTab(String s, List<String> wordDict) {
        int n = s.length();
        Boolean[] memo = new Boolean[n+1];
        Arrays.fill(memo, false);
        memo[n] = true;
        for (int i = n-1; i >= 0; i--) {
            for (String word : wordDict) {
                if (s.startsWith(word, i)) {
                    if (i+word.length() <= n && memo[i + word.length()]) {
                        memo[i] = true;
                    }
                }
            }
        }
        return memo[0];
    }

    private boolean solve(String s, List<String> wordDict, int idx, Boolean[] memo) {
        // Base case: reached the end of the string
        if (idx == s.length()) return true;
        if (memo[idx] != null) return memo[idx];

        for (String word : wordDict) {
            if (s.startsWith(word, idx)) {
                if (solve(s, wordDict, idx + word.length(), memo)) {
                    return memo[idx] = true;
                }
            }
        }

        return memo[idx] = false;
    }
}