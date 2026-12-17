class Solution {
    int min = Integer.MAX_VALUE;

    public int shipWithinDays(int[] weights, int days) {
        backtrack(weights, days, 0, new ArrayList<>());
        return min;
    }

    public void backtrack(int[] weights, int days, int index, List<Integer> path) {
        if (days == 0) {
            if (index != weights.length)
                return;

            int max = 0;
            for (int i = 0; i < path.size(); i++)
                max = Math.max(path.get(i), max);

            min = Math.min(max, min);
            return;
        }

        int sum = 0;
        for (int i = index; i < weights.length - days + 1; i++) {
            sum += weights[i];
            path.add(sum);
            backtrack(weights, days - 1, i + 1, path);
            path.remove(path.size() - 1);
        }
    }
}