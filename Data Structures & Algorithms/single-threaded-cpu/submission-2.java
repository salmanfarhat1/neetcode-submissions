class Solution {
    public int[] getOrder(int[][] tasks) {

        HashMap<int[] , Integer> map = new HashMap<>(); 
        for(int i =0; i < tasks.length; i++){
            System.out.println(tasks[i][0] + " - " + tasks[i][1]);
            map.put(tasks[i], i); 
        }
        Arrays.sort( tasks, (a,b) -> {return a[0] - b[0];}); 

       
        PriorityQueue<int[]> pq  = new PriorityQueue<>(
            (a,b) -> {
                return a[1] - b[1]; 
        }); 


        int time = tasks[0][0];
        int index = 0; 
        int[] result = new int[tasks.length];
        int indexResult = 0; 
        while(indexResult < tasks.length){
            while(index < tasks.length && tasks[index][0] <= time) {                     
                pq.add(tasks[index]);
                index++; 
            }
            if (pq.isEmpty()) {
                time = tasks[index][0];
                continue;
            }
            if (!pq.isEmpty()) {
                int[] polledTask = pq.poll();

                result[indexResult] = map.get(polledTask);
                indexResult++;
                time += polledTask[1];
            }
            
        }
          
        return result; 
    }
}