class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<int[]> q = new LinkedList<>();
        for(int i = 0; i < grid.length; i++){
          for(int j= 0; j < grid[0].length; j++){
            if(grid[i][j] == 2)
                q.add(new int[]{i, j}); 
          }  
        }
        int[] xs = {1, -1, 0, 0};
        int[] ys = {0 , 0, 1, -1}; 
        int counter = -1; 
        while(!q.isEmpty()){
            
            int size = q.size(); 
            for(int k = 0; k < size; k++){
                int[] cell = q.poll(); 
                for(int j = 0; j < 4; j++){
                    int newX = cell[0] + xs[j] ; 
                    int newY = cell[1] + ys[j]; 
                    if(newX < 0 || newY < 0 || newX >= grid.length 
                            || newY >= grid[0].length){
                        continue; 
                    }
                    if(grid[newX][newY] == 0 || grid[newX][newY] == 2)
                        continue;
                    if(grid[newX][newY] == 1){
                        grid[newX][newY] = 2; 
                        q.add(new int[]{newX, newY});
                    }
                }
            }
            counter++; 
        }

        for(int i = 0; i < grid.length; i++){
          for(int j= 0; j < grid[0].length; j++){
            if(grid[i][j] == 1)
                return -1; 
          }  
        }
        return counter; 
    }
}


/* Notes: 
This is a BFS problem 

*/ 
