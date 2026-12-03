class Solution {
    public int openLock(String[] deadends, String target) {
        HashSet<String> visited = new HashSet<>();
        HashSet<String> dead = new HashSet<>(Arrays.asList(deadends));
        LinkedList<String> queue = new LinkedList<>(); 
        if (dead.contains("0000")) return -1;
        queue.add("0000");
        visited.add("0000");
        int iterations = 0;
        while(!queue.isEmpty()){
            int size = queue.size();
            
            for(int k = 0 ; k < size; k++){
                String cur = queue.poll();
                if(cur.equals(target))
                    return iterations; 

                

                List<String> neighbors = getNeighbors(cur); 
                for(int i =0 ;i < neighbors.size(); i++){
                    if(dead.contains(neighbors.get(i)))
                        continue;
                    if(visited.contains(neighbors.get(i)))
                        continue; 
                    visited.add(neighbors.get(i));
                    queue.add(neighbors.get(i));
                }
            }
            iterations++; 
        }
        return -1; 
    }

    public List<String> getNeighbors(String cur) {
        List<String> neighbors = new ArrayList<>();
        StringBuilder sb = new StringBuilder(cur);

        for (int i = 0; i < 4; i++) {
            char c = sb.charAt(i);
            int num = c - '0';

            int num1 = Math.floorMod(num + 1, 10);
            int num2 = Math.floorMod(num - 1, 10);

            sb.setCharAt(i, (char) (num1 + '0'));
            neighbors.add(sb.toString());

            sb.setCharAt(i, (char) (num2 + '0'));
            neighbors.add(sb.toString());

            sb.setCharAt(i, c);
        }

        return neighbors;
    }
}