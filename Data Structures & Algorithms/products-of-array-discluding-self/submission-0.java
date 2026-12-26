class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] ans = new int[nums.length];
        int[] leftProd = new int[nums.length];
        for(int i=nums.length-1; i>=0; i--){
            if(i==nums.length-1){
                leftProd[i] = nums[i];
            } else {
                leftProd[i] = nums[i] * leftProd[i+1];
            }
        }
        int rightProduct = nums[0];
        for(int i=0; i<nums.length; i++){
            if(i==0){
                ans[i] = leftProd[i+1];
            } else if(i==nums.length-1){
                ans[i] = rightProduct;
            } else {
                ans[i] = rightProduct * leftProd[i+1];
                rightProduct *= nums[i];
            }
        }
        return ans;
    }
}  
