import java.util.*;

class Solution {

    public void dfs(int curr, ArrayList<ArrayList<Integer>> adj,
                    boolean[] visit, ArrayList<Integer> ans) {

        visit[curr] = true;
        ans.add(curr);

        for (int neighbour : adj.get(curr)) {

            if (!visit[neighbour]) {
                dfs(neighbour, adj, visit, ans);
            }
        }
    }

    public ArrayList<ArrayList<Integer>> getComponents(int V, int[][] edges) {

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < edges.length; i++) {

            int u = edges[i][0];
            int v = edges[i][1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean[] visit = new boolean[V];

        ArrayList<ArrayList<Integer>> result = new ArrayList<>();

        for (int i = 0; i < V; i++) {

            if (!visit[i]) {

                ArrayList<Integer> ans = new ArrayList<>();

                dfs(i, adj, visit, ans);

                Collections.sort(ans);

                result.add(ans);
            }
        }

        return result;
    }
}