// Graph Type 4: Directed, Unweighted, Acyclic (Unweighted DAG)
// Edges have directions and no weights. The graph contains no directed cycle.
import java.util.*;

public class Graph4_Directed_Unweighted_Acyclic {
    public static void main(String[] args) {
        Map<String, List<String>> graph = new LinkedHashMap<>();
        for (String v : List.of("A", "B", "C", "D")) graph.put(v, new ArrayList<>());

        graph.get("A").add("B");
        graph.get("A").add("C");
        graph.get("B").add("D");
        graph.get("C").add("D");

        System.out.println("Directed Unweighted Acyclic Graph (DAG):");
        graph.forEach((v, edges) -> System.out.println(v + " -> " + edges));
    }
}
