class Solution {
    public int[] twoSum(int[] nums, int target) {
        int ans[] = new int[2];
        int n = nums.length;
        for(int i = 0; i < n-1; i++){
            int remin =  target - nums[i];
            for(int j = i+1; j < n; j++){
                if(remin == nums[j]){
                    return new int[]{i,j};
                }
            }
        }
        return null;
    }
}
