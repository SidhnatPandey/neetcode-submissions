class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        Boolean[] memo = new Boolean[s.length()];
        return solve(s, wordDict, 0, memo);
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