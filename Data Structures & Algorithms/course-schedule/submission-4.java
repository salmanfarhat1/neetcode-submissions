class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        HashMap<Integer, List<Integer>> graph = new HashMap<>();
        constructGraph(numCourses, prerequisites, graph);
        for(int i =0; i < numCourses; i++){
            if(hasCycles(graph, i, new HashSet<>(), new HashSet<>()))
                return false;
        }
        return true;
    }
    public boolean hasCycles(HashMap<Integer, List<Integer>> graph, int course, Set<Integer> path, Set<Integer> visited){
        if(path.contains(course))
            return true; 
        if(visited.contains(course))
            return false;
        path.add(course);
        List<Integer> neigh = graph.get(course);
        boolean result = false;
        for(int i = 0; i < neigh.size(); i++){
            if(hasCycles(graph, neigh.get(i), path, visited)){
                return true;
            }
        }  
        path.remove(course); 
        visited.add(course); 
        return false;
        
    }

    public void constructGraph(int numCourses, int[][] prerequisites,
                               HashMap<Integer, List<Integer>> graph) {

        for (int i = 0; i < numCourses; i++) {
            graph.put(i, new ArrayList<>());
        }

        for (int[] edge : prerequisites) {
            List<Integer> neighs = graph.get(edge[0]);
            neighs.add(edge[1]);
        }
    }
}