class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);

        long M = 100_000L;
        long p1 = (long) nums[n - 1] * nums[n - 2] * nums[n - 3];
        long p2 = (long) nums[n - 1] * nums[0] * nums[1];
        long ans = Math.max(p1, p2);

        long[] pairProds = {
            (long) nums[0] * nums[1],
            (long) nums[n - 2] * nums[n - 1],
            (long) nums[0] * nums[n - 1],
            (long) nums[0] * nums[n - 2],
            (long) nums[1] * nums[n - 1]
        };

        for (long prod : pairProds) {
            ans = Math.max(ans, M * Math.abs(prod));
        }

        return ans;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna