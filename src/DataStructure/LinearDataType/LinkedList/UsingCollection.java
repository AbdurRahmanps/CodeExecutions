package DataStructure.LinearDataType.LinkedList;

import java.util.LinkedList;

public class UsingCollection {
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();


        list.add(10);
        list.add(20);
        list.add(30);


        list.add(1, 15);     // index 1


        list.addFirst(5);
        list.addLast(40);

        // Display list
        System.out.println("LinkedList: " + list);


        System.out.println("First: " + list.getFirst());
        System.out.println("Last: " + list.getLast());
        System.out.println("At index 2: " + list.get(2));


        list.remove();
        list.removeLast();
        list.remove(2);
        list.remove(Integer.valueOf(20));


        System.out.println("After removals: " + list);


        System.out.println("Contains 15? " + list.contains(15));
        System.out.println("Size: " + list.size());
        System.out.println("Is empty: " + list.isEmpty());
    }
}
