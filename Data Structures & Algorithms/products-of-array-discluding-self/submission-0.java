class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int left = 1;
        int right = 1;
        int[] output = new int[n];
        for (int i=0; i<n; i++){
            output[i] = left;
            left*=nums[i];
        }
        for(int j=n-1; j>=0; j--){
                output[j]*=right;
                right*=nums[j];
        }
        return output;
    }
}  
