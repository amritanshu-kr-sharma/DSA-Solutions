/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        // In this case we will find using linear search and in this way we can easily call the each value from 1 to n through the isBadVersion() function
        // But this will comeratively slow due to TC = O(n) with the tc of the api calling and is giving TLE
        // for(int i=1; i<=n; i++) {
        //     if(isBadVersion(i)) return i;
        // }
        // return -1;

        /* 
        In this approach we will use binary search where we found that the version in the ascending order and
        It is a monotonic type means as we get the bad version the following version will also be bad.
        */
        int left = 1;
        int right = n;
        int res = -1;
        while(left <= right) {
            // we can't use (l + r) / 2 due to constraints
            int mid = left + (right - left) / 2;
            if(isBadVersion(mid)) {
                res = mid;
                right = mid - 1;    // It might be that the there will be another bad version before the mid value
            }
            else {
                left = mid + 1;     // Then the bad version will be after the mid value
            }
        }
        return res;
    }
}