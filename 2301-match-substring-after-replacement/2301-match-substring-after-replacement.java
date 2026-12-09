class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        if (m > n) {
            return false;
        }

        // ASCII covers uppercase/lowercase English letters and digits ('0'..'9', 'A'..'Z', 'a'..'z')
        boolean[][] canMap = new boolean[128][128];

        // A character can always remain unchanged (0 replacements)
        for (int c = 0; c < 128; c++) {
            canMap[c][c] = true;
        }

        // Record allowed one-way replacements: old -> new
        for (char[] pair : mappings) {
            canMap[pair[0]][pair[1]] = true;
        }

        // Try aligning sub at every possible starting index in s
        for (int start = 0; start <= n - m; start++) {
            boolean matched = true;
            for (int j = 0; j < m; j++) {
                char expectedSubChar = sub.charAt(j);
                char actualSChar = s.charAt(start + j);
                if (!canMap[expectedSubChar][actualSChar]) {
                    matched = false;
                    break;
                }
            }
            if (matched) {
                return true;
            }
        }

        return false;
    }
}