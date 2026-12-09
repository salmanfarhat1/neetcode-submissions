class Solution {
    public List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites, int[][] queries) {
        HashMap<Integer, List<Integer>> graph = new HashMap();
        constructGraph(prerequisites, graph , numCourses);  
        printGraph(graph);

        List<Boolean> result = new ArrayList();

        for(int i = 0; i < queries.length; i++){
            int[] query = queries[i]; 
            result.add(dfs(graph, query[0], query[1]));   
        } 
        return result;  
    }

    public boolean dfs(HashMap<Integer, List<Integer>> graph, int src, int dst){
        if(src == dst)
            return true;

        List<Integer> neighs = graph.get(src); 
        for(int i = 0; i < neighs.size(); i++ ){
            if(dfs(graph, neighs.get(i), dst))
                return true; 
        }
        return false;
    }

    public void printGraph(HashMap<Integer, List<Integer>> graph) {
        for (int node : graph.keySet()) {
            System.out.println(node + " -> " + graph.get(node));
        }
    }

    public void constructGraph( int[][] prerequisites, HashMap<Integer, List<Integer>> graph, int numCourses ){
        for(int i = 0 ; i < numCourses; i++){
            graph.put(i, new ArrayList<>() );
        }
        for(int i  =0 ; i < prerequisites.length; i++){
            int[] dep = prerequisites[i]; 
            List<Integer> neighbors = graph.get(dep[0]);
            neighbors.add(dep[1]); 
            graph.put(dep[0], neighbors);
        }
    }
}