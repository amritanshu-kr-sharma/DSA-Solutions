class Solution {
    public int countSubarrays(int[] arr, int l, int r) {
        // code here
        /*
        In this method we find the max value in each of the subarray if the max value is
        b/t l and r then it will be valid 
        And TC = O(n^2)
        BUt it will give TLE 
        */
        // int cnt = 0;
        // for(int i=0; i<arr.length; i++) {
        //     int max = Integer.MIN_VALUE;
        //     for(int j=i; j<arr.length; j++) {
        //         max = Math.max(max, arr[j]);
        //         if(max >= l && max <= r) {
        //             cnt++;
        //         }
        //     }
        // }
        // return cnt;
        
        /*
        Optimal Approah In this TC = O(n)
        in this method we will 
        Instead of generating every possible subarray and checking its maximum element, 
        we divide the problem into two parts:
        - Count all subarrays whose maximum element is less than or equal to r.
        - Count all subarrays whose maximum element is less than l.
        - Subtract the second count from the first count to obtain the desired result.
        */
        return cnt(arr, r) - cnt(arr, l-1);
    }
    
    private int cnt(int[] arr, int x) {
        int ttl = 0;
        int count = 0;
        for(int num : arr) {
            if(num <= x) {
                count++;
            }
            else {
                count = 0;
            }
            ttl += count;
        }
        return ttl;
    }
}