class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        PriorityQueue<Integer> pq = new PriorityQueue<>( (a,b) -> {
            int left = Math.abs(a - x);
            int right = Math.abs(b - x); 
            if(left == right)
                return a - b;
            return left - right;

        }); 

        for(int i = 0; i < arr.length; i++){
            pq.add(arr[i]); 
        }
        List<Integer> list = new ArrayList<>(); 
        int i = 0;
        while(i < k){
            i++; 
            list.add(pq.poll()); 
        }
        Collections.sort(list);
        return list;
    }
}