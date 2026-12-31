class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        
        Deque<Integer> stack = new ArrayDeque<>();
        int n = temperatures.length;
        int ans[] = new int[n];
        for(int i = 0; i < n; i++){
            int val =  temperatures[i];
            for(int j = i+1; j < n; j++){
                if(val < temperatures[j]){
                    ans[i] = j-i;
                    break;
                }
            }
        }

        return ans;

    }
}
