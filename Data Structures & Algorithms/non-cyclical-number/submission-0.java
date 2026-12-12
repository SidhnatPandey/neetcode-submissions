class Solution {
    public boolean isHappy(int n) {
        List<Integer> list = new ArrayList<>();
        list.add(n);
        while (true) {
            int temp = n;
            int digitSquareSum = 0;
            while (temp > 0) {
                int digit = temp%10;
                digitSquareSum += (int) Math.pow(digit, 2);
                temp = temp/10;
            }
            n = digitSquareSum;
            if (!list.contains(n)) {
                list.add(n);
            } else if (n == 1) {
                return true;
            } else {
                return false;
            }
        }
    }
}