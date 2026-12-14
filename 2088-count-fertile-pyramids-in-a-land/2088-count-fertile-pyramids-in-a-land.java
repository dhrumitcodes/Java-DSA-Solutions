class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int ans = 0;
        int[][] dp = new int[m][n];
        for (int r = m - 1; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0) {
                    dp[r][c] = 0;
                } else if (r + 1 < m && c - 1 >= 0 && c + 1 < n) {
                    int minChild = Math.min(
                        dp[r + 1][c],
                        Math.min(dp[r + 1][c - 1], dp[r + 1][c + 1])
                    );
                    dp[r][c] = 1 + minChild;
                } else {
                    dp[r][c] = 1;
                }
                if (dp[r][c] > 1) {
                    ans += dp[r][c] - 1;
                }
            }
        }
        int[][] inv = new int[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0) {
                    inv[r][c] = 0;
                } else if (r - 1 >= 0 && c - 1 >= 0 && c + 1 < n) {
                    int minChild = Math.min(
                        inv[r - 1][c],
                        Math.min(inv[r - 1][c - 1], inv[r - 1][c + 1])
                    );
                    inv[r][c] = 1 + minChild;
                } else {
                    inv[r][c] = 1;
                }
                if (inv[r][c] > 1) {
                    ans += inv[r][c] - 1;
                }
            }
        }

        return ans;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna