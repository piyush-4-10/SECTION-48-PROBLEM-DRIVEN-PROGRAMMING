class Solution{
    public int[][] floodFill(int[][] g,int sr,int sc,int color){
        int old=g[sr][sc];
        if(old==color)return g;
        int m=g.length,n=g[0].length;
        Queue<int[]> q=new LinkedList<>();
        q.offer(new int[]{sr,sc});
        g[sr][sc]=color;
        int[] dx={-1,1,0,0},dy={0,0,-1,1};
        while(!q.isEmpty()){
            int[] p=q.poll();
            for(int k=0;k<4;k++){
                int x=p[0]+dx[k],y=p[1]+dy[k];
                if(x>=0&&y>=0&&x<m&&y<n&&g[x][y]==old){
                    g[x][y]=color;
                    q.offer(new int[]{x,y});
                }
            }
        }
        return g;
    }
}
