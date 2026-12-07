import java.util.*;

class Solution {
    // DFS starts at vertex 0; neighbors are visited in adjacency-list order.
    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        ArrayList<Integer> answer = new ArrayList<>();
        boolean[] seen = new boolean[adj.size()];
        if (!adj.isEmpty()) visit(0, adj, seen, answer);
        return answer;
    }

    private void visit(int u, ArrayList<ArrayList<Integer>> adj,
                       boolean[] seen, ArrayList<Integer> answer) {
        seen[u] = true;
        answer.add(u);
        for (int v : adj.get(u))
            if (!seen[v]) visit(v, adj, seen, answer);
    }

    // Local test driver; GeeksforGeeks supplies its own driver.
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < 5; i++) adj.add(new ArrayList<>());
        adj.get(0).addAll(Arrays.asList(2, 3, 1));
        adj.get(1).add(0);
        adj.get(2).addAll(Arrays.asList(0, 4));
        adj.get(3).add(0);
        adj.get(4).add(2);
        System.out.println(new Solution().dfs(adj)); // [0, 2, 4, 3, 1]
    }
}
