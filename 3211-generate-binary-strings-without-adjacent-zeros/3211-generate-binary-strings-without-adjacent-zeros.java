class Solution {
    public List<String> validStrings(int n) {
        List<String> result = new ArrayList<>();
        generateStrings(result, new StringBuilder(), n, -1);
        return result;
    }

    private void generateStrings(List<String> result, StringBuilder sb, int n, int lastChar) {
        if (sb.length() == n) {
            result.add(sb.toString());
            return;
        }

        sb.append('1');
        generateStrings(result, sb, n, 1);
        sb.deleteCharAt(sb.length() - 1);

        if (lastChar != 0) {
            sb.append('0');
            generateStrings(result, sb, n, 0);
            sb.deleteCharAt(sb.length() - 1);
        }
    }
}