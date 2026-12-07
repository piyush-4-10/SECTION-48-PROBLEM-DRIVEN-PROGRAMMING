import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    // LeetCode 1020: DFS from boundary land marks all land that can escape.
    // An explicit stack implements DFS without risking recursive stack overflow.
    public int numEnclaves(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        // Start DFS from every boundary cell containing land.
        for (int r = 0; r < rows; r++) {
            dfs(grid, r, 0);
            if (cols > 1) {
                dfs(grid, r, cols - 1);
            }
        }
        for (int c = 0; c < cols; c++) {
            dfs(grid, 0, c);
            if (rows > 1) {
                dfs(grid, rows - 1, c);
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

    private void dfs(int[][] grid, int startR, int startC) {
        if (grid[startR][startC] == 0) {
            return;
        }

        int rows = grid.length;
        int cols = grid[0].length;
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        Deque<int[]> stack = new ArrayDeque<>();
        grid[startR][startC] = 0; // Mark when pushed.
        stack.push(new int[]{startR, startC});

        while (!stack.isEmpty()) {
            int[] cell = stack.pop();
            int r = cell[0];
            int c = cell[1];

            for (int k = 0; k < 4; k++) {
                int nr = r + dr[k];
                int nc = c + dc[k];

                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols
                        && grid[nr][nc] == 1) {
                    grid[nr][nc] = 0;
                    stack.push(new int[]{nr, nc});
                }
            }
        }
    }
}
