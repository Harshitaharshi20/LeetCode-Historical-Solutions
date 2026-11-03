import java.util.Stack;

class Solution {
    public int clumsy(int n) {
        Stack<Integer> stack = new Stack<>();
        stack.push(n);
        n--;
        
        int op = 0; 
        
        while (n > 0) {
            if (op == 0) {
                stack.push(stack.pop() * n);
            } else if (op == 1) {
                stack.push(stack.pop() / n); 
            } else if (op == 2) {
                stack.push(n);
            } else if (op == 3) {
                stack.push(-n);
            }
            
            op = (op + 1) % 4;
            n--;
        }
        
        int sum = 0;
        while (!stack.isEmpty()) {
            sum += stack.pop();
        }
        
        return sum;
    }
}