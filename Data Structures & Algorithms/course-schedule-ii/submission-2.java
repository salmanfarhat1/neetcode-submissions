class Solution {
    List<Integer> list = new ArrayList<>(); 

    public int[] findOrder(int numCourses, int[][] prerequisites) {

        HashMap<Integer, List<Integer>> graph = new HashMap<>();
        constructGraph(numCourses, prerequisites, graph);

        Set<Integer> visited = new HashSet<>();

        for(int i = 0; i < numCourses; i++){
            if(hasCycles(graph, i, new HashSet<>(), visited)){
                return new int[]{};
            }
        }

        return list.stream().mapToInt(Integer::intValue).toArray();
    }

    public boolean hasCycles(HashMap<Integer, List<Integer>> graph,
                             int course,
                             Set<Integer> path,
                             Set<Integer> visited){

        if(path.contains(course)){
            return true;
        }

        if(visited.contains(course)){
            return false;
        }

        path.add(course);

        List<Integer> neigh = graph.get(course);

        for(int i = 0; i < neigh.size(); i++){
            if(hasCycles(graph, neigh.get(i), path, visited)){
                return true;
            }
        }

        path.remove(course);
        visited.add(course);

        list.add(course);

        return false;
    }

    public void constructGraph(int numCourses, int[][] prerequisites,
                               HashMap<Integer, List<Integer>> graph) {

        for (int i = 0; i < numCourses; i++) {
            graph.put(i, new ArrayList<>());
        }

        for (int[] edge : prerequisites) {
            graph.get(edge[0]).add(edge[1]);
        }
    }
}