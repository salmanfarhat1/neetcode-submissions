class Solution {
    int max = -1; 
    public int maxAreaOfIsland(int[][] grid) {
        int m =grid.length; 
        int n = grid[0].length;
        int counter = 0; 

        for(int i = 0; i < m; i++){ 
            for(int j = 0; j < n; j++){
                if(grid[i][j] != 0){
                    max = Math.max(max, 1 +dfs(grid, i, j)); 
                }
            }
        }
        return max;
    }
    public int dfs(int[][] grid, int row, int col){

        if(row < 0 || row >= grid.length || col < 0 || col >= grid[0].length)
            return 0; 
        if(grid[row][col] == 0)
            return 0;

        
        grid[row][col] = 0;

        int[] xs = {1 , -1, 0, 0};
        int[] ys = {0 , 0, -1, 1};
        int result = 0; 
        for(int i = 0; i < 4; i++){
            int newX = xs[i] + row; 
            int newY = ys[i] + col; 
            if(newX < 0 || newX >= grid.length || newY < 0 || newY >= grid[0].length )
                continue;
            if(grid[newX][newY] == 1 )
                result +=  1 + dfs(grid, newX, newY );
        }

        return result;
    }
}






/* Notes:

Input: grid = [
    ["0","1","1","1","0"],
    ["0","1","0","1","0"],
    ["1","1","0","0","0"],
    ["0","0","0","0","0"]
]
Output: 1


*/