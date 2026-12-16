class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int[] endLen = new int[n];
        endLen[0] = 1;
        int ans = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i - 1] <= nums[i]) {
                endLen[i] = endLen[i - 1] + 1;
            } else {
                endLen[i] = 1;
            }
            ans = Math.max(ans, endLen[i]);
        }

        int[] startLen = new int[n];
        startLen[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                startLen[i] = startLen[i + 1] + 1;
            } else {
                startLen[i] = 1;
            }
        }

        for (int i = 0; i < n; i++) {
            int left = (i > 0) ? endLen[i - 1] : 0;
            int right = (i + 1 < n) ? startLen[i + 1] : 0;

            if (i > 0 && i + 1 < n && nums[i - 1] <= nums[i + 1]) {
                ans = Math.max(ans, left + 1 + right);
            } else {
                ans = Math.max(ans, Math.max(left + 1, 1 + right));
            }
        }

        return ans;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna