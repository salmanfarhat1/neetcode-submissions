class Solution {
    public int stoneGameII(int[] piles) {
        int n = piles.length;

        int[][][] memo = new int[n][n + 1][2];
        for(int[][] a : memo){
            for(int[] row : a){
                Arrays.fill(row, -1);          // -1 = not computed yet
            }
        }

        return pickPiles(piles, 0, 1, true, memo);
    }
    public int pickPiles( int[] piles, int left, int M, boolean turn, int[][][] memo){
        if (left >= piles.length) return 0;    // no piles left, Alice gets nothing more

        int t = turn ? 1 : 0;
        if (memo[left][M][t] != -1) return memo[left][M][t];   // already computed

        int result;
        if(turn){
            result = Integer.MIN_VALUE;
            int taken = 0;
            for(int X = 1; X <= 2 * M && left + X - 1 < piles.length; X++){
                taken += piles[left + X - 1];
                int a = taken + pickPiles(piles, left + X, Math.max(M, X), !turn, memo);
                result = Math.max(result, a);
            }
        }else{
            result = Integer.MAX_VALUE;
            for(int X = 1; X <= 2 * M && left + X - 1 < piles.length; X++){
                int a = pickPiles(piles, left + X, Math.max(M, X), !turn, memo);
                result = Math.min(result, a);
            }
        }

        memo[left][M][t] = result;             // save before returning
        return result;
    }
}