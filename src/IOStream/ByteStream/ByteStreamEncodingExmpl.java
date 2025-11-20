package IOStream.ByteStream;

import java.io.*;

public class ByteStreamEncodingExmpl {
    public static void main(String[] args) throws IOException {
        String message = "Hello Hindi: ह";

        // Write using ByteStream
        FileOutputStream fos = new FileOutputStream("byteStream.txt");
        fos.write(message.getBytes()); // uses platform default encoding
        fos.close();

        // Read using ByteStream
        FileInputStream fis = new FileInputStream("byteStream.txt");
        int b;
        System.out.print("ByteStream read: ");
        while((b = fis.read()) != -1){
            System.out.print((char) b); // may break Unicode
        }
        fis.close();
    }
}

