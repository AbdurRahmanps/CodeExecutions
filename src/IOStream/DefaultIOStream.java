package IOStream;
public class DefaultIOStream {
    public static void main(String[] args) throws Exception {
        System.out.println("Type something:");

        int b;
        while ((b = System.in.read()) != -1) {
            System.out.println("Byte: " + b);
        }
        /* here the in refers to inputStream which has a read method which gets data from user (keyboard) and return
         that byte value in the format of int why means byte can 0nly store from range -127 to 128. that's why it returns exact byte value of that char
         Even if a give a char value which has asci value of 255 InputStream read() uses unsigned byte which range is from 0 to 255 so if exceeded these range means it will return -1.
         That's why we are checking it with negative number.
         */

        /* “Byte is encoded value.
             For ASCII the byte value is same as ASCII value.
             For other characters it becomes different.”
        */
    }
}