
class Solution {
    public String reorganizeString(String s) {
        HashMap<Character, Integer> freq = new HashMap<>();

        for(int i = 0; i < s.length(); i++){
            freq.put(s.charAt(i), freq.getOrDefault(s.charAt(i), 0) + 1);
        }

        PriorityQueue<Character> pq = new PriorityQueue<>((a,b) -> {
            return freq.get(b) - freq.get(a);
        });

        for(char ch : freq.keySet()){
            pq.add(ch);
        }

        StringBuilder result = new StringBuilder();
        char prev = '.';

        while(!pq.isEmpty()){

            char curr = pq.poll();

            result.append(curr);

            // Update curr frequency
            freq.put(curr, freq.get(curr) - 1);

            if(freq.get(curr) == 0){
                freq.remove(curr);
            }

            // Reinsert previous character
            if(prev != '.' && freq.containsKey(prev)){
                pq.add(prev);
            }

            prev = curr;
        }

        return result.length() == s.length() ? result.toString() : "";
    }
}
