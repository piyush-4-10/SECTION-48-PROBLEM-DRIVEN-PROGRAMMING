// Graph Type 1: Directed, Weighted, Cyclic
// Each edge has a direction and a weight. A -> B -> C -> A forms a cycle.
import java.util.*;

public class Graph1_Directed_Weighted_Cyclic {
    static class Edge {
        String to;
        int weight;
        Edge(String to, int weight) { this.to = to; this.weight = weight; }
        public String toString() { return to + "(" + weight + ")"; }
    }

    public static void main(String[] args) {
        Map<String, List<Edge>> graph = new LinkedHashMap<>();
        for (String v : List.of("A", "B", "C")) graph.put(v, new ArrayList<>());

        graph.get("A").add(new Edge("B", 4));
        graph.get("B").add(new Edge("C", 2));
        graph.get("C").add(new Edge("A", 5));

        System.out.println("Directed Weighted Cyclic Graph:");
        graph.forEach((v, edges) -> System.out.println(v + " -> " + edges));
    }
}
