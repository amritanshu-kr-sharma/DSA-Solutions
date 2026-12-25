class Solution {
  static final long mod = 1000000007;

  public int findNthTerm(int n, int[] arr) {
    int len = arr.length;

    if (n < len)
      return arr[n];

    long product = 1;
    long invProduct = 1;
    long[] inverse = new long[len];

    for (int i = 0; i < len; i++) {
      if (arr[i] % mod == 0)
        return 0;

      inverse[i] = power(arr[i], mod - 2);

      product = (product * arr[i]) % mod;
      invProduct = (invProduct * inverse[i]) % mod;
    }

    long temp = 0;

    for (int i = len; i <= n; i++) {
      int index = i % len;

      temp = product;
      long invTemp = invProduct;

      product = (product * inverse[index]) % mod;
      product = (product * temp) % mod;

      invProduct = (invProduct * arr[index]) % mod;
      invProduct = (invProduct * invTemp) % mod;

      arr[index] = (int)temp;
      inverse[index] = invTemp;
    }

    return (int)temp;
  }

  private long power(long base, long exp) {
    long result = 1;
    base %= mod;

    while (exp > 0) {
      if (exp % 2 == 1) {
        result = (result * base) % mod;
      }

      base = (base * base) % mod;
      exp /= 2;
    }

    return result;
  }
}