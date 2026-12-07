
class Solution {

    int countIslands(ArrayList<String> grid) {

        int n = grid.size();
        int m = grid.get(0).length();

        int[][] vis = new int[n][m];

        int count = 0;

        int[] row = {-1,-1,-1,0,0,1,1,1};
        int[] col = {-1,0,1,-1,1,-1,0,1};

        Queue<int[]> q = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (grid.get(i).charAt(j) == 'L' && vis[i][j] == 0) {

                    count++;

                    vis[i][j] = 1;
                    q.add(new int[]{i, j});

                    while (!q.isEmpty()) {

                        int[] curr = q.poll();

                        int r = curr[0];
                        int c = curr[1];

                        for (int k = 0; k < 8; k++) {

                            int newRow = r + row[k];
                            int newCol = c + col[k];

                            if (newRow >= 0 && newRow < n &&
                                newCol >= 0 && newCol < m &&
                                grid.get(newRow).charAt(newCol) == 'L' &&
                                vis[newRow][newCol] == 0) {

                                vis[newRow][newCol] = 1;

                                q.add(new int[]{newRow, newCol});
                            }
                        }
                    }
                }
            }
        }

        return count;
    }
}
