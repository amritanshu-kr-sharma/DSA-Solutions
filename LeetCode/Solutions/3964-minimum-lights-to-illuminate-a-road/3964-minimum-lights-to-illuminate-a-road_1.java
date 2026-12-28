class Solution {
    public int minLights(int[] lights) {
        /*
        We have two aim in which
        Aim 1 : Find the all unglown Bulb
            PrefixSum & Difference Array
        Aim 2 : Fill with min Bulb
        */
        int n = lights.length;
        int diff[] = new int[n + 1];
        // Record Exixting bulb
        for(int i=0; i<n; i++) {
            if(lights[i] > 0) {
                int start = Math.max(0, i - lights[i]);
                int end = Math.min(n-1, i + lights[i]);
                diff[start]++;
                diff[end + 1]--;
            }
        }
        // Calculate PrefixSum
        for(int i=1; i<n; i++) {
            diff[i] += diff[i-1];
        }

        // Place additional bulb using greedy
        int ans = 0;
        int i = 0;
        while(i < n) {
            if(diff[i] > 0) {
                i++;
            }
            else {
                ans++;
                i += 3;
            }
        }
        return ans;
    }
}