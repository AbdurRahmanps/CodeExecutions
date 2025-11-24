package DataStructure.LinearDataType.LinkedList;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class SinglyLinkedList {

    private Node head = null;
    private int size = 0;



    public void insert(int value) {
        Node newNode = new Node(value);

        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
        size++;
    }

    public int deleteLast() {
        if (head == null) {
            throw new RuntimeException("Stack is empty");
        }

        if(head.next == null){
            int val = head.data;
            head = null;
            size--;
            return val;
        }

        Node temp = head;
        while (temp.next.next != null) {
            temp = temp.next;
        }
        int value = temp.next.data;
        temp.next = null;
        size--;

        return value;

    }

    public void reverse() {
        Node prev = null;
        Node curr = head;

        while (curr != null) {
            Node nextTemp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextTemp;
        }

        head = prev;
    }



    public void insertAtHead(int value) {
        Node newNode = new Node(value);
        newNode.next = head;
        head = newNode;
        size++;
    }



    public int deleteHead() {
        if (head == null) {
            System.out.println("List is empty!");
            return -1;
        }

        int value = head.data;
        head = head.next;
        size--;

        return value;
    }



    public boolean search(int key) {
        Node temp = head;
        while (temp != null) {
            if (temp.data == key) return true;
            temp = temp.next;
        }
        return false;
    }


    public int size() {
        return size;
    }


    public boolean isEmpty() {
        return head == null;
    }



    public void display() {
        if (head == null) {
            System.out.println("List is empty!");
            return;
        }

        Node temp = head;
        System.out.print("Linked List: ");

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }

        System.out.println();
    }
}

public class CustomSingleLL {
    public static void main(String[] args) {

        SinglyLinkedList list = new SinglyLinkedList();
        list.insert(10);
        list.insert(20);
        list.insert(30);
        list.insertAtHead(5);

        list.display();

        System.out.println("Delete Head: " + list.deleteHead());
        System.out.println("Delete Last: " + list.deleteLast());


        list.display();

        System.out.println("Search 20: " + list.search(20));
        System.out.println("Search 100: " + list.search(100));

        list.reverse();

        System.out.print("Reversed List: ");
        list.display();
    }
}
