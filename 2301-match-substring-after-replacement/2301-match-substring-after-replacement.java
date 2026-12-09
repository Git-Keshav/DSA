class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] allowed = new boolean[128][128];

        for (int i = 0; i < 128; i++)
            allowed[i][i] = true;

        for (char[] m : mappings)
            allowed[m[0]][m[1]] = true;

        int n = s.length();
        int m = sub.length();

        for (int i = 0; i + m <= n; i++) {
            boolean match = true;

            for (int j = 0; j < m; j++) {
                if (!allowed[sub.charAt(j)][s.charAt(i + j)]) {
                    match = false;
                    break;
                }
            }

            if (match)
                return true;
        }
        return false;
    }
}
