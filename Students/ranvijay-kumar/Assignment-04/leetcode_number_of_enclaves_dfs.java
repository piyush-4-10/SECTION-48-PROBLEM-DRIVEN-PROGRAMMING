
class Solution {

    public void dfs(int[][] grid, int i, int j) {

        int n = grid.length;
        int m = grid[0].length;

        grid[i][j] = 0;

        int[] row = {-1, 0, 1, 0};
        int[] col = {0, 1, 0, -1};

        for (int k = 0; k < 4; k++) {

            int newRow = i + row[k];
            int newCol = j + col[k];

            if (newRow >= 0 && newRow < n &&
                newCol >= 0 && newCol < m &&
                grid[newRow][newCol] == 1) {

                dfs(grid, newRow, newCol);
            }
        }
    }

    public int numEnclaves(int[][] grid) {

        int n = grid.length;
        int m = grid[0].length;

        // First and last column
        for (int i = 0; i < n; i++) {

            if (grid[i][0] == 1) {
                dfs(grid, i, 0);
            }

            if (grid[i][m-1] == 1) {
                dfs(grid, i, m-1);
            }
        }

        // First and last row
        for (int j = 0; j < m; j++) {

            if (grid[0][j] == 1) {
                dfs(grid, 0, j);
            }

            if (grid[n-1][j] == 1) {
                dfs(grid, n-1, j);
            }
        }

        // Count remaining land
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
