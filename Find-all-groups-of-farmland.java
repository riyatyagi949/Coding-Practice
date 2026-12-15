/*
 * ==========================================
 * PROBLEM STATEMENT: Find All Groups of Farmland
 * ==========================================
 * Given an `m x n` binary matrix `land` where `1` represents farmland and `0` represents
 * forested land, groups of `1`s are disjoint axis-aligned rectangles (no two groups are
 * 4-directionally adjacent). For each rectangular group with top-left corner `(r1, c1)`
 * and bottom-right corner `(r2, c2)`, output `[r1, c1, r2, c2]`. Return all groups in
 * any order (`[]` if none exist).
 *
 * Constraints:
 * 1 <= m, n <= 300
 * `land[i][j]` is `0` or `1`.
 * Groups of farmland are rectangular in shape.
 *
 * ==========================================
 * OPTIMAL SOLUTION & APPROACH (Top-Left Anchor + Direct Boundary Walk)
 * ==========================================
 * - Approach:
 *   1. Scan `land` in row-major order (`i` from `0` to `m - 1`, `j` from `0` to `n - 1`).
 *   2. Whenever `land[i][j] == 1` is encountered, because we scan top-to-bottom and
 *      left-to-right and groups are non-adjacent axis-aligned rectangles, `(i, j)` is
 *      guaranteed to be the top-left corner `(r1, c1)` of a new farmland group.
 *   3. Extend `r2` downward while `r2 + 1 < m && land[r2 + 1][c1] == 1`, and extend `c2`
 *      rightward while `c2 + 1 < n && land[r1][c2 + 1] == 1`.
 *   4. Mark all cells in `[r1..r2][c1..c2]` as `0` so they are not re-visited.
 *
 * - Complexity:
 *   - Time Complexity: O(m * n) — each cell in `land` is visited at most a constant
 *     number of times across boundary extension and clearing.
 *   - Space Complexity: O(1) auxiliary space excluding the output list/array.
 */

import java.util.ArrayList;
import java.util.List;

class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        List<int[]> groups = new ArrayList<>();

        for (int r1 = 0; r1 < m; r1++) {
            for (int c1 = 0; c1 < n; c1++) {
                if (land[r1][c1] == 1) {
                    int r2 = r1;
                    while (r2 + 1 < m && land[r2 + 1][c1] == 1) {
                        r2++;
                    }

                    int c2 = c1;
                    while (c2 + 1 < n && land[r1][c2 + 1] == 1) {
                        c2++;
                    }

                    for (int r = r1; r <= r2; r++) {
                        for (int c = c1; c <= c2; c++) {
                            land[r][c] = 0;
                        }
                    }

                    groups.add(new int[]{r1, c1, r2, c2});
                }
            }
        }

        return groups.toArray(new int[groups.size()][]);
    }
}
