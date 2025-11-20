import java.util.function.*;

public class MethodReference {

    static class Student {
        String name;
        Student() {
            this.name = "Default Student";
        }

        Student(String name) {
            this.name = name;
        }

        @Override
        public String toString() {
            return "Student: " + name;
        }
    }

    public static void main(String[] args) {


        // Static Method Reference → ClassName::staticMethod
        Function<String, Integer> staticMethodRef = Integer::parseInt;
        System.out.println("Parsed int: " + staticMethodRef.apply("123"));



        // Instance Method Reference (Particular Object)
        // object::instanceMethod

        String str = "hello";
        Supplier<Integer> particularObjectRef = str::length;
        System.out.println("Length of 'hello': " + particularObjectRef.get());



        //Instance Method Reference (Arbitrary Object)
        // ClassName::instanceMethod

        Function<String, String> arbitraryObjectRef = String::toUpperCase;
        System.out.println("Uppercase: " + arbitraryObjectRef.apply("java"));



        //Constructor Reference → ClassName::new

        // No-arg constructor reference
        Supplier<Student> constructorRef1 = Student::new;
        System.out.println(constructorRef1.get());

        // Parameterized constructor reference
        Function<String, Student> constructorRef2 = Student::new;
        System.out.println(constructorRef2.apply("Abdur Rahman"));
    }
}
