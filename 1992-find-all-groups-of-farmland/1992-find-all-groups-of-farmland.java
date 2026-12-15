class Solution {
    public int[][] findFarmland(int[][] land) {
        Queue<int[]> queue = new LinkedList<>();
         List<int[]> res = new ArrayList<>();
        int n = land.length;
        int m  = land[0].length;
        if(n == 0 && m == 0)
                return new int[0][0];
        for(int i =0;i<n;i++){
            for(int j =0;j<m;j++){
                if(land[i][j] == 1){
                    land[i][j] = 0;
                    queue.offer(new int[]{i,j});
                   res.add(bfs(land, queue, i, j));
                }
            }
        }
        return res.toArray(new int[res.size()][]);
    }
      public int[] bfs(int[][] land,Queue<int[]> queue,int r1,int c1){
        int r2 = r1,c2 = c1;
        int[][] dir = {{1,0},{0,1},{-1,0},{0,-1}};
        while(!queue.isEmpty()){
            int[] curr = queue.poll();
            r2 = Math.max(curr[0],r2);
            c2 = Math.max(curr[1],c2);
            for(int[] dirs :dir){
               int nr = curr[0] + dirs[0];
               int nc = curr[1] + dirs[1];
            
            if(nr >= 0 && nr < land.length && nc >= 0 && nc < land[0].length && land[nr][nc] == 1 ){
                land[nr][nc] = 0;
                queue.offer(new int[]{ nr,nc});
            
            }
        } 
      }
      return new int[]{r1,c1,r2,c2};
    }
}