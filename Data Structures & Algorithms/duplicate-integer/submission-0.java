class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> numbersSeen = new HashSet<>();
        for(int i=0; i<nums.length; i++){
            if(numbersSeen.contains(nums[i])){
                return true;
            }
            numbersSeen.add(nums[i]);
        }
        return false;
    }
}