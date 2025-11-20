package IOStream.CharStream;
import java.io.*;
public class CharArrayReaderWriterExample {

        public static void main(String[] args) {
            char[] inputData = "Hello World from CharArrayReader!".toCharArray();

            try (CharArrayReader car = new CharArrayReader(inputData);
                 CharArrayWriter caw = new CharArrayWriter()) {

                int ch;
                while ((ch = car.read()) != -1) {                  // read one char at a time
                    char upperChar = Character.toUpperCase((char) ch); // simple processing
                    caw.write(upperChar);                           // write to CharArrayWriter
                }

                // Get the final string from CharArrayWriter
                String result = caw.toString();
                System.out.println("Original: " + new String(inputData));
                System.out.println("Processed: " + result);

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
