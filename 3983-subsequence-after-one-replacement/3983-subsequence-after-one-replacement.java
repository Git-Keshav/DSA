class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length();
        int n = t.length();

        if (m > n) {
            return false;
        }

        int[] prefEnd = new int[m];
        Arrays.fill(prefEnd, -1);

        int j = 0;
        for (int i = 0; i < m; i++) {
            while (j < n && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            if (j == n)
                break;
            prefEnd[i] = j;
            j++;
        }

        if (prefEnd[m - 1] != -1) {
            return true;
        }

        int[] sufStrt = new int[m];
        Arrays.fill(sufStrt, -1);

        j = n - 1;
        for (int i = m - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            if (j < 0)
                break;
            sufStrt[i] = j;
            j--;
        }

        for (int i = 0; i < m; i++) {

            int left = (i == 0) ? -1 : prefEnd[i - 1];
            int right = (i == m - 1) ? n : sufStrt[i + 1];

            boolean leftOK = (i == 0) || (left != -1);
            boolean rightOK = (i == m - 1) || (right != -1);

            if (leftOK && rightOK && (left + 1 < right)) {
                return true;
            }
        }
        return false;
    }
}