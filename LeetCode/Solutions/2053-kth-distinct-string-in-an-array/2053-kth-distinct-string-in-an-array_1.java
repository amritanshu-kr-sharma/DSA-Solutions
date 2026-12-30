class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String, Integer> str = new HashMap<>();
        for(String s : arr) {
            str.put(s, str.getOrDefault(s,0)+1);
        }
        ArrayList<String> ans = new ArrayList<>();
        for(String s : arr) {
            if(str.get(s) == 1) ans.add(s);
        }
        if(ans.size() >= k) return ans.get(k-1);
        return "";
    }
}