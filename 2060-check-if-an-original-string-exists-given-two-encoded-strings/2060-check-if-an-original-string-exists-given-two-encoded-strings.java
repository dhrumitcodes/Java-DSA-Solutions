class Solution {
    private String s1, s2;
    private int n, m;
    private Set<Long> visited;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.n = s1.length();
        this.m = s2.length();
        this.visited = new HashSet<>();
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n && j == m) {
            return diff == 0;
        }

        long key = (((long) i) << 32) | (((long) j) << 16) | (diff + 2000L);
        if (!visited.add(key)) {
            return false;
        }
        if (diff > 0) {
            if (j < m && Character.isDigit(s2.charAt(j))) {
                int val = 0;
                for (int k = j; k < m && Character.isDigit(s2.charAt(k)); k++) {
                    val = val * 10 + (s2.charAt(k) - '0');
                    if (dfs(i, k + 1, diff - val)) {
                        return true;
                    }
                }
            } else if (j < m) {
                return dfs(i, j + 1, diff - 1);
            }
            return false;
        }
        if (diff < 0) {
            if (i < n && Character.isDigit(s1.charAt(i))) {
                int val = 0;
                for (int k = i; k < n && Character.isDigit(s1.charAt(k)); k++) {
                    val = val * 10 + (s1.charAt(k) - '0');
                    if (dfs(k + 1, j, diff + val)) {
                        return true;
                    }
                }
            } else if (i < n) {
                return dfs(i + 1, j, diff + 1);
            }
            return false;
        }
        if (i < n && j < m && Character.isLetter(s1.charAt(i)) && Character.isLetter(s2.charAt(j))) {
            return s1.charAt(i) == s2.charAt(j) && dfs(i + 1, j + 1, 0);
        }
        if (i < n && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int k = i; k < n && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(k + 1, j, diff + val)) {
                    return true;
                }
            }
        }
        if (j < m && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < m && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(i, k + 1, diff - val)) {
                    return true;
                }
            }
        }

        return false;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna