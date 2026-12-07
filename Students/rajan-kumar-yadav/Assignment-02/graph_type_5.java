import java.util.*;

public class graph_type_5 {

    public static void main(String[] args) {
        int vertices = 4;

        List<List<String>> graph = new ArrayList<>();

        for (int i = 0; i < vertices; i++) {
            graph.add(new ArrayList<>());
        }
        addEdge(graph, 0, 1, 5);
        addEdge(graph, 1, 2, 3);
        addEdge(graph, 2, 0, 7);
        addEdge(graph, 2, 3, 2);

        System.out.println("Undirected Weighted Cyclic Graph");

        for (int i = 0; i < vertices; i++) {
            System.out.println(i + " -> " + graph.get(i));
        }
    }

    static void addEdge(List<List<String>> graph,
                        int u, int v, int weight) {
        graph.get(u).add(v + "(" + weight + ")");
        graph.get(v).add(u + "(" + weight + ")");
    }
}
