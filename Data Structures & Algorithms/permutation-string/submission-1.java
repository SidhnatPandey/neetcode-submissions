class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) return false;
        Map<Character, Integer> mp = new HashMap<>();
        int k = s1.length();
        for (int i = 0; i < k; i++) {
            char ch = s2.charAt(i);
            mp.put(ch, mp.getOrDefault(ch, 0)+1);
        }
        if (isPermutationString(mp, s1)) return true;
        for (int i = k; i < s2.length(); i++) {
            char ch = s2.charAt(i-k);
            if (mp.get(ch) == 1) {
                mp.remove(ch);
            } else {
                mp.put(ch, mp.get(ch)-1);
            }
            ch = s2.charAt(i);
            mp.put(ch, mp.getOrDefault(ch, 0)+1);
            if (isPermutationString(mp, s1)) return true;
        }
        return false;
    }

    public boolean isPermutationString(Map<Character, Integer> mp, String str) {
        Map<Character, Integer> mp1 = new HashMap<>();
        for (char ch : str.toCharArray()) {
            mp1.put(ch, mp1.getOrDefault(ch, 0)+1);
        }
        for (char key : mp.keySet()) {
            if (mp1.containsKey(key) && mp1.get(key).equals(mp.get(key))) continue;
            else {
                return false;
            }
        }
        for (char key : mp1.keySet()) {
            if (mp.containsKey(key) && mp1.get(key).equals(mp.get(key))) continue;
            else {
                return false;
            }
        }
        return true;
    }
}