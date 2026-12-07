// Type: Undirected + Unweighted + Acyclic
// Explanation: Edges work in both directions and have no weights. There is no cycle.
// This connected example is an unweighted tree, like a simple hierarchy.
import java.util.*;

class UnweightedUndirectedAcyclic {
    static void addEdge(List<List<Integer>> graph, int u, int v) {
        graph.get(u).add(v);
        graph.get(v).add(u);
    }

    public static void main(String[] args) {
        int vertices = 4;
        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < vertices; i++) graph.add(new ArrayList<>());

        addEdge(graph, 0, 1);
        addEdge(graph, 1, 2);
        addEdge(graph, 1, 3);

        String[] name = {"A", "B", "C", "D"};
        for (int i = 0; i < vertices; i++) {
            for (int neighbor : graph.get(i)) {
                System.out.println(name[i] + " -- " + name[neighbor]);
            }
        }
    }
}
