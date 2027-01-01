class MinStack {

    LinkedList<Integer> min;
    LinkedList<Integer> stack;

    public MinStack() {
        min = new LinkedList<>();
        stack = new LinkedList<>();
    }
    
    public void push(int val) {
        stack.push(val);
        if(min.isEmpty() || min.peek() >= val){
            min.push(val);
        }
    }
    
    public void pop() {
        int val = stack.pop();
        if(min.peek() == val){
            min.pop();
        }
    }
    
    public int top() {
        return stack.peek();
    }
    
    public int getMin() {
        return min.peek();
    }
}
