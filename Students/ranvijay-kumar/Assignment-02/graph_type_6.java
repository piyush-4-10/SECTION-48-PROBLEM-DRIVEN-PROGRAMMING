// Type: Undirected + Weighted + Acyclic
// Explanation: Edges work in both directions and have weights. There is no cycle.
// This connected example is a weighted tree (a tree is connected and acyclic).
import java.util.*;

class WeightedUndirectedAcyclic {
    static class Edge {
        int to, weight;
        Edge(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    static void addEdge(List<List<Edge>> graph, int u, int v, int weight) {
        graph.get(u).add(new Edge(v, weight));
        graph.get(v).add(new Edge(u, weight));
    }

    public static void main(String[] args) {
        int vertices = 4;
        List<List<Edge>> graph = new ArrayList<>();

        for (int i = 0; i < vertices; i++) graph.add(new ArrayList<>());

        addEdge(graph, 0, 1, 4);
        addEdge(graph, 1, 2, 2);
        addEdge(graph, 1, 3, 6);

        String[] name = {"A", "B", "C", "D"};
        for (int i = 0; i < vertices; i++) {
            for (Edge e : graph.get(i)) {
                System.out.println(name[i] + " -- " + name[e.to] + " (weight: " + e.weight + ")");
            }
        }
    }
}
