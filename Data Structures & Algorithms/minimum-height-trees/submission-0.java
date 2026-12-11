class Solution {
    
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        HashMap<Integer, List<Integer>> tree = new HashMap<>();
        constructGraph( tree, edges, n); 
        HashMap<Integer, Integer> heights = new HashMap<>(); 
        int min = Integer.MAX_VALUE;

        for(int i = 0; i < n ; i++){
            int result = calculateDepth(tree, i, -1 ); 
            min = (result < min) ? result : min; 
            heights.put( i , result);
        }   

        List<Integer> result = new ArrayList<>(); 
        for(Map.Entry<Integer, Integer> entry : heights.entrySet()){
            if(entry.getValue() == min){
                result.add(entry.getKey());
            }
        }
        return result;
    }
    public int calculateDepth(HashMap<Integer, List<Integer>> tree, int root, int parent){
        List<Integer> neigh = tree.get(root);
        if(neigh.size() == 1 && neigh.get(0) == parent)   // leaf: only neighbor is where we came from
            return 0; 
        int maxHeight = 0; 

        for(int i = 0; i < neigh.size() ; i++){
            if(neigh.get(i) == parent)                     // don't go back up
                continue;
            int result = 1 + calculateDepth(tree, neigh.get(i), root);
            maxHeight = Math.max(maxHeight , result); 
        } 

        return maxHeight;
    }
    public void constructGraph(HashMap<Integer, List<Integer>> tree, int[][] edges, int n){
        for(int i =0; i < n; i++){
            tree.put(i, new ArrayList<>()); 
        }
        for(int i = 0; i < edges.length; i++){
            int[] edge = edges[i]; 
            List<Integer> neigh1 = tree.get(edge[0]); 
            List<Integer> neigh2 = tree.get(edge[1]); 
            neigh1.add(edge[1]); 
            neigh2.add(edge[0]);
            tree.put(edge[0], neigh1); 
            tree.put(edge[1], neigh2);  
        }
    }
}