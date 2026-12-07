// Graph type 5: Directed, Unweighted, Acyclic
//
// Properties:
//   Direction : directed - every edge goes one way, from -> to
//   Weight    : unweighted - edges carry no value, all edges are equal
//   Cycles    : acyclic - no cycle exists
//
// Example: Course prerequisites: an arrow A -> B means A must be taken before B; no course depends on itself (a DAG).
//
// The graph is stored as an adjacency list. The program prints it and then runs a
// DFS-based check to confirm that it really is acyclic.
import java.util.*;

public class graph_type_5 {
    public static void main(String[] args) {
        int n = 5;
        // Each edge is {from, to}
        int[][] edges = {
            {0, 1},
            {0, 2},
            {1, 3},
            {2, 3},
            {3, 4}
        };

        // adj.get(u) holds {neighbour, weight} pairs (weight is 1 and ignored).
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) {
            int u = e[0], v = e[1];
            int w = 1;
            adj.get(u).add(new int[]{v, w});
        }

        System.out.println("Graph type 5: Directed, Unweighted, Acyclic");
        for (int u = 0; u < n; u++) {
            StringBuilder sb = new StringBuilder();
            sb.append(u).append(" : ");
            for (int[] e : adj.get(u)) {
                sb.append(e[0]) .append(" ");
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
