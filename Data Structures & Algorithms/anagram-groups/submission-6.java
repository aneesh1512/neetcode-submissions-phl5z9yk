class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        int n = strs.length;
        Map<String,List<String>> map = new HashMap<>();
        List<List<String>> ans = new ArrayList<>();

        for(int i = 0; i < n; i++){
            final String val = strs[i];
            String s = Arrays.stream(strs[i].split("")).sorted().collect(Collectors.joining());
            map.computeIfAbsent(s, (k) ->  {
                return new ArrayList<>();
                }).add(val);
        }

        for(Map.Entry<String,List<String>> set : map.entrySet()){
            ans.add(set.getValue());
        }

        return ans;
    }
}
