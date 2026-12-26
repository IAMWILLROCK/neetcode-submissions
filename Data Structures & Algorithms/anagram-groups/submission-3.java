class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> ans = new HashMap<>();
        for (String str : strs) {
            int[] freq = new int[26];
            for (char c : str.toCharArray()) {
                freq[c - 'a']++;
            }
            String fingerprint = Arrays.toString(freq);
            ans.computeIfAbsent(fingerprint, k->new ArrayList<>()).add(str);
        }
        return new ArrayList<>(ans.values());
    }
}
