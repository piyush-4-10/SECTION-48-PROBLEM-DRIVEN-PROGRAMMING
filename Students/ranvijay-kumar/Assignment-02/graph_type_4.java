// Type: Directed + Unweighted + Acyclic
// Explanation: Edges have directions and no weights. No directed cycle exists.
// Example: build dependencies where one task depends on another.
import java.util.*;

class UnweightedDAG {
    public static void main(String[] args) {
        int vertices = 4;
        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < vertices; i++) graph.add(new ArrayList<>());

        graph.get(0).add(1); // A -> B
        graph.get(0).add(2); // A -> C
        graph.get(1).add(3); // B -> D
        graph.get(2).add(3); // C -> D

        String[] name = {"A", "B", "C", "D"};
        for (int i = 0; i < vertices; i++) {
            for (int neighbor : graph.get(i)) {
                System.out.println(name[i] + " -> " + name[neighbor]);
            }
        }
    }
}
