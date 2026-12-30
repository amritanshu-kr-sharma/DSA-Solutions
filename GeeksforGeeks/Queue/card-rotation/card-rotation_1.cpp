class Solution {
    public ArrayList<Integer> rotation(int n) {
        // code here
        /*
        In this we will use queue because we have to remove the Car from the front 
        and also we have to rotate From front to back
        In this problem to a travers from 1 to n It is tough to find the Initial arrangement 
        But if we start from the end it may easy Because from the questions as we have 
        found that remove from the 1st position and then rotate K times. 
        So, finding the initial arrangement when we'll start with 'n' In that we will rorate
        it k times but in this time we will move the last element to the front 
        */
        
        
        /*
        - Initialize an ArrayList to store all available indices from 0 to n-1.
        - Use the modulo operation to calculate the next position instead of physically rotating the cards.
        - Place the current card at the calculated available index.
        - Remove the occupied index from the ArrayList.
        - Repeat the process until all cards are placed.
        */
        ArrayList<Integer> positions = new ArrayList<>();
        ArrayList<Integer> ans = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            positions.add(i);
            ans.add(0);
        }
        int pos = 0;
        for (int k = 1; k <= n; k++) {
            pos = (pos + k) % positions.size();
            int index = positions.get(pos);
            ans.set(index, k);
            positions.remove(pos);
        }

        return ans;
    }
}