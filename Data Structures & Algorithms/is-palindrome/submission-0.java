class Solution {
    public boolean isPalindrome(String s) {
        int l = 0, r = s.length()-1;
        while (l < r) {
            char ch1 = Character.toLowerCase(s.charAt(l)), ch2 = Character.toLowerCase(s.charAt(r));
            if (!isAlphanumericAscii(ch1) && !isAlphanumericAscii(ch2)) {
                l++;
                r--;
            } else if (!isAlphanumericAscii(ch1)) {
                l++;
            } else if (!isAlphanumericAscii(ch2)) {
                r--;
            } else if (ch1 == ch2) {
                l++;
                r--;
            } else {
                return false;
            }
        }
        return true;
    }

    public boolean isAlphanumericAscii(char ch) {
        return (ch >= 'a' && ch <= 'z') || 
            (ch >= 'A' && ch <= 'Z') || 
            (ch >= '0' && ch <= '9');
    }
}
