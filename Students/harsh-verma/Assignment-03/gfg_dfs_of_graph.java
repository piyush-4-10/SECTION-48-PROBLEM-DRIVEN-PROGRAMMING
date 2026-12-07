import java.util.*;
class Solution {
    public ArrayList<Integer> dfs( ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        boolean[] visited = new boolean[V];
        ArrayList<Integer> result = new ArrayList<>();
        helper(0, adj, visited, result);
        return result;
    }
    public void helper(int node, ArrayList<ArrayList<Integer>> adj,boolean[] visited,ArrayList<Integer> result) {
        visited[node] = true;
        result.add(node);
        for (int neighbour : adj.get(node)){
            if (!visited[neighbour]) {
                helper(neighbour, adj, visited, result);
            }
        }
    }
}