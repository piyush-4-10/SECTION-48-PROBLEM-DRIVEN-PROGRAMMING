import java.util.*;
class Solution {

    public ArrayList<ArrayList<Integer>> getComponents(
        int V, int[][] edges) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }
        // Build undirected graph
        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean[] visited = new boolean[V];
        ArrayList<ArrayList<Integer>> result =
            new ArrayList<>();

        // Find every connected component
        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                ArrayList<Integer> component =
                    new ArrayList<>();
                dfs(i, adj, visited, component);
                result.add(component);
            }
        }
        return result;
    }

    void dfs(int node,
             ArrayList<ArrayList<Integer>> adj,
             boolean[] visited,
             ArrayList<Integer> component) {

        visited[node] = true;
        component.add(node);

        for (int neighbour : adj.get(node)) {
            if (!visited[neighbour]) {
                dfs(neighbour, adj, visited, component);
            }
        }
    }
}
