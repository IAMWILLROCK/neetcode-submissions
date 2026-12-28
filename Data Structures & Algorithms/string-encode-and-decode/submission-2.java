class Solution {
    public String encode(List<String> strs) {
        if (strs.size() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (String str : strs) {
            sb.append(str.length());
            sb.append('#');
            sb.append(str);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        if (str.length() == 0) {
            return new ArrayList<String>();
        }
        List<String> ans = new ArrayList<>();
        int i = 0, j = 0;
        while (i < str.length() && j < str.length()) {
            while (j < str.length() && str.charAt(j) != '#') {
                j++;
            }

            int strlen = Integer.parseInt(str.substring(i, j));
            ans.add(str.substring(j + 1, j + strlen + 1));
            i = j + strlen + 1;
            j = i + 1;
        }
        return ans;
    }
}
