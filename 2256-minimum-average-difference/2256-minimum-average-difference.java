class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0;
        for(int x : nums) {
            totalSum += x;
        }
        long sum = 0;
        long minAvg = Long.MAX_VALUE;
        int index = -1;
        for(int i = 0;i < n;i++) {
            sum += nums[i];
            long leftAvg = sum / (i + 1);
            long rightAvg = (i == n - 1) ? 0 : (totalSum - sum) / (n - i - 1);
            long avgDiff = Math.abs(leftAvg - rightAvg);
            if(minAvg > avgDiff) {
                minAvg = avgDiff;
                index = i;
            }
        }
        return index;
    }
}