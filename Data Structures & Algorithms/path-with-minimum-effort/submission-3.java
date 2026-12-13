class Solution {
    public int minimumEffortPath(int[][] heights) {

        int m = heights.length;
        int n = heights[0].length;

        int[][] efforts = new int[m][n];

        for (int[] row : efforts) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[2], b[2])
        );

        pq.offer(new int[]{0, 0, 0});
        efforts[0][0] = 0;

        int[][] directions = {
            {0, 1}, {0, -1}, {1, 0}, {-1, 0}
        };

        while (!pq.isEmpty()) {

            int[] current = pq.poll();

            int row = current[0];
            int col = current[1];
            int effort = current[2];

            if (row == m - 1 && col == n - 1) {
                return effort;
            }

            if (effort > efforts[row][col]) {
                continue;
            }

            for (int[] dir : directions) {

                int nr = row + dir[0];
                int nc = col + dir[1];

                if (nr < 0 || nr >= m || nc < 0 || nc >= n) {
                    continue;
                }

                int diff = Math.abs(
                    heights[row][col] - heights[nr][nc]
                );

                int newEffort = Math.max(effort, diff);

                if (newEffort < efforts[nr][nc]) {

                    efforts[nr][nc] = newEffort;

                    pq.offer(new int[]{nr, nc, newEffort});
                }
            }
        }

        return 0;
    }
}