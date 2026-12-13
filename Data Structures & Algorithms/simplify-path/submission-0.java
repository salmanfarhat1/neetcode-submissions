class Solution {
    public String simplifyPath(String path) {
        String[] strs = path.split("/"); 
        Stack<String> stack = new Stack<>();

        for(int i =0; i < strs.length; i++ ){
            System.out.println(strs[i]);
            if(strs[i].equals("") || strs[i].equals('.'))
                continue; 
            else if(strs[i].equals("..")){
                if(stack.isEmpty())
                    continue; 
                else
                    stack.pop(); 
            } 
            else{
                stack.push(strs[i]);  
            } 
        }
        String s = "";
        while(!stack.isEmpty()){
            s =  stack.pop()+ '/'  + s ; 
        }
        if(s.equals(""))
            return "/";
        return "/" + s.substring(0, s.length() - 1);
    }
}