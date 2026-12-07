import java.util.*;

class Solution {
    // Builds an undirected adjacency list; each DFS discovers one connected component.
    public int countConnected(int V, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }

        boolean[] seen = new boolean[V];
        int count = 0;
        for (int i = 0; i < V; i++)
            if (!seen[i]) {
                count++;
                dfs(i, adj, seen);
            }
        return count;
    }

    private void dfs(int u, List<List<Integer>> adj, boolean[] seen) {
        seen[u] = true;
        for (int v : adj.get(u))
            if (!seen[v]) dfs(v, adj, seen);
    }

    // Local test driver; use the function signature required by your GFG practice page.
    public static void main(String[] args) {
        int[][] edges = {{0,1},{2,1},{3,4}};
        System.out.println(new Solution().countConnected(5, edges)); // 2
    }
}
