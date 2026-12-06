class Solution {
    public int minExtraChar(String s, String[] dictionary) {

        int[] dp = new int[s.length() + 1];

        Arrays.fill(dp, -1);

        return backtrack(s, dictionary, 0, dp);
    }

    public int backtrack(String s, String[] dictionary,
                         int index, int[] dp) {

        if (index == s.length()) {
            return 0;
        }

        if (dp[index] != -1) {
            return dp[index];
        }

        // Treat current character as extra
        int min = 1 + backtrack(s, dictionary, index + 1, dp);

        // Try dictionary words
        for (String word : dictionary) {

            if (s.startsWith(word, index)) {

                min = Math.min(min,
                    backtrack(s, dictionary,
                              index + word.length(), dp));
            }
        }

        dp[index] = min;

        return min;
    }
}