class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();
        for(int num : nums){
            count.put(num, count.getOrDefault(num, 0) + 1);
        }
        List<List<Integer>> countArr = new ArrayList<>(nums.length+1);
        for(int i=0; i<nums.length+1; i++){
            countArr.add(new ArrayList<>());
        }
        for(Map.Entry<Integer, Integer> entry : count.entrySet()){
            countArr.get(entry.getValue()).add(entry.getKey());
        }

        int[] ans = new int[k];
        for (int i = countArr.size() - 1; i >= 0; i--) {
            int arrLen = countArr.get(i).size();
            while (arrLen > 0 && k >= 0) {
                ans[k-1] = countArr.get(i).get(arrLen-1);
                k--;
                arrLen--;
            }
            if(k==0) break;
        }
        return ans;
    }
}
