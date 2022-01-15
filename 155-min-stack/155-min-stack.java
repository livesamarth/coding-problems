class MinStack {
    // ArrayList<Integer> list;
    // Stack<Integer> stack;
    // int top;
    Stack<Integer> mainStack;
    Stack<Integer> minStack;

    public MinStack() {
        // list = new ArrayList<>();
        // top = -1;
        // stack = new Stack<>();
        mainStack = new Stack<>();
        minStack = new Stack<>();
    }
    
    public void push(int val) {
        mainStack.push(val);
        if(!minStack.isEmpty() && minStack.peek() < val)
            minStack.push(minStack.peek());
        else
            minStack.push(val);
    }
    
    public void pop() {
        minStack.pop();
        mainStack.pop();
    }
    
    public int top() {
        return mainStack.peek();
    }
    
    public int getMin() {
        return minStack.peek();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(val);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */