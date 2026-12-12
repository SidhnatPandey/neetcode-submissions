class Solution {
    public String multiply(String num1, String num2) {
        if (num1.equals("0") || num2.equals("0")) return "0";

        int m = num1.length();
        int n = num2.length();
        int idx = 0;
        List<String> list = new ArrayList<>();

        for (int k = m - 1; k >= 0; k--) {
            int digit = num1.charAt(k) - '0';
            int carry = 0;
            StringBuilder tempAns = new StringBuilder();

            for (int i = n - 1; i >= 0; i--) {
                int total = (num2.charAt(i) - '0') * digit + carry;
                tempAns.append(total % 10);
                carry = total / 10;
            }
            if (carry > 0) {
                tempAns.append(carry);
            }
            tempAns.reverse();

            for (int z = 0; z < idx; z++) {
                tempAns.append('0');
            }
            list.add(tempAns.toString());
            idx++;
        }

        String ans = "";
        for (String s : list) {
            ans = addStrings(ans, s);
        }
        return ans;
    }

    private String addStrings(String first, String second) {
        if (first.isEmpty()) return second;
        if (second.isEmpty()) return first;

        int i = first.length() - 1;
        int j = second.length() - 1;
        int carry = 0;
        StringBuilder ans = new StringBuilder();

        while (i >= 0 || j >= 0 || carry > 0) {
            int d1 = (i >= 0) ? first.charAt(i--) - '0' : 0;
            int d2 = (j >= 0) ? second.charAt(j--) - '0' : 0;
            int total = d1 + d2 + carry;
            ans.append(total % 10);
            carry = total / 10;
        }

        return ans.reverse().toString();
    }
}