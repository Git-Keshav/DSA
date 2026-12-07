class Solution {
    public int minimumBuckets(String hamsters) {
        if(("H" + hamsters + "H").contains("HHH")) return -1;

        int n = hamsters.length();
        int cnt = n - hamsters.replace("H", "").length();
        int pair = (n - hamsters.replace("H.H", "").length()) / 3;
        return cnt - pair;
    }
}