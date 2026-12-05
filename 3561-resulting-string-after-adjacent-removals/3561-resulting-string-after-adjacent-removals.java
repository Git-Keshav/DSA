class Solution {
    public String resultingString(String s) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            int n = result.length();
            if (n > 0) {
                int d = Math.abs(result.charAt(n - 1) - ch);
                if (d == 1 || d == 25) {
                    result.setLength(n - 1);
                    continue;
                }
            }
            result.append(ch);
        }
        return result.toString();
    }
}