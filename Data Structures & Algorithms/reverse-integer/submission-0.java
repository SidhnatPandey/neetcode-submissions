class Solution {
    public int reverse(int x) {
        long val = Math.abs((long) x);
        String reversedString = new StringBuilder(String.valueOf(val)).reverse().toString();
        long reversed = Long.parseLong(reversedString);
        if (x < 0) {
            reversed = -reversed;
        }
        if (reversed < Integer.MIN_VALUE || reversed > Integer.MAX_VALUE) return 0;
        return (int) reversed;
    }
}
