class Solution {
    public int islandPerimeter(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int sum = 0; 
        for(int i =0; i < m; i++){
            for(int j = 0; j < n;j++){
                sum += checkFourSides(grid , i, j); 
            }
        }
        return sum ;
    }
    public int checkFourSides(int[][] grid, int x, int y){
        if(grid[x][y] == 0 )
            return 0; 

        int result  =4; 

        int[] xs ={1, -1, 0, 0}; 
        int[] ys = {0, 0, -1 ,  1}; 

        for(int i =0; i < 4; i++){
            int newX = x + xs[i]; 
            int newY = y+ ys[i]; 
            if(newX < 0 || newX >= grid.length || newY < 0 || newY >= grid[0].length){
                continue; 
            }
            else{
                if(grid[newX][newY] == 1)
                    result--;
            }
        }
        return result; 
    }
}