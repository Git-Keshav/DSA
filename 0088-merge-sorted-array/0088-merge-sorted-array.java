class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int first = m -1;
        int second = n -1;
        int ans = n +m -1;

        while(first >= 0 && second >= 0){
            if(nums1[first] > nums2[second]){
                nums1[ans] = nums1[first];
                first--;
            }else{
                nums1[ans] = nums2[second];
                second--;
            }
            ans--;
        }
        while(second >= 0){
            nums1[ans] = nums2[second];
            ans--;
            second--;
        }
    }
}