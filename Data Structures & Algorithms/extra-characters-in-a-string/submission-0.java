class Solution {
    public int minExtraChar(String s, String[] dictionary) {
        return backtrack(s, dictionary, 0);
    }

    public int backtrack(String s, String[] dictionary, int index) {

        if (index == s.length()) {
            return 0;
        }

        // Choice 1: Current character is extra
        int min = 1 + backtrack(s, dictionary, index + 1);

        // Choice 2: Try matching dictionary words
        for (String word : dictionary) {

            if (s.startsWith(word, index)) {

                min = Math.min(min,
                    backtrack(s, dictionary, index + word.length()));
            }
        }

        return min;
    }
}