class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        HashMap<Integer, List<Integer>> graph = new HashMap<>();

        for(int[] edge : edges){
            graph.putIfAbsent(edge[0], new ArrayList<>());
            graph.putIfAbsent(edge[1], new ArrayList<>());

            Set<Integer> visited = new HashSet<>();

            if(hasCycle(graph, edge[0], edge[1], visited))
                return edge;

            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }

        return null;
    }

    public boolean hasCycle(HashMap<Integer, List<Integer>> graph,
                            int cur, int target, Set<Integer> visited){

        if(cur == target)
            return true;

        if(visited.contains(cur))
            return false;

        visited.add(cur);

        List<Integer> neigh = graph.get(cur);

        for(int i = 0; i < neigh.size(); i++){
            if(hasCycle(graph, neigh.get(i), target, visited))
                return true;
        }

        return false;
    }
}