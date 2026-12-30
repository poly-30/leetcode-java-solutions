class Solution {
    public String mergeAlternately(String word1, String word2) {
        int n1 = word1.length();
        int n2 = word2.length();
        StringBuilder merged = new StringBuilder(n1 + n2);

        int i = 0;
        int j = 0;

        while (i < n1 || j < n2) {
            if (i < n1) {
                merged.append(word1.charAt(i));
                i++;
            }
            if (j < n2) {
                merged.append(word2.charAt(j));
                j++;
            }
        }

        return merged.toString();
    }
}