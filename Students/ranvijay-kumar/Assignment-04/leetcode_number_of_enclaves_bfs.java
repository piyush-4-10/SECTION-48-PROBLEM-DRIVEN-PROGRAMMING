
class Solution {

    public void bfs(int[][] grid, int i, int j) {

        int n = grid.length;
        int m = grid[0].length;

        Queue<int[]> q = new LinkedList<>();

        q.add(new int[]{i, j});
        grid[i][j] = 0;

        int[] row = {-1, 0, 1, 0};
        int[] col = {0, 1, 0, -1};

        while (!q.isEmpty()) {

            int[] curr = q.poll();

            int r = curr[0];
            int c = curr[1];

            for (int k = 0; k < 4; k++) {

                int newRow = r + row[k];
                int newCol = c + col[k];

                if (newRow >= 0 && newRow < n &&
                    newCol >= 0 && newCol < m &&
                    grid[newRow][newCol] == 1) {

                    grid[newRow][newCol] = 0;

                    q.add(new int[]{newRow, newCol});
                }
            }
        }
    }

    public int numEnclaves(int[][] grid) {

        int n = grid.length;
        int m = grid[0].length;

        // First and last column
        for (int i = 0; i < n; i++) {

            if (grid[i][0] == 1)
                bfs(grid, i, 0);

            if (grid[i][m-1] == 1)
                bfs(grid, i, m-1);
        }

        // First and last row
        for (int j = 0; j < m; j++) {

            if (grid[0][j] == 1)
                bfs(grid, 0, j);

            if (grid[n-1][j] == 1)
                bfs(grid, n-1, j);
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
