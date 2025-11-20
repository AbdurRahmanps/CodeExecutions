package IOStream.ByteStream.FileStreamImpl;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.*;

public class FileStream {
    public static void main(String[] args) {
        try{
            File fileInput = new File("src/IOStream/ByteStream/newFile.txt");
            if(fileInput.createNewFile()){
                System.out.println("File created");
            } else {
                System.out.println("File already exists");
            }

            FileInputStream fin = new FileInputStream(fileInput); // instead this we can create file path to make it read.
            String message = "Hello guys! Its abdur here!";
            FileOutputStream fout = new FileOutputStream("src/IOStream/ByteStream/FileStreamImpl/fileOutput.txt");
            fout.write(message.getBytes());


            int b;
            while((b = fin.read()) != -1){
                fout.write(b);
            }
            fin.close();
            fout.close();
            System.out.println("File copied Successfully");

        } catch (IOException e) {
            e.printStackTrace();
        }

        try {
            FileInputStream fin = new FileInputStream("src/IOStream/ByteStream/FileStreamImpl/fileInpImg.png");
            FileOutputStream fout = new FileOutputStream("src/IOStream/ByteStream/FileStreamImpl/fileOutImg.txt");

            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = fin.read(buffer)) != -1) {
                fout.write(buffer, 0, bytesRead);
            }
            fin.close();
            fout.close();
            System.out.println("Image copied Successfully");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
