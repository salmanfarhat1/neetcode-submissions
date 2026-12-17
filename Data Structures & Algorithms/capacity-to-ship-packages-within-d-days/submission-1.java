class Solution {
    public int shipWithinDays(int[] weights, int days) {

        int left = 0;
        int right = 0;

        for (int w : weights) {
            left = Math.max(left, w);
            right += w;
        }

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (canShip(weights, days, mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }

    public boolean canShip(int[] weights, int days, int capacity) {
        int count = 1;
        int sum = 0;

        for (int w : weights) {
            sum += w;

            if (sum > capacity) {
                count++;
                sum = w;
            }
        }

        return count <= days;
    }
}