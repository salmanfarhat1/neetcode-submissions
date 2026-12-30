class Solution {
    
    public boolean validTree(int n, int[][] edges) {
        HashMap<Integer, List<Integer>> graph = new HashMap<>();
        contructGraph( n, edges , graph);
        Set<Integer> path = new HashSet<>();
        if(!dfs(0, graph, -1, path)) 
            return false;
        return path.size() == n; 
        
    }
    public boolean dfs(int cur, HashMap<Integer, List<Integer>> graph, int parent, Set<Integer> path){
        if(path.contains(cur))
            return false;
        path.add(cur);
        List<Integer> neigh = graph.get(cur);
        for(int i =0; i < neigh.size(); i++){
            int neighbor = neigh.get(i);
            if(neighbor == parent)
                continue;
            if(!dfs(neighbor, graph, cur, path))
                return false;
        } 
        // path.remove(cur);
        return true;
    } 
    public void contructGraph(int n, int[][] edges, HashMap<Integer, List<Integer>> graph){
        for(int i =0; i < n; i++){
            graph.put(i, new ArrayList<>());
        }
        for(int[] edge: edges){
            List<Integer> neigh1 = graph.get(edge[0]);
            List<Integer> neigh2 = graph.get(edge[1]);
            neigh1.add(edge[1]);
            neigh2.add(edge[0]);
            graph.put(edge[0], neigh1);
            graph.put(edge[1], neigh2);
        }
    }
}
