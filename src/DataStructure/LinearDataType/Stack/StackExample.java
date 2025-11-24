package DataStructure.LinearDataType.Stack;
import java.util.Stack;
public class StackExample {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();

        // Push
        stack.push(100);
        stack.push(200);
        stack.push(300);
        System.out.println("Stack: " + stack);

        // Peek
        System.out.println("Top element: " + stack.peek()); // O(1)

        // Pop
        System.out.println("Popped: " + stack.pop()); // O(1)
        System.out.println("After pop: " + stack);

        // Empty check
        System.out.println("Is empty? " + stack.empty()); // O(1)

        // Size
        System.out.println("Size: " + stack.size()); // O(1)

        // Contains
        System.out.println("Contains 200? " + stack.contains(200)); // O(n)

        // Get element at index (not typical for stacks, but allowed)
        System.out.println("Element at index 0: " + stack.get(0)); // O(1)

        // Search
        System.out.println("Position of 100: " + stack.search(100)); // O(n)

        // Remove at index (not typical stack behavior)
        stack.remove(0); // O(n)
        System.out.println("After removing index 0: " + stack);

        // Clear stack
        stack.clear(); // O(n)
        System.out.println("After clear: " + stack);
}
}


/*

Stack is simple to use and still works, but it's anachronistic: it couples you to Vector synchronization and extra APIs you don’t want.
The Deque interface gives a clean abstraction and lets you pick an implementation that matches your performance and concurrency requirements —
ArrayDeque wins as the default modern stack.

 */