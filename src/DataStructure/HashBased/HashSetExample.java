package DataStructure.HashBased;

import java.util.HashSet;

public class HashSetExample {
    public static void main(String[] args) {

        HashSet<String> set = new HashSet<>();


        set.add("Apple");
        set.add("Banana");
        set.add("Cherry");
        set.add("Apple");

        System.out.println("HashSet: " + set);


        if (set.contains("Banana")) {
            System.out.println("Banana is present in the set.");
        }


        set.remove("Cherry");
        System.out.println("After removing Cherry: " + set);


        System.out.println("Iterating over set:");
        for (String fruit : set) {
            System.out.println(fruit);
        }


        System.out.println("Size of set: " + set.size());


        set.clear();
        System.out.println("After clear, size: " + set.size());
    }
}
