class Solution {
    public boolean stoneGame(int[] piles) {
        int sum = 0; 

        for(int pile: piles){
            sum += pile;
        }
        int scoreAlice = pickLeftOrRight(piles, 0, piles.length - 1, 0,  true);
        return scoreAlice > ( sum/2 ); 
    }
   public int pickLeftOrRight(int[] piles, int left, int right, int sumAlice, boolean turn) {
        if (left > right) return sumAlice;   // game over: the parameter IS the answer

        if (turn) {
            int a = pickLeftOrRight(piles, left + 1, right, sumAlice + piles[left],  !turn);
            int b = pickLeftOrRight(piles, left, right - 1, sumAlice + piles[right], !turn);
            return Math.max(a, b);
        } else {
            int a = pickLeftOrRight(piles, left + 1, right, sumAlice, !turn);
            int b = pickLeftOrRight(piles, left, right - 1, sumAlice, !turn);
            return Math.min(a, b);
        }
    }
}