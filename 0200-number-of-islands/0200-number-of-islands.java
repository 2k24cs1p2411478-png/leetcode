
class Solution {
    public int numIslands(char[][] grid) {
        int island = 0;

        int n = grid.length;
        int m = grid[0].length;

        int[][] visited = new int[n][m];

        Queue<int[]> q = new LinkedList<>();

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {

                if(grid[i][j] == '1' && visited[i][j] == 0) {

                    island++;

                    q.add(new int[]{i, j});
                    visited[i][j] = 1;

                    while(!q.isEmpty()) {

                        int[] node = q.poll();

                        int row = node[0];
                        int col = node[1];

                        if(row - 1 >= 0 &&
                           grid[row-1][col] == '1' &&
                           visited[row-1][col] == 0) {

                            visited[row-1][col] = 1;
                            q.add(new int[]{row-1, col});
                        }

                        
                        if(row + 1 < n &&
                           grid[row+1][col] == '1' &&
                           visited[row+1][col] == 0) {

                            visited[row+1][col] = 1;
                            q.add(new int[]{row+1, col});
                        }
                        
                        if(col - 1 >= 0 &&
                           grid[row][col-1] == '1' &&
                           visited[row][col-1] == 0) {

                            visited[row][col-1] = 1;
                            q.add(new int[]{row, col-1});
                        }

                        if(col + 1 < m &&
                           grid[row][col+1] == '1' &&
                           visited[row][col+1] == 0) {

                            visited[row][col+1] = 1;
                            q.add(new int[]{row, col+1});
                        }
                    }
                }
            }
        }

        return island;
    }
}
