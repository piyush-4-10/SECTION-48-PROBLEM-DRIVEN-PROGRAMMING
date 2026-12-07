class Solution{
    int m,n;
    public int numEnclaves(int[][] g){
        m=g.length;
        n=g[0].length;
        for(int i=0;i<m;i++){
            if(g[i][0]==1)dfs(g,i,0);
            if(g[i][n-1]==1)dfs(g,i,n-1);
        }
        for(int j=0;j<n;j++){
            if(g[0][j]==1)dfs(g,0,j);
            if(g[m-1][j]==1)dfs(g,m-1,j);
        }
        int ans=0;
        for(int[] a:g){
            for(int b:a)ans+=b;
        }
        return ans;
    }
    void dfs(int[][] g,int x,int y){
        if(x<0||y<0||x>=m||y>=n||g[x][y]==0)return;
        g[x][y]=0;
        dfs(g,x-1,y);
        dfs(g,x+1,y);
        dfs(g,x,y-1);
        dfs(g,x,y+1);
    }
}
