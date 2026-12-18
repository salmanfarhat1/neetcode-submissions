class Solution {
    public int splitArray(int[] nums, int k) {
        int minSum = 1; 
        int maxSum = 0; 
        for(int num: nums)
            maxSum += num;
        
        boolean found = false; 
        // while(!found){
        //     int curK = k;
        //     int index = 0; 
            
        //     if(foundOne(nums, k, minSum))
        //         return minSum;
            
        //     minSum++;

        // }
        while(minSum <= maxSum ){
            int mid = minSum + (maxSum - minSum)/2 ;
            if(foundOne(nums, k, mid) == false ){
                minSum = mid + 1; 
            }
            else{
                maxSum = mid - 1;
            }
        }
        return minSum;
    } 
    public boolean foundOne(int[] nums, int k, int minSum){
        boolean found = false; 
        int curK = k;
        int index = 0; 

        while(curK > 0){
            int curSum = 0; 
            while(index < nums.length && curSum + nums[index] <= minSum){
                curSum += nums[index];
                if(index == nums.length - 1 )
                    return true;  
                index++;
            }
            curK--; 
        }
        return false;
    }
}