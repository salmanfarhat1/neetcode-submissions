class Solution {
    public boolean isAlienSorted(String[] words, String order) {
        for(int i = 0; i < words.length -1; i++){
            if(!lexicographical(words[i], words[i + 1], order))
                return false;
        }
        return true; 
    }
    public boolean lexicographical(String s1 , String s2, String order){
        int index1 = 0; 
        int index2 = 0;
        
        while(index1 < s1.length() || index2 < s2.length()){
            if(index1 == s1.length())
                return true; 
            if(index2 == s2.length())
                return false; 

            int indexCharS1 = findIndexOfCharInOrder(s1.charAt(index1) , order); 
            int indexCharS2 = findIndexOfCharInOrder(s2.charAt(index2) , order); 
            index1++; 
            index2++; 
            if(indexCharS1 == indexCharS2)
                continue; 
            else if(indexCharS1 > indexCharS2)
                return false; 
            else 
                return true;
            
        }

        return true; 
        
    } 
    public int findIndexOfCharInOrder(char c , String order){
        for(int i = 0; i < order.length(); i++){
            char curCh = order.charAt(i); 
            if(c == curCh)
                return i;
        }
        return -1;
    }
}