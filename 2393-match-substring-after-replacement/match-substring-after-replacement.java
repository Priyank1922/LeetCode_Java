class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        boolean[][] canReplace = new boolean[128][128];

        for (char[] map : mappings) {
            canReplace[map[0]][map[1]] = true;
        }

        int n = s.length();
        int m = sub.length();

        for (int start = 0; start <= n - m; start++) {

            boolean match = true;

            for (int j = 0; j < m; j++) {
                char subChar = sub.charAt(j);
                char sChar = s.charAt(start + j);

                if (subChar == sChar) {
                    continue;
                }

                if (!canReplace[subChar][sChar]) {
                    match = false;
                    break;
                }
            }

            if (match) {
                return true;
            }
        }

        return false;
    }
}