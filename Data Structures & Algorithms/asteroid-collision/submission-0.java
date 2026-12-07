class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stack = new Stack();
        for(int i = 0; i < asteroids.length; i++){
            int asteroid = asteroids[i];
            boolean addAsteroid = true; 

            while(!stack.isEmpty() && (stack.peek() > 0 && asteroid < 0)){
                int peeked = stack.peek(); 

                if(peeked > Math.abs(asteroid)){
                    addAsteroid = false; 
                    break; 
                }
                else if(peeked == Math.abs(asteroid)) {
                    stack.pop();
                    addAsteroid = false; 
                    break;
                }else{
                    stack.pop();
                } 
            }
            if(addAsteroid){
                stack.push(asteroid);
            }
        } 
        int[] result = new int[stack.size()];
        int size = stack.size();
        for(int i = stack.size() - 1; i >= 0; i--) {
            result[i] = stack.pop();
        }
        return result;  
    }
}