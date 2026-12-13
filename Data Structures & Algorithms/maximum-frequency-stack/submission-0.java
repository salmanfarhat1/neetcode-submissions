class FreqStack {
    HashMap<Integer, Integer> freq; 
    Stack<Integer> stack; 
    Stack<Integer> stack2; 
    

    public FreqStack() {
        freq = new HashMap<>(); 
        stack = new Stack<>(); 
        stack2 = new Stack<>(); 
    }
    
    public void push(int val) {
        stack.push(val);
        freq.put(val, freq.getOrDefault(val, 0) + 1); 
    }
    
    public int pop() {
        int max = -1;
        for(Map.Entry<Integer, Integer> entry : freq.entrySet()){
            int element = entry.getKey(); 
            int freqVal = entry.getValue(); 
            if(freqVal > max){
                max = freqVal;
            }
        }

        while(!stack.isEmpty() && freq.get(stack.peek()) != max){
            stack2.push(stack.pop()); 
        } 
        int poped = stack.pop(); 
        freq.put(poped, freq.get(poped) - 1); 
        while(!stack2.isEmpty()){
            stack.push(stack2.pop()); 
        }
        return poped;
    }
}

/**
 * Your FreqStack object will be instantiated and called as such:
 * FreqStack obj = new FreqStack();
 * obj.push(val);
 * int param_2 = obj.pop();
 */