// Type: Undirected + Unweighted + Cyclic
// Explanation: Edges work in both directions and have no weights.
// A cycle exists: A -- B -- C -- A. Example: social friendship network.
import java.util.*;

class UnweightedUndirectedCyclic {
    static void addEdge(List<List<Integer>> graph, int u, int v) {
        graph.get(u).add(v);
        graph.get(v).add(u); // reverse edge
    }

    public static void main(String[] args) {
        int vertices = 3;
        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < vertices; i++) graph.add(new ArrayList<>());

        addEdge(graph, 0, 1);
        addEdge(graph, 1, 2);
        addEdge(graph, 2, 0); // completes the cycle

        String[] name = {"A", "B", "C"};
        for (int i = 0; i < vertices; i++) {
            for (int neighbor : graph.get(i)) {
                System.out.println(name[i] + " -- " + name[neighbor]);
            }
        }
    }
}
