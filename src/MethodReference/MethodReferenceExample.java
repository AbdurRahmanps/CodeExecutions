package MethodReference;

import java.util.*;

// Static method reference
class Sorter {

    public static int compareByValue(Map.Entry<String, Integer> e1,
                                     Map.Entry<String, Integer> e2) {
        return Integer.compare(e2.getValue(), e1.getValue());
    }
}

public class MethodReferenceExample {
    public static void main(String[] args) {

        HashMap<String , Integer> studentDetails = new HashMap<>();
        studentDetails.put("Abdur" ,98);
        studentDetails.put("Ragav" ,100);
        studentDetails.put("Shahid",99);
        studentDetails.put("Yashwanth",97);

        List<Map.Entry<String, Integer>> list = new ArrayList<>(studentDetails.entrySet());

        list.sort(Sorter::compareByValue);

        list.forEach(System.out::println);
    }
}
