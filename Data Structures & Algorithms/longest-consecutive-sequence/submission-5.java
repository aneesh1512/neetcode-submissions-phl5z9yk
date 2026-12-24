class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        Map<Integer, Integer> map = new HashMap<>();
        Set<Integer> occur = new HashSet<>();
        for(int i = 0; i < n; i++){
            map.putIfAbsent((nums[i]), 1);
        }
        // System.out.println(map);

        int ans = 0;
        for(Map.Entry<Integer, Integer> set: map.entrySet()){
            int val = set.getKey();
            if(!occur.contains(val)){
                int temp = 0;
                while(map.containsKey(val)){
                    occur.add(val);
                    val++;
                    temp++;
                }
                ans = Math.max(ans, temp);
            }
        }

        return ans;

    }
}
