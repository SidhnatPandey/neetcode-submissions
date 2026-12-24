class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, ArrayList<String>> mp = new HashMap<>();
        for (String str : strs) {
            char ch[] = str.toCharArray();
            Arrays.sort(ch);
            String temp = new String(ch);
            if (!mp.containsKey(temp)) {
                mp.put(temp, new ArrayList<>());
            }
            mp.get(temp).add(str);
        }
        List<List<String>> result = new ArrayList<>();
        for (String str : mp.keySet()) {
            result.add(new ArrayList<>(mp.get(str)));
        }
        return result;
    }
}
