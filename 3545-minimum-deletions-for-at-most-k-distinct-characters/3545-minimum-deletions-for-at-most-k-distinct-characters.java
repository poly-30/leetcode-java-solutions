import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int distinct = 0;

        for (int i = 0; i < s.length(); i++) {
            int idx = s.charAt(i) - 'a';
            if (freq[idx] == 0) {
                distinct++;
            }
            freq[idx]++;
        }

        int toRemove = distinct - k;
        if (toRemove <= 0) {
            return 0;
        }

        Arrays.sort(freq);
        int deletions = 0;
        int removed = 0;

        for (int count : freq) {
            if (count == 0) {
                continue;
            }
            deletions += count;
            removed++;
            if (removed == toRemove) {
                break;
            }
        }

        return deletions;
    }
}