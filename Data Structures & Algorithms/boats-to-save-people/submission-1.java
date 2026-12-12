class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);

        int counter = 0;
        int left = 0;
        int right = people.length - 1;

        while (left <= right) {

            if (people[right] + people[left] > limit) {
                right--;
                counter++;
            } else {
                int remaining = right - left + 1;

                counter += remaining / 2;

                if (remaining % 2 != 0) {
                    counter++;
                }

                break;
            }
        }

        return counter;
    }
}