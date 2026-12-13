class Solution {
    public int minimumEffortPath(int[][] heights) {
        return dfs(heights, 0 , 0); 
    }
    public int dfs(int[][] heights, int row, int col){
     
        if(row < 0 || row >= heights.length || col < 0 || col >= heights[0].length)
            return Integer.MAX_VALUE;
        
        if(row == heights.length - 1 && col == heights[0].length - 1)
            return 0; 
        
        if(heights[row][col] == -1)
            return Integer.MAX_VALUE;

        int curHeight = heights[row][col];
        heights[row][col] =  -1; 
        // right going 
        int resultRight = Integer.MAX_VALUE;

        if (row < heights.length - 1) {
            int diff = Math.abs(curHeight - heights[row + 1][col]);
            int next = dfs(heights, row + 1, col);

            if (next != Integer.MAX_VALUE) {
                resultRight = Math.max( diff , next );
            }
        }

        int resultDown = Integer.MAX_VALUE;

        if (col < heights[0].length - 1) {
            int diff = Math.abs(curHeight - heights[row ][col + 1]);
            int next = dfs(heights, row, col + 1);

            if (next != Integer.MAX_VALUE) {
                resultDown = Math.max(diff , next );
            }
        }
        heights[row][col] = curHeight;
        return Math.min(resultRight, resultDown);
    }
}