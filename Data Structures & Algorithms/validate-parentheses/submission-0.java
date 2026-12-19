class Solution {
    public boolean isValid(String s) {
        if ((s.length()&1) == 1) return false;
        Stack<Character> st = new Stack<>();
        for (char ch : s.toCharArray()) {
            if (!st.isEmpty() && (ch == ']' || ch == '}' || ch == ')')) {
                if ((ch == ']' && st.peek() == '[') || (ch == '}' && st.peek() == '{') || (ch == ')' && st.peek() == '(')) {
                    st.pop();
                } else {
                    return false;
                }
            } else {
                st.push(ch);
            }
        }
        return st.isEmpty();
    }
}
