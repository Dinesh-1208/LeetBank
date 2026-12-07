class Solution {
    public int minimumBuckets(String hamsters) {
        char[] ham = hamsters.toCharArray();
        int n = ham.length;
        int ans = 0;
        if(n == 1) {
            return ham[0] == 'H' ? -1 : 0;
        }
        for(int i = 0;i < ham.length;i++) {
            if(ham[i] == 'H') {
                if(i == 0 && ham[i+1] == 'H') {
                    return -1;
                }
                if(i == n-1 && ham[n-2] == 'H') {
                    return -1;
                }
                if(i+1 < n && i-1 >= 0) {
                    if(ham[i-1] == 'H' && ham[i+1] == 'H') {
                        ans = -1;
                        break;
                    }
                }
                if(i - 1 >= 0 && ham[i-1] == 'B') {
                    continue;
                }
                if(i+1 == n && ham[i-1] == '.') {
                    ans++;
                }
                if(i+1 < n && ham[i+1] == 'H' && ham[i-1] == '.') {
                    ans++;
                } else if(i+1 < n && ham[i+1] == '.') {
                    ham[i+1] = 'B';
                    ans++;
                }
            }
        }
        return ans;
    }
}