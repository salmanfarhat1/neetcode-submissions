class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<int[]> q = new LinkedList<>();

        int fresh = 0;

        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                if(grid[i][j] == 2)
                    q.add(new int[]{i, j});
                else if(grid[i][j] == 1)
                    fresh++;
            }
        }

        int[] xs = {1, -1, 0, 0};
        int[] ys = {0, 0, 1, -1};

        int counter = 0;

        while(!q.isEmpty() && fresh > 0){
            int size = q.size();

            for(int k = 0; k < size; k++){
                int[] cell = q.poll();

                for(int j = 0; j < 4; j++){
                    int newX = cell[0] + xs[j];
                    int newY = cell[1] + ys[j];

                    if(newX < 0 || newY < 0 ||
                       newX >= grid.length ||
                       newY >= grid[0].length)
                        continue;

                    if(grid[newX][newY] != 1)
                        continue;

                    grid[newX][newY] = 2;
                    fresh--;

                    q.add(new int[]{newX, newY});
                }
            }

            counter++;
        }

        return fresh == 0 ? counter : -1;
    }
}