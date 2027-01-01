class Solution {
    public int minDecreasingSub(ArrayList<Integer> arr) {
        // code here
        /*
        Approach: Greedy + Binary Search (Upper Bound)
        1. Maintain a sorted list of the last elements of all
           decreasing subsequences.
        2. For each element, find the first element strictly
           greater than the current element using binary search.
        3. If found, replace it with the current element.
        4. Otherwise, create a new subsequence.
        5. Return the size of the list.
        Time Complexity: O(N log N)
        Space Complexity: O(N)
        */
        ArrayList<Integer> res = new ArrayList<>();
        
        for(int num : arr) {
            int low = 0;
            int high = res.size();
            
            while(low < high) {
                int mid = low + (high - low) / 2;
                if(res.get(mid) <= num) {
                    low = mid + 1;
                }
                else {
                    high = mid;
                }
            }
            if(low == res.size()) {
                res.add(num);
            }
            else {
                res.set(low, num);
            }
        }
        return res.size();
    }
}