class Solution {
    public int characterReplacement(String s, int k) {
        int[] freqMap = new int[26];
        Arrays.fill(freqMap, 0);
        int l=0;
        int ans = 0; int maxf = 0;
        for(int r=0; r<s.length(); r++){
            freqMap[s.charAt(r)-'A']++;
            maxf = Math.max(maxf, freqMap[s.charAt(r)-'A']);
            while((r-l+1)-maxf > k){
                freqMap[s.charAt(l)-'A']--;
                l++;
            }
            ans = Math.max(ans, r-l+1);
        }
        return ans;
    }
}
