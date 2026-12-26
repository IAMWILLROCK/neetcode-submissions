class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> ans = new HashMap<>();
        for(String str : strs){
            int[] freqArray = new int[26];
            for(char c : str.toCharArray()){
                freqArray[c-'a']++;
            }
            String key = Arrays.toString(freqArray);
            ans.putIfAbsent(key, new ArrayList<String>());
            ans.get(key).add(str);
        }
        return new ArrayList<>(ans.values());
    }
}
