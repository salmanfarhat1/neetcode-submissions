class Solution {
    public int numIslands(char[][] grid) {
        int m =grid.length; 
        int n = grid[0].length;
        int counter = 0; 

        for(int i = 0; i < m; i++){ 
            for(int j = 0; j < n; j++){
                if(grid[i][j] != '0'){
                    dfs(grid, i, j); 
                    counter++;
                }
            }
        }
        return counter;
    }
    public void dfs(char[][] grid, int row, int col){
        if(row < 0 || row >= grid.length || col < 0 || col >= grid[0].length)
            return; 
        if(grid[row][col] == '0')
            return;

        
        grid[row][col] = '0';

        int[] xs = {1 , -1, 0, 0};
        int[] ys = {0 , 0, -1, 1};

        for(int i = 0; i < 4; i++){
            int newX = xs[i] + row; 
            int newY = ys[i] + col; 
            dfs(grid, newX, newY );
        }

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