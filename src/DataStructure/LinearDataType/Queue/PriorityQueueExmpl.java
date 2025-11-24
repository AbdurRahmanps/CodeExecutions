package DataStructure.LinearDataType.Queue;

import java.util.PriorityQueue;

class Student {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }
}

public class PriorityQueueExmpl {
    public static void main(String[] args) {

        PriorityQueue<Student> pq = new PriorityQueue<>(
                (a, b) -> b.marks - a.marks   // descending order
        );


        pq.add(new Student("Abdul", 85));
        pq.add(new Student("Rahman", 92));
        pq.add(new Student("Ragav", 96));
        pq.add(new Student("Shahid", 90));


        System.out.println("Students sorted by marks (Descending):");

        while (!pq.isEmpty()) {
            Student s = pq.poll();
            System.out.println(s.name + " → " + s.marks);
        }
    }
}

