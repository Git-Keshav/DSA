class Solution {
    public List<Integer> partitionLabels(String s) {
        int partitionStart = 0;
        int partitionEnd = 0;
        List<Integer> ans = new ArrayList<>();

        Map<Character, Integer> lastOcc = new HashMap<>();
        for(int i = 0; i< s.length(); i++){
            lastOcc.put(s.charAt(i), i);
        }
        for(int i = 0; i< s.length(); i++){
            char curr = s.charAt(i);
            int lastInd = lastOcc.get(curr);
            partitionEnd = Math.max(partitionEnd, lastInd);

            if(i == partitionEnd){
                ans.add(partitionEnd - partitionStart +1);
                partitionStart = i+1;
            }
        }
        return ans;
    }
}