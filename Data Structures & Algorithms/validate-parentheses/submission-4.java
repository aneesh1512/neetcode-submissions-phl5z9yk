class Solution {
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        int n = s.length();

        for(int i = 0; i < n; i++){
            if(s.charAt(i) == '(' || s.charAt(i) == '{' || s.charAt(i) == '['){
                stack.push(s.charAt(i));
            }else{
                if(stack.isEmpty()) return false;
                Character ch = stack.pop();
                if( !(
                    (s.charAt(i) == ')' && ch == '(') ||
                    (s.charAt(i) == ']' && ch == '[') ||
                    (s.charAt(i) == '}' && ch == '{'))   
                    ){
                        return false;
                    }
            }            
        }

        return stack.isEmpty()? true: false;
    }
}
