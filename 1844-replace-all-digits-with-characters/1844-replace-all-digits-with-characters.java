class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (i % 2 == 0) {
                sb.append(s.charAt(i));
            } else {
                sb.append(shift(s.charAt(i - 1), s.charAt(i) - '0'));
            }
        }
        return sb.toString();
    }

    private char shift(char c, int x) {
        char curr = c;
        for (int step = 0; step < x; step++) {
            curr++;
        }
        return curr;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna