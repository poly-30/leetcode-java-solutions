class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;
        int n = s.length();

        for (String word : words) {
            for (int j = 0; j < word.length(); j++) {
                if (i == n || s.charAt(i) != word.charAt(j)) {
                    return false;
                }
                i++;
            }
            if (i == n) {
                return true;
            }
        }

        return false;
    }
}