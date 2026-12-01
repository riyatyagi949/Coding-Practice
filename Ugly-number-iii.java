/*
 * ==========================================
 * PROBLEM STATEMENT: Ugly Number III
 * ==========================================
 * An ugly number is a positive integer divisible by `a`, `b`, or `c`.
 * Given four integers `n`, `a`, `b`, and `c`, return the `n`th ugly number.
 *
 * Constraints:
 * 1 <= n, a, b, c <= 10^9
 * 1 <= a * b * c <= 10^18
 * Result lies in [1, 2 * 10^9].
 *
 * ==========================================
 * OPTIMAL SOLUTION & APPROACH (Binary Search + Inclusion-Exclusion)
 * ==========================================
 * - Approach:
 *   1. The count of ugly numbers `<= x` is monotonic in `x`. By the Principle of
 *      Inclusion-Exclusion:
 *      `count(x) = x/a + x/b + x/c - x/lcm(a,b) - x/lcm(b,c) - x/lcm(a,c) + x/lcm(a,b,c)`
 *      where integer division gives the number of positive multiples `<= x`.
 *   2. Guard LCM computations with `long` and clamp overflow to `Long.MAX_VALUE`
 *      (`safeLcm`) so `a * b * c` or intermediate products never wrap around.
 *   3. Binary search `x` in `[1, 2_000_000_000L]` for the smallest `x` such that
 *      `count(x) >= n`.
 *
 * - Complexity:
 *   - Time Complexity: O(log(maxAns) + log(min(a,b,c))) — binary search over `[1, 2*10^9]`
 *     takes ~31 steps, each computing GCD/LCM in logarithmic time.
 *   - Space Complexity: O(1) auxiliary space.
 */

class Solution {
    private static final long MAX_ANS = 2_000_000_000L;

    public int nthUglyNumber(int n, int a, int b, int c) {
        long la = a, lb = b, lc = c;
        long ab = safeLcm(la, lb);
        long bc = safeLcm(lb, lc);
        long ac = safeLcm(la, lc);
        long abc = safeLcm(ab, lc);

        long lo = 1L;
        long hi = MAX_ANS;

        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            long uglyCount = countUglyUpTo(mid, la, lb, lc, ab, bc, ac, abc);

            if (uglyCount >= n) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }

        return (int) lo;
    }

    private long countUglyUpTo(long x, long a, long b, long c, long ab, long bc, long ac, long abc) {
        return (x / a) + (x / b) + (x / c)
                - (x / ab) - (x / bc) - (x / ac)
                + (x / abc);
    }

    private long safeLcm(long x, long y) {
        long g = gcd(x, y);
        long div = x / g;
        if (y > 0 && div > Long.MAX_VALUE / y) {
            return Long.MAX_VALUE;
        }
        return div * y;
    }

    private long gcd(long x, long y) {
        while (y != 0L) {
            long rem = x % y;
            x = y;
            y = rem;
        }
        return x;
    }
}
