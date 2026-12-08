class Solution {
    public String stoneGameIII(int[] stoneValue) {
        int sum = 0;
        for(int v : stoneValue){
            sum += v;
        }

        Integer[][] memo = new Integer[stoneValue.length][2];   // null = not computed yet

        int scoreAlice = pickStones(stoneValue, 0, true, memo);
        int scoreBob = sum - scoreAlice;

        if(scoreAlice > scoreBob) return "Alice";
        if(scoreAlice < scoreBob) return "Bob";
        return "Tie";
    }
    public int pickStones( int[] stoneValue, int left, boolean turn, Integer[][] memo){
        if (left >= stoneValue.length) return 0;    // no stones left, Alice gets nothing more

        int t = turn ? 1 : 0;
        if (memo[left][t] != null) return memo[left][t];   // already computed

        int result;
        if(turn){
            result = Integer.MIN_VALUE;
            int taken = 0;
            for(int X = 1; X <= 3 && left + X - 1 < stoneValue.length; X++){
                taken += stoneValue[left + X - 1];
                int a = taken + pickStones(stoneValue, left + X, !turn, memo);
                result = Math.max(result, a);
            }
        }else{
            result = Integer.MAX_VALUE;
            for(int X = 1; X <= 3 && left + X - 1 < stoneValue.length; X++){
                int a = pickStones(stoneValue, left + X, !turn, memo);
                result = Math.min(result, a);
            }
        }

        memo[left][t] = result;              // save before returning
        return result;
    }
}