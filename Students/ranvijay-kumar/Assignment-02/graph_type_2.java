// Type: Directed + Weighted + Acyclic
// Explanation: Edges have directions and weights. There is no directed cycle.
// Example: A task must finish before the next task can start.
import java.util.*;

class WeightedDAG {
    static class Edge {
        int to, weight;
        Edge(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    public static void main(String[] args) {
        int vertices = 4;
        List<List<Edge>> graph = new ArrayList<>();

        for (int i = 0; i < vertices; i++) graph.add(new ArrayList<>());

        graph.get(0).add(new Edge(1, 4)); // A -> B
        graph.get(0).add(new Edge(2, 2)); // A -> C
        graph.get(1).add(new Edge(3, 6)); // B -> D
        graph.get(2).add(new Edge(3, 3)); // C -> D

        String[] name = {"A", "B", "C", "D"};
        for (int i = 0; i < vertices; i++) {
            for (Edge e : graph.get(i)) {
                System.out.println(name[i] + " -> " + name[e.to] + " (weight: " + e.weight + ")");
            }
        }
    }
}
