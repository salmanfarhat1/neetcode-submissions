class Solution {
    public int combinationSum4(int[] nums, int target) {
        Arrays.sort(nums); 
         return backtrack(nums, target);

    }
    public int backtrack(int[] nums, int target ){
        if(target == 0){
            return 1;
        }
        if(target < 0){
            return 0; 
        } 
        int sum = 0; 
        for(int i = 0 ; i < nums.length; i++){
            if(target - nums[i] < 0)
                break; 
            sum += backtrack(nums, target - nums[i]); 
        }
        return sum; 
    } 
}


/*notes: 
{3 1 2} target = 4


*/ 