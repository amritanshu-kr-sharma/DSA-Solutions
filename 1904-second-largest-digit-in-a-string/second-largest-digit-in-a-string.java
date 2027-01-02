class Solution {
    public int secondHighest(String s) {
        /* 
        Brute Force Approach using treeset
        1. Traverse the string and extract all numerical digits
        2. store the digits in a treeset to remove duplicate and maintain the ascending order
        3. If fewer than two distinct digits, return -1
        4. remove the largest digit and return the remaining largest digit, which is the second-largest digit
        TC = O(nlogk)
        SC  = O(k)
        */
        TreeSet<Integer> set = new TreeSet<>();
        for(int i=0; i<s.length(); i++) {
            char ch = s.charAt(i);
            if(Character.isDigit(ch)) {
                set.add(ch - '0');
            }
        }
        if(set.size() < 2) {
            return -1;
        }
        set.pollLast();
        return set.last();
    }
}