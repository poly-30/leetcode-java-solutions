class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] canReplace = new boolean[128][128];
        for (char[] map : mappings) {
            canReplace[map[0]][map[1]] = true;
        }

        int m = s.length();
        int n = sub.length();

        for (int i = 0; i <= m - n; i++) {
            boolean isMatch = true;
            for (int j = 0; j < n; j++) {
                char sChar = s.charAt(i + j);
                char subChar = sub.charAt(j);
                if (sChar != subChar && !canReplace[subChar][sChar]) {
                    isMatch = false;
                    break;
                }
            }
            if (isMatch) {
                return true;
            }
        }

        return false;
    }
}
