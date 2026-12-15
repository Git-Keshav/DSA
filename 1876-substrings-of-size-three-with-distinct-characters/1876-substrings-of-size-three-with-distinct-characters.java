class Solution {
    public int countGoodSubstrings(String s) {
        int goodCnt = 0;
        // int left = 0;
        // int[] freq = new int[26];

        // for(int i = 0; i < s.length(); i++){
        //     freq[s.charAt(i) - 'a']++;

        //     if((i - left +1) > 3){
        //         freq[s.charAt(left) - 'a']--;
        //         left++;
        //     }
        //     if((i -left +1) == 3){
        //         if(s.charAt(left) != s.charAt(left +1) && s.charAt(left +1) != s.charAt(left +2) && s.charAt(left) != s.charAt(left +2)){
        //             goodCnt++;
        //         }
        //     }
        // }

        for(int i = 0; i <= s.length() - 3; i++){
            if(s.charAt(i) != s.charAt(i + 1) && s.charAt(i + 1) != s.charAt(i + 2)
                        && s.charAt(i) != s.charAt(i + 2)){
                goodCnt++;
            }
        }
        
        return goodCnt;
    }
}