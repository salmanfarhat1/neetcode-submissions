class Solution {
    List<List<Integer>> result = new ArrayList<>();
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        Arrays.sort(nums); 
        
        backtrack(nums, 0, new ArrayList<>(), target); 
        return result; 
    }
    public void backtrack(int[] nums, int index, List<Integer> path, int target){
        if(target == 0){
            result.add(new ArrayList<>(path)); 
            return;
        }
        for(int i = index; i < nums.length; i++){
            if(target < nums[i])
                break;
            path.add(nums[i]);
            backtrack(nums, i , path, target - nums[i] );
            path.remove(path.size() - 1 );
        }
    }   
}
