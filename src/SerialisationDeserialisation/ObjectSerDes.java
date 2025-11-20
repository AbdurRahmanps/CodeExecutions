package SerialisationDeserialisation;
import java.io.*;

class Person implements Serializable {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

public class ObjectSerDes {
        public static void main(String[] args) {
            Person p = new Person("Alice", 25);

            try {
                // Serialize object to file
                ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("src/SerialisationDeserialisation/person.dat"));
                oos.writeObject(p);
                oos.close();

                // Deserialize object from file
                ObjectInputStream ois = new ObjectInputStream(new FileInputStream("src/SerialisationDeserialisation/person.dat"));
                Person p2 = (Person) ois.readObject();
                ois.close();

                System.out.println("Deserialized: " + p2.name + " - " + p2.age);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
}


