class Solution {
    public int characterReplacement(String s, int k) {
        int windowStart = 0;
        int maxLength = 0;
        int maxFrequency = 0;
        Map<Character, Integer> frequencyMap = new HashMap<>();
        
        for(int windowEnd = 0; windowEnd < s.length(); windowEnd++) {
            char ch = s.charAt(windowEnd);
            frequencyMap.put(ch, frequencyMap.getOrDefault(ch, 0) + 1);
            maxFrequency = Math.max(maxFrequency, frequencyMap.get(ch));
            
            while(windowEnd - windowStart + 1 - maxFrequency > k) {
                char leftChar = s.charAt(windowStart);
                frequencyMap.put(leftChar, frequencyMap.get(leftChar) - 1);
                windowStart += 1;
            }
            maxLength = windowEnd - windowStart + 1;
        }
        return maxLength;
    }
}