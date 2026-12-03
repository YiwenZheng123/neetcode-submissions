class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        for (String s : tokens){
            if("+".equals(s)){
                stack.push(stack.pop() + stack.pop());
            }else if ("-".equals(s)){
                int right = stack.pop();
                int left = stack.pop();
                stack.push(left-right);
            }else if ("*".equals(s)){
                stack.push(stack.pop() * stack.pop());
            }else if ("/".equals(s)){
                int right = stack.pop();
                int left = stack.pop();
                stack.push(left/right);
            }else{
                stack.push(Integer.valueOf(s));
            }
        }
        return stack.pop();
        
        
    }
}
