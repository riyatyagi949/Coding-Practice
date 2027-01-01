/*
 * ==========================================
 * PROBLEM STATEMENT: First Bad Version
 * ==========================================
 * Given `n` versions `[1, 2, ..., n]` and an API `isBadVersion(version)` that is
 * monotonic (`false` for all versions before the first bad version, `true` for that
 * version and all subsequent ones), find the first bad version while minimizing API calls.
 *
 * Constraints:
 * 1 <= bad <= n <= 2^31 - 1
 *
 * ==========================================
 * OPTIMAL SOLUTION & APPROACH (Overflow-Safe Binary Search)
 * ==========================================
 * - Approach:
 *   1. Maintain search bounds `left = 1` and `right = n`.
 *   2. While `left < right`:
 *      - Compute `mid = left + (right - left) / 2` to avoid 32-bit integer overflow.
 *      - If `isBadVersion(mid)` is `true`, the first bad version is at or before `mid`,
 *        so set `right = mid`.
 *      - Otherwise, all versions `<= mid` are good, so set `left = mid + 1`.
 *   3. Return `left` when the bounds converge.
 *
 * - Complexity:
 *   - Time Complexity: O(log n) — at most `ceil(log2(n))` calls to `isBadVersion`.
 *   - Space Complexity: O(1) auxiliary space.
 */

/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int left = 1;
        int right = n;

        while (left < right) {
            int mid = left + (right - left) / 2;
            if (isBadVersion(mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }
}
