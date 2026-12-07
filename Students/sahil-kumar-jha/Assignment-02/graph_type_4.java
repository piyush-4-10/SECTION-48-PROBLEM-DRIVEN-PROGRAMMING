// Graph type 4: Undirected, Weighted, Cyclic
//
// Properties:
//   Direction : undirected - every edge works in both directions
//   Weight    : weighted - every edge carries a number (its weight)
//   Cycles    : cyclic - at least one cycle exists
//
// Example: A road map of 4 towns: edges are two-way roads and weights are distances in km; roads 0-1-2-3-0 form a loop.
//
// The graph is stored as an adjacency list. The program prints it and then runs a
// DFS-based check to confirm that it really is cyclic.
import java.util.*;

public class graph_type_4 {
    public static void main(String[] args) {
        int n = 4;
        // Each edge is {from, to, weight}
        int[][] edges = {
            {0, 1, 7},
            {1, 2, 3},
            {2, 3, 4},
            {3, 0, 6},
            {0, 2, 5}
        };

        // adj.get(u) holds {neighbour, weight} pairs (weight from the edge list).
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) {
            int u = e[0], v = e[1];
            int w = e[2];
            adj.get(u).add(new int[]{v, w});
            adj.get(v).add(new int[]{u, w});
        }

        System.out.println("Graph type 4: Undirected, Weighted, Cyclic");
        for (int u = 0; u < n; u++) {
            StringBuilder sb = new StringBuilder();
            sb.append(u).append(" : ");
            for (int[] e : adj.get(u)) {
                sb.append(e[0]) .append("(w=" + e[1] + ") ");
            }
            System.out.println(sb.toString().trim());
        }
        System.out.println("Has a cycle? " + hasCycle(adj));
    }

    // Cycle check for an undirected graph: DFS that remembers the edge it came through.
    // Meeting an already-visited vertex through a different edge means there is a cycle.
    static boolean hasCycle(List<List<int[]>> adj) {
        boolean[] visited = new boolean[adj.size()];
        for (int s = 0; s < adj.size(); s++) {
            if (!visited[s] && dfsUndirected(s, -1, adj, visited)) return true;
        }
        return false;
    }

    static boolean dfsUndirected(int node, int parent, List<List<int[]>> adj, boolean[] visited) {
        visited[node] = true;
        boolean skippedParent = false;
        for (int[] e : adj.get(node)) {
            int next = e[0];
            if (next == parent && !skippedParent) { skippedParent = true; continue; }
            if (visited[next]) return true;
            if (dfsUndirected(next, node, adj, visited)) return true;
        }
        return false;
    }
}
