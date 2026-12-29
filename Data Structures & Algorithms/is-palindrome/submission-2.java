class Solution {
    private static int toLowerCase(char c) {
        if (c >= 'a' && c <= 'z')
            return c - 'a';
        else if (c >= 'A' && c <= 'Z')
            return c - 'A';
        else
            return c;
    }

    private static boolean isAlphanumeric(char c) {
        if (c >= 'a' && c <= 'z')
            return true;
        else if (c >= 'A' && c <= 'Z')
            return true;
        else if (c >= '0' && c <= '9')
            return true;
        else
            return false;
    }

    public boolean isPalindrome(String s) {
        int l = 0, r = s.length() - 1;
        while (l <= r) {
            while (l < s.length() && !isAlphanumeric(s.charAt(l))) {
                l++;
            }
            while (r > 0 && !isAlphanumeric(s.charAt(r))) {
                r--;
            }

            if (l > r) {
                return true;
            }

            if (toLowerCase(s.charAt(l)) != toLowerCase(s.charAt(r))) {
                return false;
            }
            l++;
            r--;
        }
        return true;
    }
}
