package IOStream.CharStream.BufferStream;
import java.io.*;
public class BufferReadWriteExample {
    public static void main(String[] args) {
        String inputFile = "src/IOStream/CharStream/BufferStream/input.txt";
        String outputFile = "src/IOStream/CharStream/BufferStream/output.txt";

        try (BufferedReader br = new BufferedReader(new FileReader(inputFile));
             BufferedWriter bw = new BufferedWriter(new FileWriter(outputFile))) {

            String line;
            while ((line = br.readLine()) != null) {
                bw.write(line);
                bw.newLine();
            }

            bw.flush(); // ensure all buffered data is written
            System.out.println("File copied successfully using BufferedReader and BufferedWriter.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
