class Solution {
    public int splitArray(int[] nums, int k) {
        int minSum = 1; 
        
        boolean found = false; 
        while(!found){
            int curK = k;
            int index = 0; 
            while(curK > 0){
                int curSum = 0; 
                while(index < nums.length && curSum + nums[index] <= minSum){
                    curSum += nums[index];
                    if(index == nums.length - 1 )
                        return minSum;  
                    index++; 

                }
                curK--; 
            }
            
            minSum++;

        }
        return -1;
    }   
}