class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : nums) {
            freq.putIfAbsent(num, 0);
            freq.put(num, freq.get(num) + 1);
        }
        PriorityQueue<List<Integer>> minHeap =
            new PriorityQueue<>((a, b) -> Integer.compare(a.get(0), b.get(0)));
        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            minHeap.add(List.of(entry.getValue(), entry.getKey()));
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
        int[] ans = new int[k];
        for (int i = 0; i < k; i++) {
            ans[i] = minHeap.poll().get(1);
        }
        return ans;
    }
}
