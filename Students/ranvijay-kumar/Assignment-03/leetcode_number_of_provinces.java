class Solution {
    void dfs(int idx , int[][] isConnected , boolean[] vis ){
        vis[idx] = true;

        for (int i = 0; i < isConnected.length; i++) {

            if (isConnected[idx][i] == 1 && !vis[i]) {

                dfs(i, isConnected, vis);

            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        
        int n = isConnected.length;
        int count = 0 ; 
        boolean[] vis = new boolean[n];

        for(int i = 0 ; i<n ; i++){
            if(!vis[i]){
                count++;
                 dfs(i, isConnected, vis);
            }
        }
        return count;
    }
}