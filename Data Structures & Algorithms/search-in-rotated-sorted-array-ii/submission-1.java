class Solution {
    public boolean search(int[] nums, int target) {
        int left = 0; 
        int right = nums.length -1;

        while(left <= right){
            int mid = left + (right - left) / 2; 
            if(mid == target)
                return true; 
            else if(left < target && mid > target ){
                right = mid - 1; 
            } 
            else{
                left = mid + 1; 
            } 
        }
        return false; 
    }

}