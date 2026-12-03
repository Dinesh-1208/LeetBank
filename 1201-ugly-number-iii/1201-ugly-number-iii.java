class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long low = 1;
        long high = 2_000_000_000L;
        while(low < high) {
            long mid = low + (high - low)/2;
            long count = getCount(mid,a,b,c);
            if(count < n) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return (int)low;
    }
    public long getCount(long mid,long a,long b,long c) {
        long count = (mid/a) + (mid/b) + (mid/c);
        long ab = lcm(a,b);
        long bc = lcm(b,c);
        long ca = lcm(a,c);
        long abc = lcm(a,lcm(b,c));
        count -= ((mid/ab) + (mid/bc) + (mid/ca));
        count += mid/abc;
        return count;
    }
    private long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long remainder = a % b;
            a = b;
            b = remainder;
        }
        return a;
    }
}