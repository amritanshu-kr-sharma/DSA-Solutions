class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int distinct = 0;
        int ans = 0;

        // Step 1: Count character frequencies
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        // Step 2: Count distinct characters
        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                distinct++;
            }
        }

        // Step 3: Sort frequencies
        Arrays.sort(freq);

        // Step 4: Remove least frequent characters
        for (int i = 0; i < 26 && distinct > k; i++) {
            if (freq[i] > 0) {
                ans += freq[i];
                distinct--;
            }
        }

        return ans;
    }
}