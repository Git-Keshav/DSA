class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long A = a, B = b, C = c;
        long ab = lcm(A, B), ac = lcm(A, C), bc = lcm(B, C);
        long abc = lcm(ab, C);

        long low = 1, high = 20000000000L;

        while(low < high){
            long mid = low + (high - low)/ 2;

            long cnt = mid/A + mid/B + mid/C - mid/ab - mid/ac - mid/bc + mid/abc;
            if(cnt >= n){
                high = mid;
            }else{
                low = mid +1;
            }   
        }
        return (int) low;
    }

    private long gcd(long x, long y){
        return y == 0 ? x : gcd(y, x % y);
    }

    private long lcm(long x, long y){
        return x / gcd(x, y) * y;
    }
}