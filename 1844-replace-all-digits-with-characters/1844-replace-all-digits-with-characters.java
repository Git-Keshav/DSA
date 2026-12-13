class Solution {
    public String replaceDigits(String s) {
        char[] str = s.toCharArray();

        int start = 0;
        int end = str.length - 1;

        for (int i = 1; i <= end; i++) {
            if (i % 2 != 0) {
                str[i] = (char) (str[i - 1] + (str[i] - '0'));
            }
        }
        return new String(str);
    }
}