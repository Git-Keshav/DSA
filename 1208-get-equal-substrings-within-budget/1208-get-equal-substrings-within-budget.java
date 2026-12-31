class Solution {
    public int equalSubstring(String s, String t, int maxCost) {
        int totalCost = 0;
        int maxLength = 0;
        int length = 0;
        int left = 0;

        for(int right = 0; right < t.length(); right++) {
            int cost = Math.abs(s.charAt(right) - t.charAt(right));
            length++;
            totalCost += cost;

            while(totalCost > maxCost) {
                totalCost -= Math.abs(s.charAt(left) - t.charAt(left));
                length--;
                left++;
            }
            maxLength = Math.max(maxLength, length);
        }
        return maxLength;
    }
}