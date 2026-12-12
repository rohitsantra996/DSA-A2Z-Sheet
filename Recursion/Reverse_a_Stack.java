import java.util.Stack;
public class Reverse_a_Stack {

    public void reverseStack(Stack<Integer> stack) {

        // Base case
        if (stack.isEmpty()) {
            return;
        }

        // 1. Remove the top element
        int top = stack.pop();

        // 2. Reverse the remaining smaller stack
        reverseStack(stack);

        // 3. Reinsert the removed element at the bottom
        insertAtBottom(stack, top);
    }

    private void insertAtBottom(Stack<Integer> stack, int value) {

        // Base case: insert value at the bottom
        if (stack.isEmpty()) {
            stack.push(value);
            return;
        }

        // 1. Remove the top element
        int top = stack.pop();

        // 2. Recursively reach the bottom
        insertAtBottom(stack, value);

        // 3. Restore the removed element
        stack.push(top);
    }
}  

