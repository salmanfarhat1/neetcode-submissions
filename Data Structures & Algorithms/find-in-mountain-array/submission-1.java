class Solution {
    public int findInMountainArray(int target, MountainArray mountainArr) {

        int left = 0;
        int right = mountainArr.length() - 1;

        // 1. Find peak
        while (left < right) {
            int mid = left + (right - left) / 2;

            if (mountainArr.get(mid) < mountainArr.get(mid + 1))
                left = mid + 1;
            else
                right = mid;
        }

        int peak = left;

        // 2. Binary search ascending side
        left = 0;
        right = peak;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            int val = mountainArr.get(mid);

            if (val == target)
                return mid;
            else if (val < target)
                left = mid + 1;
            else
                right = mid - 1;
        }

        // 3. Binary search descending side
        left = peak + 1;
        right = mountainArr.length() - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            int val = mountainArr.get(mid);

            if (val == target)
                return mid;
            else if (val > target)
                left = mid + 1;
            else
                right = mid - 1;
        }

        return -1;
    }
}