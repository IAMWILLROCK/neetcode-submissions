class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> seen = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            int complement = target-nums[i];
            if(seen.containsKey(complement)){
                int seenIndex = seen.get(complement);
                if(i<seenIndex){
                 return new int[]{i, seenIndex};
                }else {
                    return new int[]{seenIndex, i};
                }
            }
            seen.put(nums[i], i);
        }
        return new int[]{};
    }
}
