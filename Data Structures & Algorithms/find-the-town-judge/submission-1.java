class Solution {
    public int findJudge(int n, int[][] trust) {
        HashMap<Integer, List<Integer>> graph = new HashMap<>();
        HashMap<Integer, List<Integer>> inverseGraph = new HashMap<>();
        constructGraphAndItsInverse(graph, inverseGraph,  trust);
        for(int i = 1; i <= n; i++){
            if(isTrustedByEveryOne(inverseGraph, i, n) && trustNoOne (graph , i ) )
                return i; 
            
        }
        return -1; 
    }

    public boolean isTrustedByEveryOne(HashMap<Integer, List<Integer>> graph ,  int person, int n){
        return graph.getOrDefault( person, new ArrayList<>()).size() == n - 1 ; 
    }

    public boolean trustNoOne(HashMap<Integer, List<Integer>> graph ,  int person){
        return graph.getOrDefault( person, new ArrayList<>()).size() == 0; 
    }

    public void constructGraphAndItsInverse(HashMap<Integer, List<Integer>> graph, HashMap<Integer, List<Integer>> inverseGraph, int[][] trust){
        for(int[] item : trust){
            List<Integer> list1 = graph.getOrDefault(item[0], new ArrayList<>());
            List<Integer> list2 = inverseGraph.getOrDefault(item[1], new ArrayList<>());
            list1.add(item[1]);
            list2.add(item[0]);
            graph.put(item[0], list1);
            inverseGraph.put(item[1], list2);
        }
    }
}


/* Notes:

    1 -> 3 
    2 -> 3 
    4 -> 3
*/