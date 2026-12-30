class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        HashMap<Integer, List<Integer>> graph = new HashMap<>();

        for(int[] edge : edges){
            graph.putIfAbsent(edge[0], new ArrayList<>());
            graph.putIfAbsent(edge[1], new ArrayList<>());

            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);

            Set<Integer> visited = new HashSet<>();

            if(hasCycle(graph, edge[0], -1, visited))
                return edge;
        }

        return null;
    }

    public boolean hasCycle(HashMap<Integer, List<Integer>> graph,
                            int cur, int parent, Set<Integer> visited){

        if(visited.contains(cur))
            return true;

        visited.add(cur);

        List<Integer> neigh = graph.get(cur);

        for(int i = 0; i < neigh.size(); i++){
            int next = neigh.get(i);

            if(next == parent)
                continue;

            if(hasCycle(graph, next, cur, visited))
                return true;
        }

        return false;
    }
}