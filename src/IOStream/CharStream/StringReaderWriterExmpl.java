package IOStream.CharStream;
import java.io.*;
public class StringReaderWriterExmpl {
        public static void main(String[] args) {
            String inputText = "Hello World from StringReader!";

            try (StringReader sr = new StringReader(inputText);
                 StringWriter sw = new StringWriter()) {

                int ch;
                while ((ch = sr.read()) != -1) {          // read one char at a time
                    char upperChar = Character.toUpperCase((char) ch);  // simple processing
                    sw.write(upperChar);                  // write to StringWriter
                }

                // Get the final string from StringWriter
                String result = sw.toString();
                System.out.println("Original: " + inputText);
                System.out.println("Processed: " + result);

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
}
