class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        
        ArrayDeque<Pair<Integer, Integer>> stack = new ArrayDeque<>();
        int n = temperatures.length;
        int ans[] = new int[n];

        stack.push(new Pair(temperatures[n-1], n-1));
        ans[n-1] = 0;

        for(int i = n-2; i >= 0; i--){
            // System.out.println(stack);
            int current = temperatures[i];
            if(stack.peek().value > current){
                ans[i] = stack.peek().index - i;
                stack.push(new Pair(current, i)); 
            }else{
                while(stack.peek().value  <= current){
                    stack.pop();
                    if(stack.isEmpty()) break;
                }
                if(stack.isEmpty()){
                    ans[i] = 0;
                }else{
                    ans[i] = stack.peek().index - i;
                }
                stack.push(new Pair(current, i));
            }
        }

        return ans;

    }

    private class Pair<K,V>{
        int value;
        int index;
        Pair(int v1, int v2){
            value = v1;
            index = v2;
        }
    }
}
