// Type: Undirected + Weighted + Cyclic
// Explanation: Edges work in both directions and have weights.
// A cycle exists: A -- B -- C -- A. Example: a road network.
import java.util.*;

class WeightedUndirectedCyclic {
    static class Edge {
        int to, weight;
        Edge(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    static void addEdge(List<List<Edge>> graph, int u, int v, int weight) {
        graph.get(u).add(new Edge(v, weight));
        graph.get(v).add(new Edge(u, weight)); // reverse edge
    }

    public static void main(String[] args) {
        int vertices = 3;
        List<List<Edge>> graph = new ArrayList<>();

        for (int i = 0; i < vertices; i++) graph.add(new ArrayList<>());

        addEdge(graph, 0, 1, 5);
        addEdge(graph, 1, 2, 3);
        addEdge(graph, 2, 0, 7); // completes the cycle

        String[] name = {"A", "B", "C"};
        for (int i = 0; i < vertices; i++) {
            for (Edge e : graph.get(i)) {
                System.out.println(name[i] + " -- " + name[e.to] + " (weight: " + e.weight + ")");
            }
        }
    }
}
