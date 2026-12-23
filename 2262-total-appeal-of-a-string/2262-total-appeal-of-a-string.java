class Solution {
    public long appealSum(String s) {
        int[] lastPos = new int[26];
        Arrays.fill(lastPos, -1);

        long totalAppeal = 0;
        long currentEndingAppeal = 0;

        for (int i = 0; i < s.length(); i++) {
            int ch = s.charAt(i) - 'a';
            currentEndingAppeal += (i - lastPos[ch]);
            totalAppeal += currentEndingAppeal;
            lastPos[ch] = i;
        }

        return totalAppeal;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna