class Solution {
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {

        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> b-a);

        boolean[] visited = new boolean[profits.length];

        for(int i = 0; i < k; i++) {

            // Find all affordable projects
            for(int j = 0; j < profits.length; j++) {
                if(!visited[j] && capital[j] <= w) {
                    pq.offer(profits[j]);
                    visited[j] = true;
                }
            }

            // No affordable projects
            if(pq.isEmpty())
                break;

            // Take the highest profit
            w += pq.poll();
        }

        return w;
    }
}