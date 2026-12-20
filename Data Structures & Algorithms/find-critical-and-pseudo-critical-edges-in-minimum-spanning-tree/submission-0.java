class Solution {

    public List<List<Integer>> findCriticalAndPseudoCriticalEdges(
            int n, int[][] edges) {

        int[][] arr = new int[edges.length][4];

        for (int i = 0; i < edges.length; i++) {
            arr[i] = new int[]{
                edges[i][0], edges[i][1], edges[i][2], i
            };
        }

        Arrays.sort(arr, (a, b) -> a[2] - b[2]);

        int original = mst(n, arr, -1, -1);

        List<Integer> critical = new ArrayList<>();
        List<Integer> pseudo = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {

            // Skip this edge
            if (mst(n, arr, i, -1) > original) {
                critical.add(arr[i][3]);
            }

            // Force this edge
            else if (mst(n, arr, -1, i) == original) {
                pseudo.add(arr[i][3]);
            }
        }

        return Arrays.asList(critical, pseudo);
    }

    int mst(int n, int[][] edges, int skip, int force) {

        int[] parent = new int[n];

        for (int i = 0; i < n; i++)
            parent[i] = i;

        int weight = 0;
        int count = 0;

        if (force != -1) {
            int[] e = edges[force];

            parent[find(e[0], parent)] = find(e[1], parent);

            weight += e[2];
            count++;
        }

        for (int i = 0; i < edges.length; i++) {

            if (i == skip || i == force)
                continue;

            int[] e = edges[i];

            int a = find(e[0], parent);
            int b = find(e[1], parent);

            if (a != b) {
                parent[a] = b;
                weight += e[2];
                count++;
            }
        }

        return count == n - 1 ? weight : Integer.MAX_VALUE;
    }

    int find(int x, int[] parent) {
        if (parent[x] != x)
            parent[x] = find(parent[x], parent);

        return parent[x];
    }
}