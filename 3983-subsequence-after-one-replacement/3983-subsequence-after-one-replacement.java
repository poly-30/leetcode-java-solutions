class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length();
        int n = t.length();
        if (m > n) {
            return false;
        }

        int noRep = 0;  // Longest prefix of s matched with 0 replacements
        int oneRep = 0; // Longest prefix of s matched with at most 1 replacement

        for (int j = 0; j < n && oneRep < m; j++) {
            char c = t.charAt(j);

            // 1. Advance the 1-replacement state if the current character matches
            if (s.charAt(oneRep) == c) {
                oneRep++;
            }

            // 2. Or spend the 1 replacement on s[noRep] to match t[j]
            if (noRep < m) {
                oneRep = Math.max(oneRep, noRep + 1);
            }

            // 3. Advance the 0-replacement state only on an exact match
            if (noRep < m && s.charAt(noRep) == c) {
                noRep++;
            }
        }

        return oneRep == m;
    }
}
