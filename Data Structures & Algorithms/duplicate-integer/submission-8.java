class Solution {
    public boolean hasDuplicate(int[] nums) {
        // Set<Integer> set = Arrays.stream(nums).mapToObj().collect(Collectors.toSet());
        Set<Integer> set = Arrays.stream(nums).boxed().collect(Collectors.toSet());
        return set.size() != nums.length;
    }
}