
class Solution {
    public String longestDiverseString(int a, int b, int c) {

        HashMap<Character, Integer> map = new HashMap<>();
        map.put('a', a);
        map.put('b', b);
        map.put('c', c);

        PriorityQueue<Character> pq = new PriorityQueue<>((x,y) -> {
            return map.get(y) - map.get(x);
        });

        if(a > 0) pq.add('a');
        if(b > 0) pq.add('b');
        if(c > 0) pq.add('c');

        StringBuilder result = new StringBuilder();
        char prev = '.';

        while(!pq.isEmpty()) {

            char cur = pq.poll();

            // Cannot use cur if the last two are identical
            int len = result.length();

            if(len >= 2 &&
               result.charAt(len - 1) == cur &&
               result.charAt(len - 2) == cur) {

                if(pq.isEmpty())
                    break;

                char next = pq.poll();

                result.append(next);
                map.put(next, map.get(next) - 1);

                if(map.get(next) > 0)
                    pq.add(next);

                pq.add(cur);
            }
            else {
                result.append(cur);
                map.put(cur, map.get(cur) - 1);

                if(map.get(cur) > 0)
                    pq.add(cur);
            }
        }

        return result.toString();
    }
}
