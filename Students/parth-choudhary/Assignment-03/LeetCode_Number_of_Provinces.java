class Solution {
    // The adjacency matrix describes an undirected graph; each DFS finds one province.
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length, count = 0;
        boolean[] seen = new boolean[n];
        for (int i = 0; i < n; i++)
            if (!seen[i]) {
                count++;
                dfs(isConnected, seen, i);
            }
        return count;
    }

    private void dfs(int[][] graph, boolean[] seen, int u) {
        seen[u] = true;
        for (int v = 0; v < graph.length; v++)
            if (graph[u][v] == 1 && !seen[v])
                dfs(graph, seen, v);
    }

    // Local test driver; LeetCode supplies its own driver.
    public static void main(String[] args) {
        int[][] graph = {{1,1,0},{1,1,0},{0,0,1}};
        System.out.println(new Solution().findCircleNum(graph)); // 2
    }
}
