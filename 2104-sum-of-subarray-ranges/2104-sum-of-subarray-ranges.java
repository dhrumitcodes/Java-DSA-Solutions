class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long total = 0;

        for (int i = 0; i < n; i++) {
            int minVal = nums[i];
            int maxVal = nums[i];
            for (int j = i; j < n; j++) {
                if (nums[j] < minVal) minVal = nums[j];
                if (nums[j] > maxVal) maxVal = nums[j];
                total += (long) maxVal - minVal;
            }
        }

        return total;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna