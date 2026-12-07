// Type: Directed + Unweighted + Cyclic
// Explanation: Edges have directions but no weights. A directed cycle exists:
// A -> B -> C -> A.
import java.util.*;

class UnweightedDirectedCyclic {
    public static void main(String[] args) {
        int vertices = 3;
        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < vertices; i++) graph.add(new ArrayList<>());

        graph.get(0).add(1); // A -> B
        graph.get(1).add(2); // B -> C
        graph.get(2).add(0); // C -> A (cycle)

        String[] name = {"A", "B", "C"};
        for (int i = 0; i < vertices; i++) {
            for (int neighbor : graph.get(i)) {
                System.out.println(name[i] + " -> " + name[neighbor]);
            }
        }
    }
}
