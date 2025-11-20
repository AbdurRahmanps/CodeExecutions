package IOStream.ByteStream.DataStreamImpl;
import java.io.*;
public class DataStreamExample {
    public static void main(String[] args) {
        try {
            // Write data
            FileOutputStream fos = new FileOutputStream("src/IOStream/ByteStream/DataStreamImpl/data.bin");
            DataOutputStream dos = new DataOutputStream(fos);

            dos.writeInt(100);          // 4 bytes
            dos.writeDouble(25.75);     // 8 bytes
            dos.writeUTF("Hello");      // length + chars
            dos.writeBoolean(true);     // 1 byte

            dos.close();

            // Read data
            FileInputStream fis = new FileInputStream("src/IOStream/ByteStream/DataStreamImpl/data.bin");
            DataInputStream dis = new DataInputStream(fis);

            int i = dis.readInt();
            double d = dis.readDouble();
            String s = dis.readUTF();
            boolean b = dis.readBoolean();

            System.out.println(i + ", " + d + ", " + s + ", " + b);

            dis.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
