class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        if (digits.length() == 0) return result;
        Map<Integer, ArrayList<Character>> mp = new HashMap<>();
        for (int i = 2; i <= 9; i++) {
            mp.put(i, new ArrayList<Character>());
        }
        mp.get(2).add('a');mp.get(2).add('b');mp.get(2).add('c');
        mp.get(3).add('d');mp.get(3).add('e');mp.get(3).add('f');
        mp.get(4).add('g');mp.get(4).add('h');mp.get(4).add('i');
        mp.get(5).add('j');mp.get(5).add('k');mp.get(5).add('l');
        mp.get(6).add('m');mp.get(6).add('n');mp.get(6).add('o');
        mp.get(7).add('p');mp.get(7).add('q');mp.get(7).add('r');mp.get(7).add('s');
        mp.get(8).add('t');mp.get(8).add('u');mp.get(8).add('v');
        mp.get(9).add('w');mp.get(9).add('x');mp.get(9).add('y');mp.get(9).add('z');
        getCombinations(digits, 0, mp, result, "");
        return result;
    }

    public void getCombinations(String digits, int idx, Map<Integer, ArrayList<Character>> mp, List<String> result, String temp) {
        if (temp.length() == digits.length()) {
            result.add(temp);
            return;
        }
        int digit = digits.charAt(idx)-'0';
        for (char p : mp.get(digit)) {
            getCombinations(digits, idx+1, mp, result, temp+p);
        }
    }
}
