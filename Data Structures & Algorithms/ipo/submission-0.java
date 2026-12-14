class Solution {
    int max = -1;
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
         backtrack(k, w, profits, capital, new boolean[profits.length] ); 
         return max;
    }
    public void backtrack(int k, int w, int[] profits, int[] capital , boolean[] visited){
        if( k <= 0){
            max = Math.max(max, w);
            return;
        }
        for(int i = 0; i < capital.length ; i++){
            if(w < capital[i] || visited[i])
                continue;
            visited[i] = true; 
            backtrack(k - 1, w + profits[i], profits, capital, visited );
            visited[i] = false;    
        }

    }
}


/* Notes:
    w = 0 
    w = 1 

    w = 3 || 4

    3 + 4  || 4 + 4 


    max

    -> backtracking 
    stop at most when iteration == k
     


*/