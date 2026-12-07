// Graph Type 5: Undirected, Weighted, Cyclic
// Edges have weights but no direction. A-B-C-A forms an undirected cycle.
import java.util.*;

public class Graph5_Undirected_Weighted_Cyclic {
    static class Edge {
        String to;
        int weight;
        Edge(String to, int weight) { this.to = to; this.weight = weight; }
        public String toString() { return to + "(" + weight + ")"; }
    }

    static void addEdge(Map<String, List<Edge>> graph, String a, String b, int w) {
        graph.get(a).add(new Edge(b, w));
        graph.get(b).add(new Edge(a, w)); // undirected: store both directions
    }

    public static void main(String[] args) {
        Map<String, List<Edge>> graph = new LinkedHashMap<>();
        for (String v : List.of("A", "B", "C", "D")) graph.put(v, new ArrayList<>());

        addEdge(graph, "A", "B", 4);
        addEdge(graph, "B", "C", 2);
        addEdge(graph, "C", "A", 5);
        addEdge(graph, "C", "D", 3);

        System.out.println("Undirected Weighted Cyclic Graph:");
        graph.forEach((v, edges) -> System.out.println(v + " -- " + edges));
    }
}
