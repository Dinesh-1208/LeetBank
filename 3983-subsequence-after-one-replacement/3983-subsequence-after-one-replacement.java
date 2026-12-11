class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if(n > m) return false;
        int[] prefix = new int[n];
        int[] suffix = new int[n];
        Arrays.fill(prefix,-1);
        Arrays.fill(suffix,-1);
        int i = 0;
        int j = 0;
        while(i < n && j < m) {
            if(s.charAt(i) == t.charAt(j)) {
                prefix[i] = j;
                i++;
            }
            j++;
        }
        if(prefix[n-1] != -1) {
            return true;
        }
        i = n - 1;
        j = m - 1;
        while(i >= 0 && j >= 0) {
            if(s.charAt(i) == t.charAt(j)) {
                suffix[i] = j;
                i--;
            }
            j--;
        }
        for(int k = 0;k < n;k++) {
            int l = (k == 0)? -1 : prefix[k-1];
            int r = (k == n-1)? m : suffix[k+1];
            if(k > 0 && l == -1) {
                break;
            }
            if(k < n-1 && r == -1) {
                continue;
            }
            if(r - l >= 2) {
                return true;
            }
        }
        return false;
    }
}