
class Solution {

    class Neighbor {
        int val;
        int weight;
        int index;

        public Neighbor(int val, int weight, int index) {
            this.val = val;
            this.weight = weight;
            this.index = index;
        }
    }

    public List<List<Integer>> findCriticalAndPseudoCriticalEdges(
            int n, int[][] edges) {

        HashMap<Integer, List<Neighbor>> graph = new HashMap<>();

        createGraph(edges, n, graph);

        int originalWeight = createMST(graph, n, -1, -1);

        List<Integer> critical = new ArrayList<>();
        List<Integer> pseudo = new ArrayList<>();

        for (int i = 0; i < edges.length; i++) {

            // Try removing edge i
            int withoutEdge = createMST(graph, n, i, -1);

            if (withoutEdge > originalWeight) {
                critical.add(i);
                continue;
            }

            // Try forcing edge i
            int withEdge = createMST(graph, n, -1, i);

            if (withEdge == originalWeight) {
                pseudo.add(i);
            }
        }

        return Arrays.asList(critical, pseudo);
    }

    public void createGraph(int[][] edges, int n,
                            HashMap<Integer, List<Neighbor>> graph) {

        for (int i = 0; i < n; i++) {
            graph.put(i, new ArrayList<>());
        }

        for (int i = 0; i < edges.length; i++) {

            int src = edges[i][0];
            int dst = edges[i][1];
            int w = edges[i][2];

            graph.get(src).add(new Neighbor(dst, w, i));
            graph.get(dst).add(new Neighbor(src, w, i));
        }
    }

    public int createMST(HashMap<Integer, List<Neighbor>> graph,
                         int n, int skipEdge, int forceEdge) {

        Set<Integer> addedNodes = new HashSet<>();

        int weight = 0;

        // Force an edge if requested
        if (forceEdge != -1) {

            for (int node : graph.keySet()) {
                for (Neighbor neigh : graph.get(node)) {

                    if (neigh.index == forceEdge) {
                        addedNodes.add(node);
                        addedNodes.add(neigh.val);
                        weight += neigh.weight;
                        break;
                    }
                }

                if (addedNodes.size() == 2)
                    break;
            }
        } else {
            // Normal Prim: start from node 0
            addedNodes.add(0);
        }

        while (addedNodes.size() != n) {

            int cheaperSrc = -1;
            int cheaperDst = -1;
            int cheaperWeight = Integer.MAX_VALUE;

            for (int node : addedNodes) {

                for (Neighbor neigh : graph.get(node)) {

                    // Ignore the excluded edge
                    if (neigh.index == skipEdge ||
                        neigh.index == forceEdge)
                        continue;

                    // Ignore nodes already in MST
                    if (addedNodes.contains(neigh.val))
                        continue;

                    if (neigh.weight < cheaperWeight) {
                        cheaperWeight = neigh.weight;
                        cheaperSrc = node;
                        cheaperDst = neigh.val;
                    }
                }
            }

            // No edge can connect the remaining nodes
            if (cheaperDst == -1)
                return Integer.MAX_VALUE;

            weight += cheaperWeight;
            addedNodes.add(cheaperDst);
        }

        return weight;
    }
}
