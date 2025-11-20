package SerialisationDeserialisation;
import java.io.*;
public class ImgSerDes {
        public static void main(String[] args) {
            String inputImage = "src/SerialisationDeserialisation/img.png";  // Input image
            String outputImage = "src/SerialisationDeserialisation/image_copy.png";

            try (FileInputStream fis = new FileInputStream(inputImage);
                 ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("image.dat"))) {

                byte[] imageBytes = fis.readAllBytes();
                oos.writeObject(imageBytes); // Serialize image bytes

                // Deserialize back
                ObjectInputStream ois = new ObjectInputStream(new FileInputStream("image.dat"));
                byte[] deserializedImage = (byte[]) ois.readObject();
                ois.close();

                // Write to new image file
                FileOutputStream fos = new FileOutputStream(outputImage);
                fos.write(deserializedImage);
                fos.close();

                System.out.println("Image serialized and deserialized successfully!");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
}


