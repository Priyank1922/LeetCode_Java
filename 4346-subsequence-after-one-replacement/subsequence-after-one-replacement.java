class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) return false;

        int[] pref = new int[n + 1];
        pref[0] = -1;

        int p = 0;
        for (int i = 0; i < n; i++) {
            while (p < m && t.charAt(p) != s.charAt(i)) {
                p++;
            }

            if (p < m) {
                pref[i + 1] = p;
                p++;
            } else {
                pref[i + 1] = m;
            }
        }

        // Already a subsequence
        if (pref[n] < m) {
            return true;
        }

        int[] suff = new int[n + 1];
        suff[n] = m;

        p = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (p >= 0 && t.charAt(p) != s.charAt(i)) {
                p--;
            }

            if (p >= 0) {
                suff[i] = p;
                p--;
            } else {
                suff[i] = -1;
            }
        }

        for (int i = 0; i < n; i++) {
            int left = pref[i];
            int right = suff[i + 1];

            if (left < right - 1) {
                return true;
            }
        }

        return false;
    }
}