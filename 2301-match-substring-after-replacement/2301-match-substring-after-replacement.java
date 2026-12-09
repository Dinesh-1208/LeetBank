class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        Map<Character,Set<Character>> map = new HashMap<>();
        for(char[] pair : mappings) {
            map.putIfAbsent(pair[0],new HashSet<>());
            map.get(pair[0]).add(pair[1]);
        }
        boolean ans = false;
        for(int i = 0;i <= n - m;i++) {
            String str = s.substring(i,i+m);
            char first = sub.charAt(0);
            char target = str.charAt(0);
            if(first != target && !(map.containsKey(first) && map.get(first).contains(target))) {
                continue;
            }
            boolean match = true;
            for(int j = 1;j < m;j++) {
                char old = sub.charAt(j);
                char curr = str.charAt(j);
                if(old != curr && !(map.containsKey(old) && map.get(old).contains(curr))) {
                    match = false;
                    break;
                }

            }
            if(match) {
                ans = true;
                break;
            }
        }
        return ans;
    }
}