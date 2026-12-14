class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        int remainingCap = capacity;
        HashMap<Integer, Integer> map = new HashMap<>();

        Arrays.sort(trips, (a,b) -> Integer.compare(a[1], b[1]));

        for(int i = 0; i < trips.length; i++) {
            int free = 0;

            for(int k = 0; k <= trips[i][1]; k++) {
                free += map.getOrDefault(k, 0);
                map.remove(k);
            }

            remainingCap += free;

            int people = trips[i][0];

            remainingCap -= people;

            if(remainingCap < 0)
                return false;

            map.put(trips[i][2],
                map.getOrDefault(trips[i][2], 0) + people);
        }

        return true;
    }
}