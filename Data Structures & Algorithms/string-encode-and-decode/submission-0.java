class Solution {

    public String encode(List<String> strs) {
        StringBuilder str = new StringBuilder();
        for(String s : strs){
            str.append(Integer.toString(s.length()));
            str.append("#");
            str.append(s);
        }
        return str.toString();
    }

    public List<String> decode(String str) {
         List<String> ans = new ArrayList<>();
        for(int i=0; i<str.length(); i++){
            int index = i;
            while(Character.isDigit(str.charAt(i))){
                i++;
            }
            int len = Integer.parseInt(str.substring(index, i));
            ans.add(str.substring(i+1, i+len+1));
            i = i + len;
        }
        return ans;
    }
}
