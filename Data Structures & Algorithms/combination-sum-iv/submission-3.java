class Solution {
    public int combinationSum4(int[] nums, int target) {
        Arrays.sort(nums); 
        int[] dp = new int[target + 1];
        Arrays.fill(dp, -1);
        
        return backtrack(nums, target, dp);

    }
    public int backtrack(int[] nums, int target, int[] dp){
        if(target == 0){
            return 1;
        }
        if(target < 0){
            return 0; 
        } 
        if(dp[target] != -1)
            return dp [target];
        int sum = 0; 
        for(int i = 0 ; i < nums.length; i++){
            if(target - nums[i] < 0)
                continue; 
            sum += backtrack(nums, target - nums[i], dp); 
        }
        dp[target] = sum;
        return sum; 
    } 
}


/*notes: 
{3 1 2} target = 4


dp[remaining target] = number of combination 



*/ 