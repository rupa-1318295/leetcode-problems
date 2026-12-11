class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }

        int a = 0; // matched length with 0 replacements
        int b = 0; // matched length with at most 1 replacement

        for (int j = 0; j < m; j++) {
            char ch = t.charAt(j);

            int nextB = b;
            if (b < n && ch == s.charAt(b)) {
                nextB = b + 1;
            }
            // Using `ch` at index j to replace s[a] advances progress to a + 1
            b = Math.max(a + 1, nextB);

            if (a < n && ch == s.charAt(a)) {
                a++;
            }

            if (b >= n) {
                return true;
            }
        }

        return b >= n;
    }
}