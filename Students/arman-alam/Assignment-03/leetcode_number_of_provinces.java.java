import java.util.*;

public class leetcode_number_of_provinces {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] matrix = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                matrix[i][j] = sc.nextInt();
        System.out.println(new Solution().findCircleNum(matrix));
    }
}

class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        boolean[] visited = new boolean[n];
        int provinces = 0;
        for (int start = 0; start < n; start++) {
            if (!visited[start]) {
                provinces++;
                Deque<Integer> stack = new ArrayDeque<>();
                stack.push(start);
                visited[start] = true;
                while (!stack.isEmpty()) {
                    int city = stack.pop();
                    for (int next = 0; next < n; next++) {
                        if (isConnected[city][next] == 1 && !visited[next]) {
                            visited[next] = true;
                            stack.push(next);
                        }
                    }
                }
            }
        }
        return provinces;
    }
}
