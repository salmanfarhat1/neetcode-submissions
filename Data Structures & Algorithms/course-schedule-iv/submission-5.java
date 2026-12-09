
class Solution {
    public List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites, int[][] queries) {

        HashMap<Integer, List<Integer>> graph = new HashMap<>();
        HashMap<Integer, Set<Integer>> map = new HashMap<>();
        List<Boolean> result = new ArrayList<>();

        constructGraph(prerequisites, graph, numCourses);

        for (int i = 0; i < numCourses; i++) {
            Set<Integer> dep = new HashSet<>();
            Set<Integer> visited = new HashSet<>();

            dfs(graph, i, dep, visited);

            map.put(i, dep);
        }

        for (int[] query : queries) {
            result.add(map.get(query[0]).contains(query[1]));
        }

        return result;
    }

    public void dfs(HashMap<Integer, List<Integer>> graph,
                    int src,
                    Set<Integer> dep,
                    Set<Integer> visited) {

        if (!visited.add(src))
            return;

        for (int neighbor : graph.get(src)) {
            dep.add(neighbor);
            dfs(graph, neighbor, dep, visited);
        }
    }

    public void constructGraph(int[][] prerequisites,
                              HashMap<Integer, List<Integer>> graph,
                              int numCourses) {

        for (int i = 0; i < numCourses; i++) {
            graph.put(i, new ArrayList<>());
        }

        for (int[] prerequisite : prerequisites) {
            graph.get(prerequisite[0]).add(prerequisite[1]);
        }
    }
}
