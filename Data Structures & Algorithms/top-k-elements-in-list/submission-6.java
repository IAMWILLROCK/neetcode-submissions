class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : nums) {
            freq.putIfAbsent(num, 0);
            freq.put(num, freq.get(num) + 1);
        }

        List<List<Integer>> bucketSort = new ArrayList<>();
        for (int i = 0; i < nums.length + 1; i++) {
            bucketSort.add(new ArrayList<>());
        }

        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            bucketSort.get(entry.getValue()).add(entry.getKey());
        }

        int[] ans = new int[k];
        for (int i = nums.length; i > 0 && k > 0; i--) {
            List<Integer> temp = bucketSort.get(i);
            for(int j=0; j<temp.size() && k > 0; j++){
                ans[--k] = temp.get(j);
            }
        }

        return ans;
    }
}
