class Solution {
  public int subarrayRanges(int[] arr) {
    // code here
    // In this step we will use the two loop and each time we will check the min
    // and max value But this will give TLE due to TC = O(n^2) we need to solve
    // in TC = O(n) int n = arr.length; int sum = 0; for(int i=0; i<n; i++) {
    //     int max = arr[i];
    //     int min = arr[i];
    //     for(int j=i; j<n;  j++) {
    //         max = Math.max(max, arr[j]);
    //         min = Math.min(min, arr[j]);
    //         sum += max - min;
    //     }
    // }
    // return sum;

    // Now we will use monotonic Stack
    long maxSum = sumOfMaximums(arr);
    long minSum = sumOfMinimums(arr);

    return (int)(maxSum - minSum);
  }
  
  private long sumOfMinimums(int[] arr) {
    Stack<Integer> st = new Stack<>();
    int n = arr.length;
    long sum = 0;

    for (int i = 0; i <= n; i++) {

      while (!st.isEmpty() && (i == n || arr[st.peek()] >= arr[i])) {

        int mid = st.pop();

        int left = st.isEmpty() ? -1 : st.peek();
        int right = i;

        sum += (long)arr[mid] * (mid - left) * (right - mid);
      }

      if (i < n) {
        st.push(i);
      }
    }

    return sum;
  }

  private long sumOfMaximums(int[] arr) {
    Stack<Integer> st = new Stack<>();
    int n = arr.length;
    long sum = 0;

    for (int i = 0; i <= n; i++) {

      while (!st.isEmpty() && (i == n || arr[st.peek()] <= arr[i])) {

        int mid = st.pop();

        int left = st.isEmpty() ? -1 : st.peek();
        int right = i;

        sum += (long)arr[mid] * (mid - left) * (right - mid);
      }

      if (i < n) {
        st.push(i);
      }
    }

    return sum;
  }
}