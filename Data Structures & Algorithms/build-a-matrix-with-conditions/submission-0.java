
class Solution {

    List<Integer>[] createGraph(int k, int[][] conditions) {

        List<Integer>[] graph = new ArrayList[k + 1];

        for (int i = 1; i <= k; i++)
            graph[i] = new ArrayList<>();

        for (int[] condition : conditions) {
            int from = condition[0];
            int to = condition[1];

            graph[from].add(to);
        }

        return graph;
    }

    boolean hasCycle(int k, List<Integer>[] graph) {

        int[] indegree = new int[k + 1];

        for (int i = 1; i <= k; i++) {
            for (int next : graph[i])
                indegree[next]++;
        }

        Queue<Integer> queue = new LinkedList<>();

        for (int i = 1; i <= k; i++) {
            if (indegree[i] == 0)
                queue.offer(i);
        }

        int count = 0;

        while (!queue.isEmpty()) {

            int node = queue.poll();
            count++;

            for (int next : graph[node]) {
                indegree[next]--;

                if (indegree[next] == 0)
                    queue.offer(next);
            }
        }

        return count != k;
    }

    int[] topologicalSort(int k, List<Integer>[] graph) {

        int[] indegree = new int[k + 1];

        for (int i = 1; i <= k; i++) {
            for (int next : graph[i])
                indegree[next]++;
        }

        Queue<Integer> queue = new LinkedList<>();

        for (int i = 1; i <= k; i++) {
            if (indegree[i] == 0)
                queue.offer(i);
        }

        int[] order = new int[k];
        int index = 0;

        while (!queue.isEmpty()) {

            int node = queue.poll();
            order[index++] = node;

            for (int next : graph[node]) {
                indegree[next]--;

                if (indegree[next] == 0)
                    queue.offer(next);
            }
        }

        return order;
    }

    public int[][] buildMatrix(int k, int[][] rowConditions,
                               int[][] colConditions) {

        List<Integer>[] rowGraph = createGraph(k, rowConditions);
        List<Integer>[] colGraph = createGraph(k, colConditions);

        if (hasCycle(k, rowGraph) || hasCycle(k, colGraph))
            return new int[0][0];

        int[] rowOrder = topologicalSort(k, rowGraph);
        int[] colOrder = topologicalSort(k, colGraph);

        int[] rowPosition = new int[k + 1];
        int[] colPosition = new int[k + 1];

        for (int i = 0; i < k; i++) {
            rowPosition[rowOrder[i]] = i;
            colPosition[colOrder[i]] = i;
        }

        int[][] matrix = new int[k][k];

        for (int num = 1; num <= k; num++) {
            matrix[rowPosition[num]][colPosition[num]] = num;
        }

        return matrix;
    }
}
