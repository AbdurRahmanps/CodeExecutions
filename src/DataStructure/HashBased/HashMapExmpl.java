import java.util.*;

public class HashMapExmpl {
    public static void main(String[] args) {

        Map<Integer, String> studentMap = new HashMap<>();

        studentMap.put(101, "Rahman");
        studentMap.put(102, "Amit");
        studentMap.put(103, "Sara");
        System.out.println("Initial Map: " + studentMap);


        System.out.println("Student with ID 102: " + studentMap.get(102));



        studentMap.put(102, "Amit Kumar");
        System.out.println("Updated (ID 102): " + studentMap.get(102));



        System.out.println("Contains ID 101? " + studentMap.containsKey(101));
        System.out.println("Contains Name 'Sara'? " + studentMap.containsValue("Sara"));


        System.out.println("Get ID 999 (default): " + studentMap.getOrDefault(999, "Not Found"));


        studentMap.putIfAbsent(104, "John");
        studentMap.putIfAbsent(101, "New Name");  // will NOT override
        System.out.println("After putIfAbsent: " + studentMap);


        studentMap.replace(103, "Sara Smith"); // replace existing
        studentMap.replace(101, "Rahman", "Abdur Rahman"); // conditional replace
        System.out.println("After replace operations: " + studentMap);


        studentMap.remove(104);
        System.out.println("After remove(104): " + studentMap);



        System.out.println("Total students: " + studentMap.size());
        System.out.println("Is map empty? " + studentMap.isEmpty());


        System.out.println("Keys: " + studentMap.keySet());



        System.out.println("Values: " + studentMap.values());


        System.out.println("All Students (entrySet loop):");
        for (Map.Entry<Integer, String> entry : studentMap.entrySet()) {
            System.out.println("ID: " + entry.getKey() + ", Name: " + entry.getValue());
        }


        studentMap.computeIfAbsent(200, k -> "New Student");
        System.out.println("After computeIfAbsent: " + studentMap);



        studentMap.computeIfPresent(101, (k, v) -> v + " (Updated)");
        System.out.println("After computeIfPresent: " + studentMap);


        studentMap.clear();
        System.out.println("After clear(): " + studentMap);
    }
}
