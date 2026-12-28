class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            set.add(nums[i]);
        }

        int ans = 0;
        for (int num : set) {
            if (set.contains(num - 1))
                continue;
            int len = 1;
            while (set.contains(num + len)) len++;
            ans = Math.max(ans, len);
        }
        return ans;
    }
}
