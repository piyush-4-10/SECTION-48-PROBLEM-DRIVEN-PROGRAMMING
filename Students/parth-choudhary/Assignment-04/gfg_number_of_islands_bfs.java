import java.util.ArrayDeque;
import java.util.Queue;

class Solution {
    // GFG: Count connected groups of 'L' cells.
    // Diagonal connections count, so all 8 neighboring directions are checked.
    public int countIslands(char[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return 0;
        }

        int rows = grid.length;
        int cols = grid[0].length;
        boolean[][] visited = new boolean[rows][cols];

        int[] dr = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dc = {-1, 0, 1, -1, 1, -1, 0, 1};

        int islandCount = 0;
        Queue<int[]> queue = new ArrayDeque<>();

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] != 'L' || visited[r][c]) {
                    continue;
                }

                islandCount++;
                visited[r][c] = true;
                queue.offer(new int[]{r, c});

                while (!queue.isEmpty()) {
                    int[] cell = queue.poll();
                    int row = cell[0];
                    int col = cell[1];

                    for (int k = 0; k < 8; k++) {
                        int nr = row + dr[k];
                        int nc = col + dc[k];

                        if (nr >= 0 && nr < rows && nc >= 0 && nc < cols
                                && grid[nr][nc] == 'L' && !visited[nr][nc]) {
                            visited[nr][nc] = true; // Mark when enqueued.
                            queue.offer(new int[]{nr, nc});
                        }
                    }
                }
            }
        }

        return islandCount;
    }
}
