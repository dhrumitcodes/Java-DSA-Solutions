class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereqMask = new int[n];
        for (int[] e : edges) {
            int u = e[0];
            int v = e[1];
            prereqMask[v] |= (1 << u);
        }

        int fullMask = (1 << n) - 1;
        long[] dp = new long[1 << n];
        Arrays.fill(dp, Long.MIN_VALUE / 4);
        dp[0] = 0L;

        for (int mask = 0; mask < fullMask; mask++) {
            long curProfit = dp[mask];
            if (curProfit == Long.MIN_VALUE / 4) {
                continue;
            }

            int pos = Integer.bitCount(mask) + 1;
            for (int u = 0; u < n; u++) {
                if ((mask & (1 << u)) != 0) {
                    continue;
                }
                if ((mask & prereqMask[u]) == prereqMask[u]) {
                    int nextMask = mask | (1 << u);
                    long candidate = curProfit + (long) score[u] * pos;
                    if (candidate > dp[nextMask]) {
                        dp[nextMask] = candidate;
                    }
                }
            }
        }

        return (int) dp[fullMask];
    }

    public static void main(String[] args) {
        Solution solver = new Solution();

        int n1 = 2;
        int[][] edges1 = {{0, 1}};
        int[] score1 = {2, 3};
        System.out.println(solver.maxProfit(n1, edges1, score1)); // 8

        int n2 = 3;
        int[][] edges2 = {{0, 1}, {0, 2}};
        int[] score2 = {1, 6, 3};
        System.out.println(solver.maxProfit(n2, edges2, score2)); 
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna