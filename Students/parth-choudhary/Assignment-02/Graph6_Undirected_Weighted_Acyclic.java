// Graph Type 6: Undirected, Weighted, Acyclic
// This is a weighted tree: edges have weights, are undirected, and contain no cycle.
import java.util.*;

public class Graph6_Undirected_Weighted_Acyclic {
    static class Edge {
        String to;
        int weight;
        Edge(String to, int weight) { this.to = to; this.weight = weight; }
        public String toString() { return to + "(" + weight + ")"; }
    }

    static void addEdge(Map<String, List<Edge>> graph, String a, String b, int w) {
        graph.get(a).add(new Edge(b, w));
        graph.get(b).add(new Edge(a, w));
    }

    public static void main(String[] args) {
        Map<String, List<Edge>> graph = new LinkedHashMap<>();
        for (String v : List.of("A", "B", "C", "D")) graph.put(v, new ArrayList<>());

        addEdge(graph, "A", "B", 4);
        addEdge(graph, "A", "C", 2);
        addEdge(graph, "C", "D", 5);

        System.out.println("Undirected Weighted Acyclic Graph (Tree):");
        graph.forEach((v, edges) -> System.out.println(v + " -- " + edges));
    }
}
