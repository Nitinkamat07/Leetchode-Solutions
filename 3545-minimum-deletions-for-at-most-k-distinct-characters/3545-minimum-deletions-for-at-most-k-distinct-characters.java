import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int distinct = 0;

        for (char ch : s.toCharArray()) {
            if (freq[ch - 'a'] == 0) {
                distinct++;
            }
            freq[ch - 'a']++;
        }

        if (distinct <= k) {
            return 0;
        }

        Arrays.sort(freq);

        int deletions = 0;

        for (int f : freq) {
            if (f > 0 && distinct > k) {
                deletions += f;
                distinct--;
            }
        }

        return deletions;
    }
}