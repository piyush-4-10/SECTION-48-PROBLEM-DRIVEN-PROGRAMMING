class Solution{
    int countIslands(int[][] g,int r,int c){
        boolean[][] v=new boolean[r][c];
        int ans=0;
        int[] dr={-1,1,0,0,-1,-1,1,1};
        int[] dc={0,0,-1,1,-1,1,-1,1};
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                if(g[i][j]==1&&!v[i][j]){
                    ans++;
                    Queue<int[]> q=new LinkedList<>();
                    q.offer(new int[]{i,j});
                    v[i][j]=true;
                    while(!q.isEmpty()){
                        int[] p=q.poll();
                        for(int k=0;k<8;k++){
                            int x=p[0]+dr[k],y=p[1]+dc[k];
                            if(x>=0&&y>=0&&x<r&&y<c&&g[x][y]==1&&!v[x][y]){
                                v[x][y]=true;
                                q.offer(new int[]{x,y});
                            }
                        }
                    }
                }
            }
        }
        return ans;
    }
}
