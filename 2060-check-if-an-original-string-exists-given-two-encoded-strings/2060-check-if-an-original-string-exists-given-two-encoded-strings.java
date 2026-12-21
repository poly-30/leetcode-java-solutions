class Solution {
    private Boolean[][][] memo;

    public boolean possiblyEquals(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();
        // Difference in unconsumed wildcard lengths can range from roughly -1000 to +1000
        memo = new Boolean[m + 1][n + 1][2000];
        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff) {
        int m = s1.length();
        int n = s2.length();

        if (i == m && j == n) {
            return diff == 0;
        }

        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }

        // Case 1: Current character in s1 is a digit
        if (i < m && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for (int k = i; k < m && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + (s1.charAt(k) - '0');
                if (dfs(s1, s2, k + 1, j, diff + num)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
            return memo[i][j][diff + 1000] = false;
        }

        // Case 2: Current character in s2 is a digit
        if (j < n && Character.isDigit(s2.charAt(j))) {
            int num = 0;
            for (int k = j; k < n && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + (s2.charAt(k) - '0');
                if (dfs(s1, s2, i, k + 1, diff - num)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
            return memo[i][j][diff + 1000] = false;
        }

        // Case 3: Both pointers are at letters (or end of string) with no active wildcard balance
        if (diff == 0) {
            if (i < m && j < n && s1.charAt(i) == s2.charAt(j)) {
                return memo[i][j][diff + 1000] = dfs(s1, s2, i + 1, j + 1, 0);
            }
            return memo[i][j][diff + 1000] = false;
        }

        // Case 4: s1 has an excess wildcard length (diff > 0), consume a letter from s2
        if (diff > 0) {
            if (j < n) {
                return memo[i][j][diff + 1000] = dfs(s1, s2, i, j + 1, diff - 1);
            }
            return memo[i][j][diff + 1000] = false;
        }

        // Case 5: s2 has an excess wildcard length (diff < 0), consume a letter from s1
        if (i < m) {
            return memo[i][j][diff + 1000] = dfs(s1, s2, i + 1, j, diff + 1);
        }
        return memo[i][j][diff + 1000] = false;
    }
}
