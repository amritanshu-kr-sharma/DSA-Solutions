class Solution {
    public int minSubsets(int[] arr) {
        // code here
        Arrays.sort(arr);
        int cnt = 1;
        int max = 1;
        for(int i=1; i<arr.length; i++) {
            if(arr[i] == arr[i-1]) {
                cnt++;
                max = Math.max(max, cnt);
            }
            else cnt = 1;
        }
        return max;
    }
}