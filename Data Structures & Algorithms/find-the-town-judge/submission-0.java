class Solution {
    public int findJudge(int n, int[][] trust) {
        HashMap<Integer, List<Integer>> graph = new HashMap<>();
        HashMap<Integer, List<Integer>> inverseGraph = new HashMap<>();
        constructGraphAndItsInverse(graph, inverseGraph,  trust);

    }
    public void constructGraphAndItsInverse(HashMap<Integer, List<Integer>> graph, HashMap<Integer, List<Integer>> inverseGraph, int[][] trust){
        for(int[] item : trust){
            List<Integer> list1 = graph.getOrDefault(item[0]);
            List<Integer> list2 = inverseGraph.getOrDefault(item[1]);
            list1.add(item1);
        }
    }
}


/* Notes:

    1 -> 3 
    2 -> 3 
    4 -> 3
*/