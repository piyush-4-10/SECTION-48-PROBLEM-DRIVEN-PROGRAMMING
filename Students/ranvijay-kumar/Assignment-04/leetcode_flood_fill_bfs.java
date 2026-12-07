
class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {

        int n = image.length;
        int m = image[0].length;

        int oldColor = image[sr][sc];

        if (oldColor == color) {
            return image;
        }

        Queue<int[]> q = new LinkedList<>();

        q.add(new int[]{sr, sc});

        image[sr][sc] = color;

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
                    image[newRow][newCol] == oldColor) {

                    image[newRow][newCol] = color;

                    q.add(new int[]{newRow, newCol});
                }
            }
        }

        return image;
    }
}
