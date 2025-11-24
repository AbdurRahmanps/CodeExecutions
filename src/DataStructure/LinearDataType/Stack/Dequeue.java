package DataStructure.LinearDataType.Stack;

import java.util.*;

public class Dequeue {
    public static void main(String[] args) {
        Deque<Integer> stack = new ArrayDeque<>();

        // Push  (equivalent to Stack.push)
        stack.push(100);   // O(1)
        stack.push(200);   // O(1)
        stack.push(300);   // O(1)
        System.out.println("Stack: " + stack);

        // Peek (top element)
        System.out.println("Top element: " + stack.peek()); // O(1)

        // Pop (remove top)
        System.out.println("Popped: " + stack.pop()); // O(1)
        System.out.println("After pop: " + stack);

        // Is empty?
        System.out.println("Is empty? " + stack.isEmpty()); // O(1)

        // Size
        System.out.println("Size: " + stack.size()); // O(1)

        // Contains
        System.out.println("Contains 200? " + stack.contains(200)); // O(n)

        // Accessing first element (just for demo)
        System.out.println("First element: " + stack.getFirst()); // O(1)

        // Removing first element (equivalent to popping bottom / not usual for stack)
        System.out.println("Removed first: " + stack.removeFirst()); // O(1)
        System.out.println("After removing first: " + stack);

        // Clear
        stack.clear(); // O(n)
        System.out.println("After clear: " + stack);
    }
}


/*
class CustomDeque<E> {

    private Object[] elements;
    private int head;   // points to first element
    private int tail;   // points to next available slot
    private int size;

    public CustomDeque() {
        elements = new Object[8]; // must be power of 2 for fast wrap
        head = 0;
        tail = 0;
        size = 0;
    }

    // Helper: wrap-around indexing
    private int dec(int index) {
        return (index - 1 + elements.length) % elements.length;
    }

    private int inc(int index) {
        return (index + 1) % elements.length;
    }

    // Resize when full
    private void grow() {
        int newCapacity = elements.length * 2;
        Object[] newArr = new Object[newCapacity];

        int i = head;
        int newIndex = 0;

        while (i != tail) {
            newArr[newIndex++] = elements[i];
            i = inc(i);
        }

        elements = newArr;
        head = 0;
        tail = newIndex;
    }

    // Add element at front
    public void addFirst(E value) {
        head = dec(head);
        elements[head] = value;
        size++;

        if (head == tail) {
            grow();
        }
    }

    // Add element at back
    public void addLast(E value) {
        elements[tail] = value;
        tail = inc(tail);
        size++;

        if (tail == head) {
            grow();
        }
    }

    // Remove element from front
    @SuppressWarnings("unchecked")
    public E removeFirst() {
        if (isEmpty()) {
            throw new RuntimeException("Deque is empty");
        }

        E value = (E) elements[head];
        elements[head] = null;
        head = inc(head);
        size--;
        return value;
    }

    // Remove element from back
    @SuppressWarnings("unchecked")
    public E removeLast() {
        if (isEmpty()) {
            throw new RuntimeException("Deque is empty");
        }

        tail = dec(tail);
        E value = (E) elements[tail];
        elements[tail] = null;
        size--;
        return value;
    }

    // Peek first element
    @SuppressWarnings("unchecked")
    public E peekFirst() {
        if (isEmpty()) return null;
        return (E) elements[head];
    }

    // Peek last element
    @SuppressWarnings("unchecked")
    public E peekLast() {
        if (isEmpty()) return null;
        return (E) elements[dec(tail)];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    // Display for understanding
    public void display() {
        System.out.print("Deque: ");
        int i = head;
        while (i != tail) {
            System.out.print(elements[i] + " ");
            i = inc(i);
        }
        System.out.println();
    }
}

 */
