class Solution {
    class Node {
        String nodeName;
        HashMap<String, Double> neighbors;
        Node(String nodeName) {
            this.nodeName = nodeName;
            neighbors = new HashMap<>();
        }
    }

    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
        HashMap<String, Node> map = new HashMap<>();
        constructGraph(equations, values, map);

        double[] result = new double[queries.size()];
        for (int i = 0; i < queries.size(); i++) {
            String src = queries.get(i).get(0);
            String dst = queries.get(i).get(1);

            // unknown variable -> -1 (also covers "d"/"d")
            if (!map.containsKey(src) || !map.containsKey(dst)) {
                result[i] = -1.0;
            } else {
                result[i] = dfs(map, src, dst, new HashSet<>(), 1.0);
            }
        }
        return result;
    }

    public double dfs(HashMap<String, Node> map, String src, String dst,
                      HashSet<String> visited, double result) {
        if (src.equals(dst))
            return result;

        visited.add(src);
        Node node = map.get(src);

        for (Map.Entry<String, Double> entry : node.neighbors.entrySet()) {
            String nextNode = entry.getKey();
            if (visited.contains(nextNode))
                continue;

            double answer = dfs(map, nextNode, dst, visited, result * entry.getValue());
            if (answer != -1.0)
                return answer;
        }
        return -1.0;
    }

    public void constructGraph(List<List<String>> equations, double[] values, HashMap<String, Node> map) {
        for (int i = 0; i < equations.size(); i++) {
            String from = equations.get(i).get(0);
            String to = equations.get(i).get(1);

            map.putIfAbsent(from, new Node(from));
            map.putIfAbsent(to, new Node(to));

            map.get(from).neighbors.put(to, values[i]);
            map.get(to).neighbors.put(from, 1.0 / values[i]);
        }
    }
}