class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int ans[] = new int[k];

        int n = nums.length;
        Map<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < n; i++){
            map.computeIfPresent((nums[i]), (key,v) -> v+1);
            map.computeIfAbsent(nums[i], (key) -> 1);
        }

        Map<Integer, List<Integer>> treeMap = new TreeMap<>((a,b) -> b-a);
        for(Map.Entry<Integer, Integer> set: map.entrySet()){
            treeMap.computeIfAbsent((set.getValue()), (key) -> new ArrayList<>()).
            add(set.getKey());
        }
        System.out.println(treeMap);
        int i = 0;
        for(Map.Entry<Integer, List<Integer>> set: treeMap.entrySet()){
            for(Integer val : set.getValue()){
                if(i == k) break;
                ans[i] = val;
                i++;
            }
            if(i == k)
            break;
        }
        return ans;
    }
}
