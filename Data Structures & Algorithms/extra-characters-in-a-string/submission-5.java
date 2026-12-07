class Solution {
    public int minExtraChar(String s, String[] dictionary) {
        HashMap<String, Integer> memo = new HashMap<>(); 
        return backtrack(new StringBuilder(s), dictionary , memo);
    }
    public int backtrack(StringBuilder sb, String[] dict, HashMap<String, Integer> memo){
        if(!canNoMoreSplit(sb, dict))
            return sb.length();
        if(memo.containsKey(sb.toString()))
            return memo.get(sb.toString());
        int min = Integer.MAX_VALUE; 
        for(int i = 0; i < dict.length; i++){
            if(!sb.toString().contains(dict[i])){
                continue;
            }
            int index = sb.indexOf(dict[i]);
            StringBuilder oldSb = new StringBuilder(sb); 

            sb.delete(index, index + dict[i].length());
            
            min = Math.min(backtrack(sb, dict , memo) , min); 
            sb = oldSb; 
        }
        memo.put(sb.toString(), min);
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