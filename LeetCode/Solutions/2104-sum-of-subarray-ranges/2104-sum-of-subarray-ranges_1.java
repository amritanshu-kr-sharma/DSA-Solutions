class Solution {
    public long subArrayRanges(int[] nums) {
        // In this approach we had simply travrse the subarray and with the help of min and max it is easy to find the min and max at each subarray
        long ans = 0;
        for(int i=0; i<nums.length; i++) {
            long min = nums[i];
            long max = nums[i];
            for(int j=i; j<nums.length; j++) {
                min = Math.min(min, nums[j]);
                max = Math.max(max, nums[j]);
                // We are updating here because at every index we will have another sub array
                ans += max - min;
            }
        }
        return ans;
    }
}