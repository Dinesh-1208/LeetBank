class Solution {
    public long maxProduct(int[] nums) {
        long first = Integer.MIN_VALUE;
        long second = Integer.MIN_VALUE;
        for(int i = 0;i < nums.length;i++) {
            int x = Math.abs(nums[i]);
            if(x > first) {
                second = first;
                first = x;
            }else if(x > second) {
                second = x;
            }
        }
        return first*second*100000;
    }
}