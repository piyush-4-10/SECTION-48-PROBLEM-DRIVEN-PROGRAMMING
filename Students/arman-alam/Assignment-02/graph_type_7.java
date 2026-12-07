// Graph type 7: Directed, Weighted, Acyclic
//
// Properties:
//   Direction : directed - every edge goes one way, from -> to
//   Weight    : weighted - every edge carries a number (its weight)
//   Cycles    : acyclic - no cycle exists
//
// Example: Project tasks: an arrow A -> B means B starts after A, and the weight is A's duration in days (a DAG).
//
// The graph is stored as an adjacency list. The program prints it and then runs a
// DFS-based check to confirm that it really is acyclic.
import java.util.*;

public class graph_type_7 {
    public static void main(String[] args) {
        int n = 5;
        // Each edge is {from, to, weight}
        int[][] edges = {
            {0, 1, 3},
            {0, 2, 6},
            {1, 3, 4},
            {2, 3, 2},
            {3, 4, 5}
        };

        // adj.get(u) holds {neighbour, weight} pairs (weight from the edge list).
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) {
            int u = e[0], v = e[1];
            int w = e[2];
            adj.get(u).add(new int[]{v, w});
        }

        System.out.println("Graph type 7: Directed, Weighted, Acyclic");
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

    // Cycle check for a directed graph: DFS with three colours.
    // 0 = unvisited, 1 = on the current path, 2 = finished.
    // Reaching a vertex that is still on the current path means there is a cycle.
    static boolean hasCycle(List<List<int[]>> adj) {
        int[] state = new int[adj.size()];
        for (int s = 0; s < adj.size(); s++) {
            if (state[s] == 0 && dfsDirected(s, adj, state)) return true;
        }
        return false;
    }

    static boolean dfsDirected(int node, List<List<int[]>> adj, int[] state) {
        state[node] = 1;
        for (int[] e : adj.get(node)) {
            int next = e[0];
            if (state[next] == 1) return true;
            if (state[next] == 0 && dfsDirected(next, adj, state)) return true;
        }
        state[node] = 2;
        return false;
    }
}
