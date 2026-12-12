class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        generate(n, n, result, "");
        return result;
    }

    public void generate(int open, int close, List<String> result, String temp) {
        if (open == 0 && close == 0) {
            result.add(temp);
            return;
        }
        if (open > close) {
            return;
        }
        if (open == close) {
            generate(open-1, close, result, temp+'(');
        } else {
            // CASE: 1 -> include open bracket 
            if (open > 0) generate(open - 1, close, result, temp+'(');
            // CASE: 2 -> include closed bracket
            if (close > 0) generate(open, close-1, result, temp+')');
        }
    }
}
