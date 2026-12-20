class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int ans[] = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            int temp = -1;
            for (int j = 0; j < nums2.length; j++) {
                if (nums1[i] == nums2[j]) {
                    int max = nums1[i];
                    for (int k = j; k < nums2.length; k++) {
                        if (nums2[k] > max) {
                            temp = nums2[k];
                            break;
                        }
                    }
                }
            }
            ans[i] = temp;
        }
        return ans;
    }
}