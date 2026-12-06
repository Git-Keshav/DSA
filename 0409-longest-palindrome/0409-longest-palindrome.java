class Solution {
    public int longestPalindrome(String s) {
        Map<Character, Integer> freqMap = new HashMap<>();

        for (char c : s.toCharArray()) {
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
        }
        int plainLen = 0;
        boolean oddCnt = false;

        for (int freq : freqMap.values()) {
            if (freq % 2 == 0) {
                plainLen += freq;
            } else {
                plainLen += freq - 1;
                oddCnt = true;
            }
        }

        return oddCnt ? plainLen + 1 : plainLen;
    }
}