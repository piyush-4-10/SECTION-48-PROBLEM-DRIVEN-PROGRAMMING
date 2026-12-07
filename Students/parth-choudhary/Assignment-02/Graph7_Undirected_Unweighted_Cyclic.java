// Graph Type 7: Undirected, Unweighted, Cyclic
// Edges have no direction or weights. A-B-C-A forms an undirected cycle.
import java.util.*;

public class Graph7_Undirected_Unweighted_Cyclic {
    static void addEdge(Map<String, List<String>> graph, String a, String b) {
        graph.get(a).add(b);
        graph.get(b).add(a); // undirected: store both directions
    }

    public static void main(String[] args) {
        Map<String, List<String>> graph = new LinkedHashMap<>();
        for (String v : List.of("A", "B", "C", "D")) graph.put(v, new ArrayList<>());

        addEdge(graph, "A", "B");
        addEdge(graph, "B", "C");
        addEdge(graph, "C", "A");
        addEdge(graph, "C", "D");

        System.out.println("Undirected Unweighted Cyclic Graph:");
        graph.forEach((v, edges) -> System.out.println(v + " -- " + edges));
    }
}
