class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashSet<Integer> hs = new HashSet<>();
        for(int x : bulbs) {
            if(!hs.contains(x)) {
                hs.add(x);
            } else {
                hs.remove(x);
            }
        }
        List<Integer> ans = new ArrayList<>();
        for(int x : hs) {
            ans.add(x);
        }
        Collections.sort(ans);
        return ans;
    }
}