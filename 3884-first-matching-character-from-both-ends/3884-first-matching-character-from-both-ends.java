class Solution {
    public int firstMatchingIndex(String s) {
        int l = 0;
        int h = s.length() - 1;
        int ans = -1;
        while(l <= h) {
            if(s.charAt(l) == s.charAt(h)) {
                ans = l;
                break;
            }
            l++;
            h--;
        }
        return ans;
    }
}