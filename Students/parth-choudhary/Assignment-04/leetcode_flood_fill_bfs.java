import java.util.ArrayDeque;
import java.util.Queue;

class Solution {
    // LeetCode 733: Flood Fill
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int rows = image.length;
        int cols = image[0].length;
        int originalColor = image[sr][sc];

        // Avoid revisiting the same region when the requested color is unchanged.
        if (originalColor == color) {
            return image;
        }

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        Queue<int[]> queue = new ArrayDeque<>();
        queue.offer(new int[]{sr, sc});
        image[sr][sc] = color;

        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            int r = cell[0];
            int c = cell[1];

            for (int k = 0; k < 4; k++) {
                int nr = r + dr[k];
                int nc = c + dc[k];

                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols
                        && image[nr][nc] == originalColor) {
                    image[nr][nc] = color; // Mark before enqueueing.
                    queue.offer(new int[]{nr, nc});
                }
            }
        }

        return image;
    }
}
