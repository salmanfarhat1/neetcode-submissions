class Solution {
    public boolean stoneGame(int[] piles) {
        int sum = 0; 

        for(int pile: piles){
            sum += pile;
        }

        int[][] memo = new int[piles.length][piles.length];
        for(int[] row : memo){
            Arrays.fill(row, -1);              // -1 = not computed yet
        }

        int scoreAlice = pickLeftOrRight(piles, 0, piles.length - 1, true, memo);

        return scoreAlice > ( sum/2 ); 
    }
    public int pickLeftOrRight( int[] piles, int left, int right, boolean turn, int[][] memo){
        if (left > right) return 0;            // no piles left, Alice gets nothing more

        if (memo[left][right] != -1) return memo[left][right];   // already computed

        int result;
        if(turn){
            int a = piles[left]  + pickLeftOrRight(piles, left + 1, right, !turn, memo);
            int b = piles[right] + pickLeftOrRight(piles, left, right - 1, !turn, memo);
            result = Math.max(a, b);
        }else{
            int a = pickLeftOrRight(piles, left + 1, right, !turn, memo);
            int b = pickLeftOrRight(piles, left, right - 1, !turn, memo);
            result = Math.min(a, b);
        }

        memo[left][right] = result;            // save before returning
        return result;
    }
    
}