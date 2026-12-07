class Solution{
    public int numEnclaves(int[][] g){
        int m=g.length,n=g[0].length;
        Queue<int[]> q=new LinkedList<>();
        int[] dx={-1,1,0,0},dy={0,0,-1,1};
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if((i==0||j==0||i==m-1||j==n-1)&&g[i][j]==1){
                    q.offer(new int[]{i,j});
                    g[i][j]=0;
                }
            }
        }
        while(!q.isEmpty()){
            int[] p=q.poll();
            for(int k=0;k<4;k++){
                int x=p[0]+dx[k],y=p[1]+dy[k];
                if(x>=0&&y>=0&&x<m&&y<n&&g[x][y]==1){
                    g[x][y]=0;
                    q.offer(new int[]{x,y});
                }
            }
        }
        int ans=0;
        for(int[] a:g){
            for(int b:a)ans+=b;
        }
        return ans;
    }
}
