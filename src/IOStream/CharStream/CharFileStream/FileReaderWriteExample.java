package IOStream.CharStream.CharFileStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
public class FileReaderWriteExample {

        public static void main(String[] args) {
            String inputFile = "src/IOStream/CharStream/CharFileStream/input.txt";   // existing file to read
            String outputFile = "src/IOStream/CharStream/CharFileStream/output.txt"; // new file to write

            try (FileReader fr = new FileReader(inputFile);
                 FileWriter fw = new FileWriter(outputFile)) {

                int ch;
                while ((ch = fr.read()) != -1) {  // read one char at a time
                    fw.write(ch);                 // write the char to output file
                }

                System.out.println("File copied successfully using FileReader & FileWriter.");

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
