class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        final String operators = "+/*-";
        
        for(int i = 0; i < tokens.length; i++) {
            if(!operators.contains(tokens[i])) {
                stack.push(Integer.valueOf(tokens[i]));
                continue;
            }
            
            int result = 0, operand2 = stack.pop(), operand1 = stack.pop();
            switch(tokens[i]) {
                case "+":
                    result = operand1 + operand2;
                    stack.push(result);
                    break;
                case "-":
                    result = operand1 - operand2;
                    stack.push(result);
                    break;
                case "*":
                    result = operand1 * operand2;
                    stack.push(result);
                    break;
                case "/":
                    result = operand1 / operand2;
                    stack.push(result);
                    break;
            }
        }
        
        return stack.pop();
    }
}