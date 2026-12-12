class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] list = new int[n];
        list[0] = 1;
        for(int i =1; i < n; i++){
            list[i] = list[i -1] * nums[i-1];
        }
        int right= 1;
        for(int i = n-1; i >= 0; i--){
            list[i] *= right;
            right *= nums[i];
        }
        return list;
    }
}