class Solution {
    public String reorganizeString(String s) {
        HashMap<Character, Integer> freq = new HashMap<>(); 
        for(int i = 0; i < s.length(); i++){
            freq.put(s.charAt(i) , freq.getOrDefault(s.charAt(i), 0) + 1); 
        }
        PriorityQueue<Character> pq = new PriorityQueue<>( (a,b) -> {
            return freq.get(b) - freq.get(a);
        } );

      
        String result = "";
        char prev = '.';
        for(int i =0; i < s.length(); i++){
            if(!populatePQ(pq, freq, prev ))
                return "";
            prev = pq.poll(); 
            
            int val = freq.get(prev);
            if(val == 1)
                freq.remove(prev);
            else 
                freq.put(prev, val - 1); 

            result += prev; 
            
        }
        return result;


    }
    public boolean populatePQ(PriorityQueue<Character> pq ,
                     HashMap<Character, Integer> freq, char prev){
        pq.clear(); 
        for(Map.Entry<Character, Integer> entry: freq.entrySet()){
            if(prev != entry.getKey())
                pq.add(entry.getKey());
        }
        return !pq.isEmpty();
    }

 
}

/* Notes: 

    axyy 
    a -> 1 
    x -> 1 
    y -> 2
    yaxy


    a 1
    b 2 
    c 1
    d 3

    dcd



*/