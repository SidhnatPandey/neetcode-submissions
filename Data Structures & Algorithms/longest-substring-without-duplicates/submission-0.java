class Solution {
    public int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> mp = new HashMap<>();
        int len = 0;
        int start = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            mp.put(ch, mp.getOrDefault(ch, 0)+1);
            if (mp.get(ch) == 1) {
                len = Math.max(len, i-start+1);
            } else if (mp.get(ch) > 1) {
                while (mp.get(ch) != 1 && start < s.length()) {
                    if (mp.get(s.charAt(start)) == 1) {
                        mp.remove(s.charAt(start));
                    } else {
                        mp.put(s.charAt(start), mp.get(s.charAt(start))-1);
                    }
                    start++;
                }
            }
        }
        return len;
    }
}
