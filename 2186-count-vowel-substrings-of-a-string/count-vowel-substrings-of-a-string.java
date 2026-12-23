class Solution {
    public int countVowelSubstrings(String word) {
        /*
        In this i have use the Nested loop and HashSet
        the two loop where i represent the starting index while j represent the ending index
        And we will use hashset that will store the unique vowels
        If a consonant found break the inner loop
        Finally when the hashset size become 5 increase the count
        */
        int ans = 0;
        for(int i=0; i<word.length(); i++) {
            HashSet<Character> vowSet = new HashSet<>();
            for(int j=i; j<word.length(); j++) {
                char ch = word.charAt(j);
                if("aeiou".indexOf(ch) == -1) {
                    break;
                }
                vowSet.add(ch);
                if(vowSet.size() == 5) {
                    ans++;
                }
            }
        }
        return ans;
    }
}