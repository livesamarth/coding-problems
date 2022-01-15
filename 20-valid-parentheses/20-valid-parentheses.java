class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        int size = s.length();
        
        for(int i = 0; i < size; i++) {
            char ch = s.charAt(i);
            if(ch == ')') {
                if(stack.isEmpty() || stack.peek() != '(')
                    return false;
                else 
                    stack.pop();
                    
            } else if(ch == ']') {
                if(stack.isEmpty() || stack.peek() != '[')
                    return false;
                else 
                    stack.pop();
                    
            } else if(ch == '}') {
                if(stack.isEmpty() || stack.peek() != '{')
                    return false;
                else 
                    stack.pop();        
            }
            else
                stack.push(ch);
        }
        
        return stack.isEmpty();
    }
}