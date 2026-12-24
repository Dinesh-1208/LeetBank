class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        boolean[][] visited = new boolean[m][n];
        List<int[]> ans = new ArrayList<>();
        for(int i = 0;i < m;i++) {
            for(int j = 0;j < n;j++) {
                if(land[i][j] == 1 && !visited[i][j]) {
                    int[] bounds = bfs(land,visited,i,j);
                    ans.add(bounds);
                }
            }
        }
        return ans.toArray(new int[ans.size()][]);
    }
    private int[] bfs(int[][] land,boolean[][] visited,int i,int j) {
        int m = land.length;
        int n = land[0].length;
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{i,j});
        visited[i][j] = true;
        int[] bounds = {i, j, i, j};
        int[][] directions = {
            {0, 1},
            {1, 0},
            {0, -1},
            {-1, 0}
        };
        while(!q.isEmpty()) {
            int[] cur = q.poll();
            int r = cur[0];
            int c = cur[1];
            bounds[0] = Math.min(bounds[0], r);
            bounds[1] = Math.min(bounds[1], c);
            bounds[2] = Math.max(bounds[2], r);
            bounds[3] = Math.max(bounds[3], c);
            for(int[] dir : directions) {
                int nr = r + dir[0];
                int nc = c + dir[1];
                if (nr >= 0 && nr < m && nc >= 0 && nc < n && land[nr][nc] == 1 && !visited[nr][nc]) {
                    visited[nr][nc] = true;
                    q.offer(new int[]{nr,nc});
                }
            }
        }
        return bounds;
    }
}