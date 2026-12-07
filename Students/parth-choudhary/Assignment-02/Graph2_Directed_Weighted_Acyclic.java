// Graph Type 2: Directed, Weighted, Acyclic (Weighted DAG)
// Edges have directions and weights. No directed path returns to its starting vertex.
import java.util.*;

public class Graph2_Directed_Weighted_Acyclic {
    static class Edge {
        String to;
        int weight;
        Edge(String to, int weight) { this.to = to; this.weight = weight; }
        public String toString() { return to + "(" + weight + ")"; }
    }

    public static void main(String[] args) {
        Map<String, List<Edge>> graph = new LinkedHashMap<>();
        for (String v : List.of("A", "B", "C", "D")) graph.put(v, new ArrayList<>());

        graph.get("A").add(new Edge("B", 3));
        graph.get("A").add(new Edge("C", 2));
        graph.get("B").add(new Edge("D", 4));
        graph.get("C").add(new Edge("D", 1));

        System.out.println("Directed Weighted Acyclic Graph (DAG):");
        graph.forEach((v, edges) -> System.out.println(v + " -> " + edges));
    }
}
