class Solution {
    public int islandPerimeter(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    return dfs(grid, i, j, new boolean[m][n]);
                }
            }
        }
        return 0;
    }

    public int dfs(int[][] grid, int x, int y, boolean[][] visited) {
        if (x < 0 || x >= grid.length || y < 0 || y >= grid[0].length) return 1; // grid edge
        if (grid[x][y] == 0) return 1;  // water
        if (visited[x][y]) return 0;    // already counted

        visited[x][y] = true;
        int result = 0;
        int[] xs = {1, -1, 0, 0};
        int[] ys = {0, 0, -1, 1};
        for (int i = 0; i < 4; i++) {
            result += dfs(grid, x + xs[i], y + ys[i], visited);
        }
        return result;
    }
}