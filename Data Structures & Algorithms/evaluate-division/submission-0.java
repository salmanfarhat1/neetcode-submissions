class Solution {
    class Node{
        String nodeName; 
        HashMap<String, Double> neighbors;
        Node(String nodeName){
            this.nodeName = nodeName;  
            neighbors = new HashMap<>();
        }  
        
    } 
    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
        HashMap<String, Node> map = new HashMap<>(); 
        constructGraph(equations, values, map);
        printGraph(map);
        double[] result = new double[queries.size()];
        for(int i = 0; i < queries.size(); i++){
            List<String> query = queries.get(i); 
            result[i] = dfs(map, query.get(0), query.get(1), new HashSet<>()); 
        } 
        
        return new double[1];
    }
    public double dfs(HashMap<String, Node> map,
                  String src,
                  String dst,
                  HashSet<String> visited,
                  double result) {

        if (src.equals(dst))
            return result;

        if (visited.contains(src))
            return -1;

        visited.add(src);

        Node node = map.get(src);

        for (Map.Entry<String, Double> entry : node.neighbors.entrySet()) {

            String nextNode = entry.getKey();
            double value = entry.getValue();

            double answer = dfs(
                map,
                nextNode,
                dst,
                visited,
                result * value
            );

            if (answer != -1)
                return answer;
        }

        return -1;
    }

    public void constructGraph(List<List<String>> equations, double[] values, HashMap<String, Node> map){

        for(int i = 0; i < equations.size(); i++){
            List<String> equation = equations.get(i); 
            if(!map.containsKey(equation.get(0))){
                Node node = new Node(equation.get(0)); 
                map.put(equation.get(0), node);
            }
            if(!map.containsKey(equation.get(1))){
                Node node = new Node(equation.get(1)); 
                map.put(equation.get(1), node);
            }
   
            Node node = map.get(equation.get(0));
            node.neighbors.put(equation.get(1) , values[i] );  
            node = map.get(equation.get(1));
            node.neighbors.put(equation.get(0) , 1/values[i] ); 
        }
    }
    public void printGraph(HashMap<String, Node> map) {
        for (String key : map.keySet()) {
            Node node = map.get(key);

            System.out.print(node.nodeName + " -> ");

            for (String neighbor : node.neighbors.keySet()) {
                System.out.print(
                    neighbor + " (" + node.neighbors.get(neighbor) + ") "
                );
            }
            System.out.println();
        }
    }
}

/*Notes:



*/ 