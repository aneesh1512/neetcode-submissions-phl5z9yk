class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        Set<Integer> set = new HashSet<>();
        for(int i = 0; i < n; i++){
            if(!set.contains(nums[i])){
                List<List<Integer>> sub = check(0-nums[i], nums,i);  
                if(sub.size() != 0){
                    ans.addAll(sub);
                    set.add(nums[i]);
                }
            }
        }
        System.out.print(ans);
    return ans;
    }

    private List<List<Integer>> check(int target, int[] nums, int index){
        int n = nums.length;
        int left = index+1;
        int right = n-1;
        List<List<Integer>> subans = new ArrayList<>();
         Set<Integer> set = new HashSet<>();

        while(left < right){

            if(nums[left] + nums[right] > target){
                right--;
                continue;
            }

            if(nums[left] + nums[right] < target){
                left++;
                continue;
            }

            if(nums[left] + nums[right] == target){
                if(!set.contains(nums[left]) ||
                        !set.contains(nums[right])){
                List<Integer> l = new ArrayList<>();
                l.add(nums[left]);
                l.add(nums[right]);
                l.add(nums[index]);
                set.add(nums[right]);
                set.add(nums[left]);
                subans.add(l);
                }

                left++;
                right--;
            }
        }

        return subans;
    }
}
