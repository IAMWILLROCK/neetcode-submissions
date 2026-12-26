class Solution {
    private boolean isAlphaNumeric(char c) {
        if ((int) c >= (int) 'a' && (int) c <= (int) 'z') {
            return true;
        } else if ((int) c >= (int) 'A' && (int) c <= (int) 'Z') {
            return true;
        } else if ((int) c >= (int) '0' && (int) c <= (int) '9') {
            return true;
        } else {
            return false;
        }
    }

    private int getCharValue(char c) {
        int lValue = 0;
        if ((int) c >= (int) 'A' && (int) c <= (int) 'Z') {
            lValue = c - 'A';
        } else if ((int) c >= (int) 'a' && (int) c <= (int) 'z') {
            lValue = c - 'a';
        } else {
            lValue = c - '0';
        }
        return lValue;
    }

    public boolean isPalindrome(String s) {
        int l = 0, r = s.length() - 1;
        while (l < r) {
            if (!isAlphaNumeric(s.charAt(l))) {
                l++;
                continue;
            }
            if (!isAlphaNumeric(s.charAt(r))) {
                r--;
                continue;
            }
            System.out.println(s.charAt(l) + " " + s.charAt(r));
            if (getCharValue(s.charAt(l)) != getCharValue(s.charAt(r))) {
                return false;
            }
            l++;
            r--;
        }
        return true;
    }
}
