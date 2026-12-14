
class Solution {
    public int maxDistance(int[][] grid) {
        int n = grid.length;
        Queue<int[]> queue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) 
                    queue.offer(new int[]{i, j, 0});
                }
            }
        
        if (queue.isEmpty() || queue.size() == n * n) {
            return -1;
        }
        int[][] dirs = {{-1, 0},{1, 0},{0, -1},{0, 1}};
        int distance = 0;
        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            int row = cell[0];
            int col = cell[1];
            int dist = cell[2];
            distance = Math.max(distance, dist);
            for (int[] dir : dirs) {
                int ni = row + dir[0];
                int nj = col + dir[1];
                if (ni >= 0 && ni < n &&
                    nj >= 0 && nj < n &&
                    grid[ni][nj] == 0) {
                    grid[ni][nj] = 1;
                    queue.offer(new int[]{ni, nj, dist + 1});
                }
            }
        }

        return distance;
    }
}
