class Solution {
    public String kthDistinct(String[] arr, int k) {
        // In this approach 1stly I count the repetition each character then store the each distinct charater in a ArrayList then return (k-1) value but here are take more space on creating the new array list
        HashMap<String, Integer> str = new HashMap<>();
        for(String s : arr) {
            str.put(s, str.getOrDefault(s,0)+1);
        }
        // ArrayList<String> ans = new ArrayList<>();
        // for(String s : arr) {
        //     if(str.get(s) == 1) ans.add(s);
        // }
        // if(ans.size() >= k) return ans.get(k-1);
        // return "";

        // 2nd time we are finding the kth value without storing the distinct value in the Array list 
        for(String s : arr) {
            if(str.get(s) == 1) {
                // decrease the value of K and when we will have the k = 0 then that will be my ans
                k--;
            }
            // As we have k = 0 then we will have required value ie. s 
            if(k == 0) return s;
        }
        return "";
    }
}