class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNums = new long[n + 1];
        long[] prefCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefNums[i + 1] = prefNums[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }
        long[] dp = new long[n + 1];
        dp[n] = 0;

        for (int l = n - 1; l >= 0; l--) {
            long suffixCost = prefCost[n] - prefCost[l];
            long shiftCost = (long) k * suffixCost;
            long best = Long.MAX_VALUE;

            for (int r = l; r < n; r++) {
                long subCost = prefCost[r + 1] - prefCost[l];
                long current = prefNums[r + 1] * subCost + shiftCost + dp[r + 1];
                if (current < best) {
                    best = current;
                }
            }
            dp[l] = best;
        }

        return dp[0];
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna