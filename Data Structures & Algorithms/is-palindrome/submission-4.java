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
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9');
    }

    public boolean isPalindrome(String s) {
        int l = 0, r = s.length() - 1;
        while (l < r) {
            while (l < r && !isAlphanumeric(s.charAt(l))) {
                l++;
            }
            while (l < r && !isAlphanumeric(s.charAt(r))) {
                r--;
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
