class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] visible = new int[n+1];
        for(int i = 0;i < n;i++) {
            if(lights[i] != 0) {
                int start = Math.max(0,i - lights[i]);
                int end = Math.min(n - 1,i + lights[i]);
                visible[start]++;
                visible[end+1]--;
            }
        }
        for(int i = 1;i <= n;i++) {
            visible[i] += visible[i-1];
        }
        int c = 0;
        for(int i = 0;i < n;i++) {
            if(visible[i] == 0) {
                i += 2;
                c++;
            }
        }
        return c;
    }
}