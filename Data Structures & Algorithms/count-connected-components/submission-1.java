class Solution {
    public int countComponents(int n, int[][] edges) {
        Set<Integer> visited = new HashSet<>();
        HashMap<Integer, List<Integer>> graph  = new HashMap<>(); 
        contructGraph(n, edges, graph); 
        int counter = 0; 
        for(int i = 0; i < n; i++){
            if(!visited.contains(i)){
                dfs(graph, i, visited );
                counter++;
            }
        }
        return counter;
        

    }
    public void dfs(HashMap<Integer, List<Integer>> graph, int cur, Set<Integer> visited){
        if(visited.contains(cur))
            return;
        visited.add(cur);
        List<Integer> neigh = graph.get(cur); 
        for(int i = 0; i < neigh.size(); i++){
            dfs(graph, neigh.get(i), visited); 
        } 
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
