class Solution {
    public boolean isValid(String s) {
        Deque<Character> stack = new LinkedList<>();
        int n = s.length();
        for(int i = 0; i < n; i++){
            if(stack.isEmpty()){
                stack.push(s.charAt(i));
            }else{
                char ch = s.charAt(i);
                if(ch == '(' || ch == '{' || ch == '['){
                    stack.push(ch);
                }else{
                    char ch1 = stack.pop();
                    if(ch1 == '(' || ch1 == '{' || ch1 == '['){
                        if(ch1 == '(' && ch != ')') return false;
                        if(ch1 == '{' && ch != '}') return false;
                        if(ch1 == '[' && ch != ']') return false;
                    }else{
                        return false;
                    }

                }
            }
        }
        return stack.isEmpty();
    }
}
