/*
 * ==========================================
 * PROBLEM STATEMENT: Count Fertile Pyramids in a Land
 * ==========================================
 * Given an `m x n` binary matrix `grid` (`1` = fertile, `0` = barren; out-of-bounds
 * cells are barren), count the total number of pyramidal and inverse pyramidal plots:
 * - A plot must have height `h >= 2` (so > 1 cell) and consist solely of `1`s.
 * - Pyramidal plot with apex `(r, c)` and height `h`: rows `r .. r + h - 1`, with
 *   row `i` covering columns `[c - (i - r), c + (i - r)]`.
 * - Inverse pyramidal plot with apex `(r, c)` and height `h`: rows `r - h + 1 .. r`,
 *   with row `i` covering columns `[c - (r - i), c + (r - i)]`.
 *
 * Constraints:
 * 1 <= m, n <= 1000
 * 1 <= m * n <= 10^5
 * grid[i][j] is 0 or 1.
 *
 * ==========================================
 * OPTIMAL SOLUTION & APPROACH (2D Grid DP for Pyramid & Inverse Pyramid Heights)
 * ==========================================
 * - Approach:
 *   1. Pyramidal plots (top-down expansion): If `grid[i][j] == 1`, the maximum height
 *      `dp[i][j]` of a pyramid with apex `(i, j)` is `1` on the bottom row or left/right
 *      border columns, and otherwise `1 + min(dp[i + 1][j - 1], dp[i + 1][j], dp[i + 1][j + 1])`
 *      (computed bottom-up from `i = m - 1` down to `0`). A height `k = dp[i][j]` contributes
 *      `k - 1` valid pyramids of heights `2 .. k` rooted at `(i, j)`.
 *   2. Inverse pyramidal plots (bottom-up expansion): Computed top-down from `i = 0` to
 *      `m - 1`. If `grid[i][j] == 1`, `inv[i][j]` is `1` on row `0` or left/right borders,
 *      and otherwise `1 + min(inv[i - 1][j - 1], inv[i - 1][j], inv[i - 1][j + 1])`,
 *      contributing `inv[i][j] - 1` valid inverse pyramids rooted at `(i, j)`.
 *   3. Sum `dp[i][j] - 1` and `inv[i][j] - 1` across all fertile cells.
 *
 * - Complexity:
 *   - Time Complexity: O(m * n) — two passes over the `m x n` grid.
 *   - Space Complexity: O(m * n) for the DP tables.
 */

class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int ans = 0;
        int[][] dp = new int[m][n];

        for (int i = m - 1; i >= 0; --i) {
            for (int j = 0; j < n; ++j) {

                if (grid[i][j] == 1) {
                    if (i == m - 1 || j == 0 || j == n - 1) {
                        dp[i][j] = 1;
                    } 
                    else {
             dp[i][j] = 1 + Math.min(dp[i + 1][j - 1],Math.min(dp[i + 1][j], dp[i + 1][j + 1]) );
                    }
                    ans += dp[i][j] - 1;
                }
            }
        }
        dp = new int[m][n];

        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] == 1) {
                    if (i == 0 || j == 0 || j == n - 1) {
                        dp[i][j] = 1;
                    } 
                    else {
     dp[i][j] = 1 + Math.min(dp[i - 1][j - 1], Math.min(dp[i - 1][j], dp[i - 1][j + 1]));
                    }
                    ans += dp[i][j] - 1;
                }
            }
        }
        return ans;
    }
}

 
