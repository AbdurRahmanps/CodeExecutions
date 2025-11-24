package DataStructure.LinearDataType.Stack;

class Node{
    Node next;
    int val;

    public Node(int value){
        val = value;
    }
}

class Stack {
    Node top;
    int size;

    void push(int value){
        Node nextNode = new Node(value);
        nextNode.next = top;
        top = nextNode;
        size++;
    }


    int pop(){
        if(top == null){
            throw new RuntimeException("Stack empty");
        }
        int value = top.val;
        top = top.next;
        size--;
        return value;
    }

    int peek(){
        return top.val;
    }


    boolean isEmpty(){
        return size == 0;
    }


    int size(){
        return size;
    }


    public void display(){
        Node head = top;
        if(top == null){
            System.out.println("No element in the stack");
            return;
        }

        while(head != null){
            System.out.println(head.val + " ");
            head = head.next;
        }
    }

    public boolean clear(){
        top = null;
        return true;
    }

    public int search(int val){
        int position = 1;
        Node head = top;
        while(head != null){
            if(head.val == val) {
                return position;
            }
            head = head.next;
            position++;
        }
        return -1;
    }
}

// push , pop , peek , isEmpty , size, display, clear, search

public class CustomStackUsingLinkedList
{
    public static void main(String[] args) {
        Stack st = new Stack();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);
        st.push(60);

        st.display();
        System.out.println();


        System.out.println("Peeked element: "+st.peek());
        System.out.println();

        System.out.println("Popped element: "+st.pop());
        System.out.println("Popped element: "+st.pop());
        System.out.println();

        System.out.println("Peeked element: "+st.peek());
        System.out.println();

        System.out.println("Is stack is empty: "+st.isEmpty());
        System.out.println();

        System.out.println("Size of the stack: "+st.size());
        System.out.println();


        System.out.println("The element in stack position: "+st.search(20));
        System.out.println();


        System.out.println("The element in stack clear: "+st.clear());
        System.out.println();

        st.display();



    }
}
