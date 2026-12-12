class Solution {
    public int[] plusOne(int[] digits) {
        int carry = 1;
        List<Integer> list = new ArrayList<>();
        for (int i = digits.length-1 ; i >= 0; i--) {
            int sum = digits[i] + carry;
            list.add(0, sum%10);
            carry = sum/10;
        }
        if (carry > 0) {
            list.add(0, carry);
        }
        int ans[] = new int[list.size()];
        int idx = 0;
        for (int p : list) {
            ans[idx++] = p;
        }
        return ans;
    }
}