class Solution {
    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
        /* It is 4 pointer appoarch in which 
        1 - indicates the word1 array index ie. i
        2 - indicates the word2 array index ie. j
        3 - indicates the the character index of word1 an ith index ie. p
        4 - indicates the the character index of word2 an jth index ie. q
        */
        int i=0, j=0, p=0, q=0;
        while(i < word1.length && j < word2.length) {
            if(word1[i].charAt(p) != word2[j].charAt(q)) return false;
            p++;
            q++;
            if(p == word1[i].length()) {
                i++;
                p = 0;
            }
            if(q == word2[j].length()) {
                j++;
                q = 0;
            }
        }
        // Here we are returning only when we have same length of character in the each string array
        return i == word1.length && j == word2.length;
    }
}