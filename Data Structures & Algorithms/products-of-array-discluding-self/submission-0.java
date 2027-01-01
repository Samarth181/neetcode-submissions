class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length - 1;
        int[] output = new int[n+1];
        int leftProd = 1;
        int rightProd = 1;
        int[] custom = new int[n+1];
        for(int i = n; i >= 0; i--){
            custom[i] = leftProd;
            leftProd *= nums[i];
        }
        for(int j = 0; j <= n; j++){
            output[j] = rightProd * custom[j];
            rightProd *= nums[j];
        }
        return output;
    }
}  
