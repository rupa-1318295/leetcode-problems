class Solution {
    private static final int OFFSET = 1000;

    public boolean possiblyEquals(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();
        Boolean[][][] memo = new Boolean[m + 1][n + 1][OFFSET * 2 + 1];
        return dfs(s1, s2, 0, 0, 0, memo);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff, Boolean[][][] memo) {
        int m = s1.length();
        int n = s2.length();

        if (i == m && j == n) {
            return diff == 0;
        }

        int dIdx = diff + OFFSET;
        if (memo[i][j][dIdx] != null) {
            return memo[i][j][dIdx];
        }

        boolean ans = false;

        // 1. Expand a digit run from s1 (adds to diff)
        if (i < m && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int k = i; k < m && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(s1, s2, k + 1, j, diff + val, memo)) {
                    ans = true;
                    break;
                }
            }
        }
        // 2. Expand a digit run from s2 (subtracts from diff)
        else if (j < n && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < n && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(s1, s2, i, k + 1, diff - val, memo)) {
                    ans = true;
                    break;
                }
            }
        }
        // 3. Both at letters with no pending length difference
        else if (diff == 0) {
            if (i < m && j < n && s1.charAt(i) == s2.charAt(j)) {
                ans = dfs(s1, s2, i + 1, j + 1, 0, memo);
            }
        }
        // 4. s1 has extra wildcard chars ahead -> consume a letter from s2
        else if (diff > 0) {
            if (j < n) {
                ans = dfs(s1, s2, i, j + 1, diff - 1, memo);
            }
        }
        // 5. s2 has extra wildcard chars ahead -> consume a letter from s1
        else {
            if (i < m) {
                ans = dfs(s1, s2, i + 1, j, diff + 1, memo);
            }
        }

        memo[i][j][dIdx] = ans;
        return ans;
    }
}