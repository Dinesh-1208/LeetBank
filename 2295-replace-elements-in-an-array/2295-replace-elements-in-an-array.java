class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> mp = new HashMap<>();
        for(int i = 0;i < nums.length;i++) {
            mp.put(nums[i],i);
        }
        for(int[] op : operations) {
            int x = op[0];
            int y = op[1];
            int idx = mp.get(x);
            mp.remove(x);
            nums[idx] = y;
            mp.put(y,idx);
        }
        return nums;
    }
}