class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        int a1[] = new int[n];
        for(int i=0; i<n; i++) {
            a1[i] = a * (i + 1);
        }
        int b1[] = new int[n];
        for(int i=0; i<n; i++) {
            b1[i] = b * (i + 1);
        }
        int c1[] = new int[n];
        for(int i=0; i<n; i++) {
            c1[i] = c * (i + 1);
        }
        ArrayList<Integer> ans = new ArrayList<>();
        int ai = 0, bi = 0, ci = 0;
        while(ans.size() < n) {
            if(a1[ai] <= b1[bi] && a1[ai] <= c1[ci]) {
                if(!ans.contains(a1[ai])) {
                    ans.add(a1[ai]);
                }
                ai++;
            }
            else if(b1[bi] <= a1[ai] && b1[bi] <= c1[ci]) {
                if(!ans.contains(b1[bi])) {
                    ans.add(b1[bi]);
                }
                bi++;
            }
            else {
                if(!ans.contains(c1[ci])) {
                    ans.add(c1[ci]);
                }
                ci++;
            }
            // if(ans.size() == n) break;
        }
        return ans.get(n-1);
    }
}