class Solution {
    public int evalRPN(String[] tokens) {

        Deque<Integer> stack= new ArrayDeque<>();

        for(String token:tokens){

            switch(token){
                case "+":
                    stack.push(stack.pop()+stack.pop());
                    break;
                case "-":
                    int b= stack.pop();
                    int a= stack.pop();

                    stack.push(a-b);
                    break;
                case "*":
                    stack.push(stack.pop()*stack.pop());
                    break;
                case "/":
                    int divB= stack.pop();
                    int divA= stack.pop();

                    stack.push(divA/divB);
                    break;

                default:
                    stack.push(Integer.parseInt(token));
            }
        }

        return stack.pop();
        
    }
}
