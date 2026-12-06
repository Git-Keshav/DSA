class Solution {
    public boolean rotateString(String s, String goal) {
        if(s.length() != goal.length()){
            return false;
        }
        char[] sArr = s.toCharArray();
        char[] target = goal.toCharArray();

        for(int i = 0; i< s.length(); i++){
            if (Arrays.equals(sArr, target)){
                return true;
            }
            rotate(sArr);
        }
        return false;
    }

    private void rotate(char[] sArr){

        char ch = sArr[sArr.length -1];
        int ind = sArr.length -2;
        while(ind >= 0){
            sArr[ind + 1] = sArr[ind];
            ind--;
        }
        sArr[0] = ch;
    }
}