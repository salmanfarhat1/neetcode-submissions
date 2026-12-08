class Solution {
    public boolean stoneGame(int[] piles) {
        int sum = 0; 

        for(int pile: piles){
            sum += pile;
        }
        int scoreAlice = pickLeftOrRight(piles, 0, piles.length - 1, true);
        return scoreAlice > ( sum/2 ); 
    }
    public int pickLeftOrRight( int[] piles, int left, int right, boolean turn){
        if (left > right) return 0;            // no piles left, Alice gets nothing more

        if(turn){
            int a = piles[left]  + pickLeftOrRight(piles, left + 1, right, !turn);
            int b = piles[right] + pickLeftOrRight(piles, left, right - 1, !turn);
            return Math.max(a, b);
        }else{
            int a = pickLeftOrRight(piles, left + 1, right, !turn);
            int b = pickLeftOrRight(piles, left, right - 1, !turn);
            return Math.min(a, b);
        }
    }
}