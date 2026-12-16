class Solution {
    public boolean isAnagram(String s, String t) {
        int n = s.length();
        int m = t.length();

        if(n != m) return false;

        Map<Character, Integer> sfreq = new HashMap<>();
        Map<Character, Integer> tfreq = new HashMap<>();
        for(int i = 0; i < n; i++){
            sfreq.computeIfPresent(s.charAt(i), (k,v) -> v+1);
            sfreq.computeIfAbsent(s.charAt(i), (k) -> 1);
            
            tfreq.computeIfPresent(t.charAt(i), (k,v) -> v-1);
            tfreq.computeIfAbsent(t.charAt(i), (k) -> -1);
            
        }

        for(Map.Entry<Character, Integer> entrySet: sfreq.entrySet()){
            Character key = entrySet.getKey();
            Integer value = entrySet.getValue();
            if(!tfreq.containsKey(key)) return false;

            if(tfreq.get(key) + value != 0) return false;
        }

        return true;
    }
}
