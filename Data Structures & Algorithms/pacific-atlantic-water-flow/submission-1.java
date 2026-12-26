class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int m = heights.length;
        int n = heights[0].length;

        boolean[][] pacific = new boolean[m][n];
        boolean[][] atlantic = new boolean[m][n];

        // Pacific borders
        for (int i = 0; i < m; i++)
            dfs(heights, i, 0, pacific);

        for (int j = 0; j < n; j++)
            dfs(heights, 0, j, pacific);

        // Atlantic borders
        for (int i = 0; i < m; i++)
            dfs(heights, i, n - 1, atlantic);

        for (int j = 0; j < n; j++)
            dfs(heights, m - 1, j, atlantic);

        List<List<Integer>> result = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (pacific[i][j] && atlantic[i][j]) {
                    result.add(Arrays.asList(i, j));
                }
            }
        }

        return result;
    }

    public void dfs(int[][] heights, int row, int col, boolean[][] visited) {
        visited[row][col] = true;

        int[] xs = {1, -1, 0, 0};
        int[] ys = {0, 0, 1, -1};

        for (int i = 0; i < 4; i++) {
            int newX = row + xs[i];
            int newY = col + ys[i];

            if (newX < 0 || newY < 0 ||
                newX >= heights.length || newY >= heights[0].length)
                continue;

            if (!visited[newX][newY] &&
                heights[newX][newY] >= heights[row][col]) {
                dfs(heights, newX, newY, visited);
            }
        }
    }
}