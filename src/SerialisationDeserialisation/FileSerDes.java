package SerialisationDeserialisation;
import java.io.*;

public class FileSerDes {
        public static void main(String[] args) {
            String inputFile = "src/SerialisationDeserialisation/input.txt";  // Can be any file
            String outputFile = "src/SerialisationDeserialisation/fileCopy.dat";

            try (FileInputStream fis = new FileInputStream(inputFile);
                 ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(outputFile))) {

                byte[] fileBytes = fis.readAllBytes();
                oos.writeObject(fileBytes); // Serialize byte array

                // Deserialize back
                ObjectInputStream ois = new ObjectInputStream(new FileInputStream(outputFile));
                byte[] deserializedBytes = (byte[]) ois.readObject();
                ois.close();

                // Write deserialized bytes to a new file
                FileOutputStream fos = new FileOutputStream("deserialized_" + inputFile);
                fos.write(deserializedBytes);
                fos.close();

                System.out.println("File serialized and deserialized successfully!");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
}
