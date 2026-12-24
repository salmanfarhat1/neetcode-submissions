class Solution {
    public void islandsAndTreasure(int[][] grid) {
        Queue<int[]> queue = new LinkedList<>(); 
        for(int i =0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                if(grid[i][j] == 0)
                    queue.add(new int[]{i, j});
            }
        }
        int counter = 0; 
        int[] xs = {-1, 1, 0, 0};
        int[] ys = {0, 0, 1, -1};
        while(!queue.isEmpty()){
            int size = queue.size();
            for(int i = 0; i < size; i++){
                int[] cell = queue.poll(); 
                grid[cell[0]][cell[1]] = counter; 
                for(int k = 0; k < 4; k++){
                    int newX = cell[0] + xs[k]; 
                    int newY = cell[1] + ys[k];
                    if(newX < 0 || newY <0 
                        || newX >= grid.length || newY >= grid[0].length){
                        continue; 
                    }
                    if(grid[newX][newY] == -1)
                        continue; 
                    if(grid[newX][newY] == 2147483647) {
                        grid[newX][newY] = counter + 1;
                        queue.add(new int[]{newX, newY});
                    }
                }
            }
            counter++; 

        } 

    }
}


/* Notes: 
this is a BFS question 
add all zeros to the queue then remove all of thema nd add the ones do that untill what ? 
there is no more 2147483647 neighbor 
unill the queue is empty no other land is reachable 
*/