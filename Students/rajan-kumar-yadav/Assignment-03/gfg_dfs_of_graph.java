import java.util.*;

class Solution {

    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {

        int n = adj.size();

        boolean[] visited = new boolean[n];

        ArrayList<Integer> result = new ArrayList<>();

        traverse(0, adj, visited, result);

        return result;
    }

    void traverse(int node, ArrayList<ArrayList<Integer>> adj,
                  boolean[] visited, ArrayList<Integer> result) {

        visited[node] = true;
        result.add(node);

        for (int next : adj.get(node)) {

            if (!visited[next]) {
                traverse(next, adj, visited, result);
            }
        }
    }
}
