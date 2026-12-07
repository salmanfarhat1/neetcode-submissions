class Solution {
    public void rotate(int[] nums, int k) {
        int lastIndex = nums.length - 1; 
        for(int i = 0; i < k ; i++){
            int last = nums[lastIndex]; 
            for(int j = lastIndex - 1; j >= 0; j-- ){
                nums[j + 1] = nums[j]; 
            }
            nums[0] = last; 

        } 
    }
}
/* Notes:

    1- k * n 
    - take last save it
    - move all numbers but 1 to the right

    2- create result 
    - fill from 0 to k from index length - k -1 until length
    - fill from index  k + 1 -- until the end

    n space 
    Math.max(n, k)  time cimplexity

    3-  

*/