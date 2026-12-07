import java.util.*;
class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int newColor) {

        int n = image.length;
        int m = image[0].length;
        int oldColor = image[sr][sc];

        if (oldColor == newColor) {
            return image;
        }

        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{sr, sc});

        image[sr][sc] = newColor;
        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        while (!q.isEmpty()) {
            int[] curr = q.poll();
            for (int k = 0; k < 4; k++) {
                int nr = curr[0] + dx[k];
                int nc = curr[1] + dy[k];

                if (nr >= 0 && nr < n &&
                    nc >= 0 && nc < m &&
                    image[nr][nc] == oldColor) {
                    image[nr][nc] = newColor;
                    q.add(new int[]{nr, nc});
                }
            }
        }
        return image;
    }
}
