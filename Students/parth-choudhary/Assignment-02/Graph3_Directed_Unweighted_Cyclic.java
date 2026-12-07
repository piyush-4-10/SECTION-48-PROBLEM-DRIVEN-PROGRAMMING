// Graph Type 3: Directed, Unweighted, Cyclic
// Edges have directions but no weights. A -> B -> C -> A forms a cycle.
import java.util.*;

public class Graph3_Directed_Unweighted_Cyclic {
    public static void main(String[] args) {
        Map<String, List<String>> graph = new LinkedHashMap<>();
        for (String v : List.of("A", "B", "C")) graph.put(v, new ArrayList<>());

        graph.get("A").add("B");
        graph.get("B").add("C");
        graph.get("C").add("A");

        System.out.println("Directed Unweighted Cyclic Graph:");
        graph.forEach((v, edges) -> System.out.println(v + " -> " + edges));
    }
}
