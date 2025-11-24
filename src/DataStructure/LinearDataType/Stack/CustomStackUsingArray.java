package DataStructure.LinearDataType.Stack;

class DynamicStack {
    private int[] arr;
    private int top;

    public DynamicStack() {
        arr = new int[5]; // initial capacity
        top = -1;
    }

    private void resize() {
        int[] newArray = new int[arr.length * 2];
        System.arraycopy(arr, 0, newArray, 0, arr.length);
        arr = newArray;
    }

    public void push(int x) {
        if (top == arr.length - 1) {
            resize(); // double the size
        }
        arr[++top] = x;
    }

    public int pop() {
        if (top == -1) {
            throw new RuntimeException("Stack Underflow");
        }
        return arr[top--];
    }

    public int peek() {
        if (top == -1) {
            throw new RuntimeException("Stack empty");
        }
        return arr[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public int size() {
        return top + 1;
    }
}




public class CustomStackUsingArray {
        public static void main(String[] args) {
            DynamicStack stack = new DynamicStack();

            for (int i = 1; i <= 10; i++) {
                stack.push(i);
            }

            System.out.println("Stack: " + stack);
            System.out.println("Peek: " + stack.peek());
            System.out.println("Is Empty: " + stack.isEmpty());
            System.out.println(stack.pop()); // 10
            System.out.println(stack.size()); // 9
        }
}

