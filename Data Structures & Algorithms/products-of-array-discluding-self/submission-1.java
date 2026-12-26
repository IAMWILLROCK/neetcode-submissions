class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] rightProduct = new int[nums.length];
        rightProduct[nums.length-1] = nums[nums.length-1];
        for(int i=nums.length-2; i>=0; i--){
            rightProduct[i] = rightProduct[i+1] * nums[i];
        }
        int leftProduct = nums[0];
        int[] ans = new int[nums.length];
        for(int i=0; i<nums.length; i++){
            if(i==0){
                ans[i] = rightProduct[i+1];
            } else if(i==nums.length-1){
                ans[i] = leftProduct;
            }  else {
                ans[i] = leftProduct * rightProduct[i+1];
                leftProduct *= nums[i];
            }
        }
        return ans;
    }
}  
