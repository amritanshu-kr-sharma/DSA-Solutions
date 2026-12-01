class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        int a1[] = new int[n];
        for(int i=0; i<n; i++) {
            a1[i] = a * (i + 1);
        }
        int b1[] = new int[n];
        for(int i=0; i<n; i++) {
            b1[i] = a * (i + 1);
        }
        int c1[] = new int[n];
        for(int i=0; i<n; i++) {
            c1[i] = a * (i + 1);
        }
        int ans[] = new int[n];
        int ai = 1, bi = 1, ci = 1;
        for(int i=1; i<=n; i++) {
            if(a1[ai] > b1[bi] && a1[ai] > c1[ci]) {
                ans[i] = a1[ai];
                ai++;
            }
            else if(b1[bi] > a1[ai] && b1[bi] > c1[ci]) {
                ans[i] = b1[bi];
                bi++;
            }
            else {
                ans[i] = c1[ci];
                ci++;
            }
            if(i == n) break;
        }
        return ans[n];
    }
}