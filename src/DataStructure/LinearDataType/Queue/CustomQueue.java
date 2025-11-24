package DataStructure.LinearDataType.Queue;



class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}


class QueueUsingLinkedList {

    private Node front = null;
    private Node rear = null;
    private int size = 0;


    public void enqueue(int value) {
        Node newNode = new Node(value);

        if (rear == null) {  // empty queue
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }


    public int dequeue() {
        if (front == null) {
            System.out.println("Queue is empty!");
            return -1;
        }

        int value = front.data;
        front = front.next;

        if (front == null) { // queue became empty
            rear = null;
        }
        size--;

        return value;
    }


    public int peek() {
        if (front == null) {
            System.out.println("Queue is empty!");
            return -1;
        }
        return front.data;
    }


    public boolean isEmpty() {
        return front == null;
    }


    public int size() {
        return size;
    }


    public void display() {
        if (front == null) {
            System.out.println("Queue is empty!");
            return;
        }
        Node temp = front;
        System.out.print("Queue elements: ");

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }

        System.out.println();
    }
}

public class CustomQueue {
    public static void main(String[] args) {

        QueueUsingLinkedList queue = new QueueUsingLinkedList();

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);

        queue.display();  // 10 20 30 40

        System.out.println("Dequeued: " + queue.dequeue()); // 10
        System.out.println("Dequeued: " + queue.dequeue()); // 20

        queue.display();  // 30 40

        System.out.println("Front element: " + queue.peek()); // 30
        System.out.println("Size: " + queue.size()); // 2

        System.out.println("Is empty? " + queue.isEmpty());
    }
}

