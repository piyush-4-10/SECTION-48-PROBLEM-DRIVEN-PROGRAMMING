import java.util.*;
class Solution {
    public int numEnclaves(int[][] grid) {

        int n = grid.length;
        int m = grid[0].length;
        Queue<int[]> q = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            if (grid[i][0] == 1) {
                q.add(new int[]{i, 0});
                grid[i][0] = 0;
            }

            if (grid[i][m - 1] == 1) {
                q.add(new int[]{i, m - 1});
                grid[i][m - 1] = 0;
            }
        }
        for (int j = 0; j < m; j++) {
            if (grid[0][j] == 1) {
                q.add(new int[]{0, j});
                grid[0][j] = 0;
            }

            if (grid[n - 1][j] == 1) {
                q.add(new int[]{n - 1, j});
                grid[n - 1][j] = 0;
            }
        }
        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        // bfs 
        while (!q.isEmpty()) {
            int[] curr = q.poll();

            for (int k = 0; k < 4; k++) {
                int nr = curr[0] + dx[k];
                int nc = curr[1] + dy[k];

                if (nr >= 0 && nr < n &&
                    nc >= 0 && nc < m &&
                    grid[nr][nc] == 1) {
                    grid[nr][nc] = 0;
                    q.add(new int[]{nr, nc});
                }
            }
        }
        int count = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 1) {
                    count++;
                }
            }
        }
        return count;
    }
}
