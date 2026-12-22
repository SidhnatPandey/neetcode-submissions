class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();
        for (String str : tokens) {
            if (str.equals("+") && st.size() > 1) {
                int ele1 = st.pop(), ele2 = st.pop();
                st.push(ele1+ele2);
            } else if (str.equals("-") && st.size() > 1) {
                int ele1 = st.pop(), ele2 = st.pop();
                st.push(ele2-ele1);
            } else if (str.equals("*") && st.size() > 1) {
                int ele1 = st.pop(), ele2 = st.pop();
                st.push(ele1*ele2);
            } else if (str.equals("/") && st.size() > 1) {
                int ele1 = st.pop(), ele2 = st.pop();
                st.push(ele2 / ele1);
            } else {
                st.push(Integer.parseInt(str));
            }
        }
        return st.size() > 0 ? st.peek() : 0;
    }
}
