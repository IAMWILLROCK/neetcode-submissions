class Solution {
    public String encode(List<String> strs) {
        if (strs.isEmpty()) {
            return "";
        }
        StringBuilder encoded = new StringBuilder();
        for (String str : strs) {
            encoded.append(str.length());
            encoded.append(",");
            encoded.append(str);
        }
        return encoded.toString();
    }

    public List<String> decode(String str) {
        if (str.isEmpty()) {
            return new ArrayList<>();
        }
        List<String> decoded = new ArrayList<>();
        int i = 0;
        while (i < str.length()) {
            int j = i;
            while (j < str.length() && str.charAt(j) != ',') {
                j++;
            }
            int length = Integer.parseInt(str.substring(i, j));
            i = j + length;
            int start = j + 1;
            int end = start + length;
            String temp = str.substring(start, end);
            i = end;
            decoded.add(temp);
        }
        return decoded;
    }
}
