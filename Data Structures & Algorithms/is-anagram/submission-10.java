class Solution {
    public boolean isAnagram(String s, String t) {
        int n = s.length();
        int m = t.length();
        if(n != m) return false;
        int[] occur = new int[26];

        for(int i = 0; i < n; i++){
            occur[s.charAt(i) - 97]++;
            occur[t.charAt(i) - 97]--;
        }
        return !Arrays.stream(occur).boxed().anyMatch(val -> val != 0);
    }
}
