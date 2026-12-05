class Solution {
    public int minExtraChar(String s, String[] dictionary) {
        return backtrack(new StringBuilder(s), dictionary);
    }
    public int backtrack(StringBuilder sb, String[] dictionary){
        if(!subInDictionary(sb, dictionary)){
            return sb.length();
        }
        
    } 
}

/* notes:
    neetcodde
    neet ? .... 
    code ..... 
    neetcode .... 

    neet 
    StringBuilder sb = neetcodes
    neet x 
    codes
    code yes 
    s x size ... 
*/