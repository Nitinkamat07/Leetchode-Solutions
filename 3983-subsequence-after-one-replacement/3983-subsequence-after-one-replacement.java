class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) return false;

        int exact = 0;
        int replaced = 0;

        for (int i = 0; i < m; i++) {
            char c = t.charAt(i);

            if (replaced < n && s.charAt(replaced) == c) {
                replaced++;
            }

            replaced = Math.max(replaced, Math.min(n, exact + 1));

            if (exact < n && s.charAt(exact) == c) {
                exact++;
            }

            if (replaced == n) return true;
        }

        return false;
    }
}