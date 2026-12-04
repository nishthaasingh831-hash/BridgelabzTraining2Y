import java.util.Stack;

public class SortStack {

    // Insert element at correct position
    static void sortedInsert(Stack<Integer> stack, int x) {

        if (stack.isEmpty() || stack.peek() <= x) {
            stack.push(x);
            return;
        }

        int temp = stack.pop();

        sortedInsert(stack, x);

        stack.push(temp);
    }

    // Sort stack using recursion
    static void sortStack(Stack<Integer> stack) {

        if (stack.isEmpty()) {
            return;
        }

        int x = stack.pop();

        sortStack(stack);

        sortedInsert(stack, x);
    }

    public static void main(String[] args) {

        Stack<Integer> stack = new Stack<>();

        stack.push(3);
        stack.push(1);
        stack.push(4);
        stack.push(2);

        sortStack(stack);

        System.out.println("Sorted Stack: " + stack);
    }
}
