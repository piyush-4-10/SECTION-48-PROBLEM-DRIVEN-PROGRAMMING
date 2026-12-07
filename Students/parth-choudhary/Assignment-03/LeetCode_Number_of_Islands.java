import java.util.*;

class Solution {
    // DFS counts each group of horizontally/vertically connected land cells.
    public int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0) return 0;
        int m = grid.length, n = grid[0].length, count = 0;
        boolean[][] seen = new boolean[m][n];
        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};

        for (int r = 0; r < m; r++)
            for (int c = 0; c < n; c++)
                if (grid[r][c] == '1' && !seen[r][c]) {
                    count++;
                    dfs(grid, seen, r, c, dirs);
                }
        return count;
    }

    private void dfs(char[][] g, boolean[][] seen, int r, int c, int[][] dirs) {
        seen[r][c] = true;
        for (int[] d : dirs) {
            int nr = r + d[0], nc = c + d[1];
            if (nr >= 0 && nr < g.length && nc >= 0 && nc < g[0].length
                    && g[nr][nc] == '1' && !seen[nr][nc])
                dfs(g, seen, nr, nc, dirs);
        }
    }

    // Local test driver; LeetCode supplies its own driver.
    public static void main(String[] args) {
        char[][] grid = {{'1','1','0','0','0'}, {'1','1','0','0','0'},
                         {'0','0','1','0','0'}, {'0','0','0','1','1'}};
        System.out.println(new Solution().numIslands(grid)); // 3
    }
}
