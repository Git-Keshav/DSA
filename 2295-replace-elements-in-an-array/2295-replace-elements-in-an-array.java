class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            map.put(nums[i], i);
        }
        for(int[] item : operations){
            int oldVal = item[0];
            int newVal = item[1];

            int ind = map.get(oldVal);
            map.remove(oldVal);
            map.put(newVal, ind);

            nums[ind] = newVal;
        }
        return nums;
    }
}