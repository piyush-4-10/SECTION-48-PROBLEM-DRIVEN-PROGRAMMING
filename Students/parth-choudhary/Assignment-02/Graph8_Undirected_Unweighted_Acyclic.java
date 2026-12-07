// Graph Type 8: Undirected, Unweighted, Acyclic
// This is an unweighted tree: edges have no direction or weights and contain no cycle.
import java.util.*;

public class Graph8_Undirected_Unweighted_Acyclic {
    static void addEdge(Map<String, List<String>> graph, String a, String b) {
        graph.get(a).add(b);
        graph.get(b).add(a);
    }

    public static void main(String[] args) {
        Map<String, List<String>> graph = new LinkedHashMap<>();
        for (String v : List.of("A", "B", "C", "D")) graph.put(v, new ArrayList<>());

        addEdge(graph, "A", "B");
        addEdge(graph, "A", "C");
        addEdge(graph, "C", "D");

        System.out.println("Undirected Unweighted Acyclic Graph (Tree):");
        graph.forEach((v, edges) -> System.out.println(v + " -- " + edges));
    }
}
