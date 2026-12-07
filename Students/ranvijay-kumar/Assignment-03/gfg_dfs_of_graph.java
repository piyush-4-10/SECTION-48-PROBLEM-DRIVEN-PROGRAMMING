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

    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {

        int n = adj.size();

        boolean[] visit = new boolean[n];
        ArrayList<Integer> ans = new ArrayList<>();

        dfs(0, adj, visit, ans);

        return ans;
    }
}