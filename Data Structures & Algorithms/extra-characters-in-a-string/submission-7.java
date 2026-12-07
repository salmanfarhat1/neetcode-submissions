class Solution {
    public int minExtraChar(String s, String[] dictionary) {
        HashSet<String> dict = new HashSet<>(Arrays.asList(dictionary));
        int[] memo = new int[s.length()];

        Arrays.fill(memo, -1);

        return backtrack(0, s, dict, memo);
    }

    public int backtrack(int index, String s, HashSet<String> dict, int[] memo) {

        if (index == s.length())
            return 0;

        if (memo[index] != -1)
            return memo[index];

        // Option 1: Current character is extra
        int min = 1 + backtrack(index + 1, s, dict, memo);

        // Option 2: Match a dictionary word starting here
        for (String word : dict) {

            if (s.startsWith(word, index)) {
                min = Math.min(min,
                    backtrack(index + word.length(), s, dict, memo));
            }
        }

        memo[index] = min;
        return min;
    }
}