//📌Approach 1 : Recursive Binary Exponentiation (Optimal Time)
 //TC - log n and SC - log n (aux) 
class Solution {

    // WHY: To keep large results within the required limit
    private static final long MOD = 1000000007;

    public int countGoodNumbers(long n) {

        // WHY: Even indices have 5 possible digits
        long even = (n + 1) / 2;

        // WHY: Odd indices have 4 possible digits
        long odd = n / 2;

        // WHY: Total possibilities = 5^even × 4^odd
        long ans = (power(5, even) * power(4, odd)) % MOD;

        // WHY: LeetCode requires an integer return type
        return (int) ans;
    }

    private long power(long base, long exp) {

        // WHY: Any nonzero number raised to 0 is 1
        if (exp == 0) {
            return 1;
        }

        // WHY: Reduce the problem size by half
        // to achieve O(log n) time complexity
        long half = power(base, exp / 2);

        // WHY: Multiply two halves to rebuild the power
        long result = (half * half) % MOD;

        // WHY: Integer division loses one base factor
        // when the exponent is odd
        if (exp % 2 != 0) {
            result = (result * base) % MOD;
        }

        // WHY: Return the calculated power to the parent call
        return result;
    }
}
