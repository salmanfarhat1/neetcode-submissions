class StockSpanner {
    Stack<Integer>  s1;
    Stack<Integer>  s2;
    public StockSpanner() {
        s1 = new Stack<>();
        s2 = new Stack<>();
    }
    
    public int next(int price) {
        while(!s1.isEmpty()){
            int peeked = s1.peek(); 
            if(price < peeked)
                break; 
            s2.push(s1.pop()); 
        }
        int count = s2.size() + 1; 
        while(!s2.isEmpty()){
            s1.push(s2.pop()); 
        }
        s1.push(price);
        return count;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 stack 1 [ 100 , 50 , 60, 70]
 stack 2 [ ] 
 */