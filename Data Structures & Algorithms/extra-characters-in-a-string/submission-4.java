class Solution {
    public int minExtraChar(String s, String[] dictionary) {
        return backtrack(new StringBuilder(s), dictionary);
    }
    public int backtrack(StringBuilder sb, String[] dict){
        if(!canNoMoreSplit(sb, dict))
            return sb.length();
        int min = Integer.MAX_VALUE; 
        for(int i = 0; i < dict.length; i++){
            if(!sb.toString().contains(dict[i])){
                continue;
            }
            int index = sb.indexOf(dict[i]);
            StringBuilder oldSb = new StringBuilder(sb); 

            sb.delete(index, index + dict[i].length());
            
            min = Math.min(backtrack(sb, dict) , min); 
            sb = oldSb; 
        }
        return min;
    }
    public boolean canNoMoreSplit(StringBuilder sb, String[] dict){
        for(int i = 0; i < dict.length; i++){
            if(sb.toString().contains(dict[i]))
                return true; 
        } 
        return false; 
    }

}