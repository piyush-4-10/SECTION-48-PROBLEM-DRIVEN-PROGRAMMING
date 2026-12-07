import java.util.ArrayDeque;
import java.util.Queue;

class Solution {
    // LeetCode 1020: Remove all land connected to the boundary.
    // Remaining land cells cannot reach the boundary and are enclaves.
    public int numEnclaves(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
        Queue<int[]> queue = new ArrayDeque<>();

        // Seed BFS with every land cell on the boundary.
        for (int r = 0; r < rows; r++) {
            addBoundaryLand(grid, r, 0, queue);
            if (cols > 1) {
                addBoundaryLand(grid, r, cols - 1, queue);
            }
        }
        for (int c = 0; c < cols; c++) {
            addBoundaryLand(grid, 0, c, queue);
            if (rows > 1) {
                addBoundaryLand(grid, rows - 1, c, queue);
            }
        }

        // Mark every land cell reachable from the boundary as water.
        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            int r = cell[0];
            int c = cell[1];

            for (int k = 0; k < 4; k++) {
                int nr = r + dr[k];
                int nc = c + dc[k];

                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols
                        && grid[nr][nc] == 1) {
                    grid[nr][nc] = 0;
                    queue.offer(new int[]{nr, nc});
                }
            }
        }

        int enclaves = 0;
        for (int[] row : grid) {
            for (int cell : row) {
                if (cell == 1) {
                    enclaves++;
                }
            }
        }
        return enclaves;
    }

    private void addBoundaryLand(int[][] grid, int r, int c, Queue<int[]> queue) {
        if (grid[r][c] == 1) {
            grid[r][c] = 0; // Mark when enqueued to prevent duplicates.
            queue.offer(new int[]{r, c});
        }
    }
}
