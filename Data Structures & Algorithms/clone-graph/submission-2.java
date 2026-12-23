/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
        if(node == null )
            return null;
        HashMap<Node, Node> map = new HashMap<>();
        HashMap<Integer, Node> nodesOriginal = new HashMap<>();

        Set<Integer> visited = new HashSet<>();
        createNodes(map, nodesOriginal,  node, visited);

        int size = map.size();

        for(int i = 0; i < size; i++){
            
            Node originalNode = nodesOriginal.get(i + 1);

            // System.out.println(originalNode.val + " it does exist " + originalNode.neighbors.size() );
            for(int j = 0; j < originalNode.neighbors.size(); j++ ){
                int neighborId = originalNode.neighbors.get(j).val;
                Node neigh = map.get(nodesOriginal.get(neighborId));
                map.get(originalNode).neighbors.add(neigh); 
            }
        }


        return map.get(node);
    }

    public void createNodes(HashMap<Node, Node> map ,HashMap<Integer, 
                Node> nodesOriginal  , Node node, Set<Integer> visited){
        if(node == null) 
            return;
        if(visited.contains(node.val))
            return;

        visited.add(node.val);
        Node newNode = new Node(node.val);
        map.put(node, newNode);
        nodesOriginal.put(node.val, node);

        for(int i = 0; i < node.neighbors.size(); i++ ){
            createNodes( map, nodesOriginal , node.neighbors.get(i),  visited);
        }
    }
}