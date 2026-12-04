class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        List<List<Integer>> graph = new ArrayList<>();
        for(int i = 0;i < n;i++) {
            graph.add(new ArrayList<>());
        }
        for(List<Integer> pair : pairs) {
            int u = pair.get(0);
            int v = pair.get(1);
            graph.get(u).add(v);
            graph.get(v).add(u);
        }
        char[] ans = s.toCharArray();
        boolean[] visited = new boolean[n];
        for(int i = 0;i < n;i++) {
            if(visited[i]) {
                continue;
            }
            List<Integer> index = new ArrayList<>();
            List<Character> letters = new ArrayList<>();
            Queue<Integer> q = new ArrayDeque<>();
            q.add(i);
            visited[i] = true;
            while(!q.isEmpty()) {
                int curr = q.remove();
                index.add(curr);
                letters.add(s.charAt(curr));
                List<Integer> neighbours = graph.get(curr);
                int j = 0;
                while(j < neighbours.size()) {
                    int next = neighbours.get(j);
                    if(!visited[next]) {
                        visited[next] = true;
                        q.add(next);
                    }
                    j++;
                }
            }
            Collections.sort(index);
            Collections.sort(letters);
            for(int j = 0;j < index.size();j++) {
                ans[index.get(j)] = letters.get(j);
            }
        }
        return new String(ans);
    }
}