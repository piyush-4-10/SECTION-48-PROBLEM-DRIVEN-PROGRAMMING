// Type: Directed + Weighted + Cyclic
// Explanation: Edges have directions and weights. A directed cycle exists:
// A -> B -> C -> A.
import java.util.*;

class WeightedDirectedCyclic {
    static class Edge {
        int to, weight;
        Edge(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    public static void main(String[] args) {
        int vertices = 3;
        List<List<Edge>> graph = new ArrayList<>();

        for (int i = 0; i < vertices; i++) graph.add(new ArrayList<>());

        graph.get(0).add(new Edge(1, 5)); // A -> B
        graph.get(1).add(new Edge(2, 3)); // B -> C
        graph.get(2).add(new Edge(0, 2)); // C -> A (cycle)

        String[] name = {"A", "B", "C"};
        for (int i = 0; i < vertices; i++) {
            for (Edge e : graph.get(i)) {
                System.out.println(name[i] + " -> " + name[e.to] + " (weight: " + e.weight + ")");
            }
        }
    }
}
