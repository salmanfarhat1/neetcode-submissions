class Solution {
    List<List<Integer>> result = new ArrayList<>();
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates); 
        backtrack(candidates, 0, new ArrayList<>(), target); 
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
            if(i > index && nums[i] == nums[i-1])
                continue;
            
            path.add(nums[i]);
            backtrack(nums, i + 1 , path, target - nums[i] );
            path.remove(path.size() - 1 );
        }
    }   
}
