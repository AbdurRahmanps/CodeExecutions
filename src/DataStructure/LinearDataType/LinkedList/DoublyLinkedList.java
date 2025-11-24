package DataStructure.LinearDataType.LinkedList;

class DoublyNode {
    int data;
    DoublyNode next;
    DoublyNode prev;

    DoublyNode(int data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}

class DoublyLinkedList1 {

    private DoublyNode head = null;
    private DoublyNode tail = null;
    private int size = 0;


    public void insert(int value) {
        DoublyNode newNode = new DoublyNode(value);

        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
    }


    public int deleteHead() {
        if (head == null) {
            System.out.println("List is empty!");
            return -1;
        }

        int value = head.data;
        head = head.next;

        if (head != null)
            head.prev = null;
        else
            tail = null;

        size--;
        return value;
    }


    public int deleteTail() {
        if (tail == null) {
            System.out.println("List is empty!");
            return -1;
        }

        int value = tail.data;
        tail = tail.prev;

        if (tail != null)
            tail.next = null;
        else
            head = null;

        size--;

        return value;
    }


    public void display() {
        if (head == null) {
            System.out.println("List is empty!");
            return;
        }

        DoublyNode temp = head;
        System.out.print("Doubly Linked List: ");
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
}

public class DoublyLinkedList {
    public static void main(String[] args) {
        DoublyLinkedList1 dll = new DoublyLinkedList1();


        dll.insert(10);
        dll.insert(20);
        dll.insert(30);
        dll.insert(40);

        System.out.println("After inserting elements:");
        dll.display();


        System.out.println("\nDeleted head: " + dll.deleteHead());
        dll.display();

        // Delete tail
        System.out.println("\nDeleted tail: " + dll.deleteTail());
        dll.display();

        // Insert again
        dll.insert(50);
        dll.insert(60);

        System.out.println("\nAfter more insertions:");
        dll.display();
    }
}
