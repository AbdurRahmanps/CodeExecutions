package IOStream.ByteStream.BufferedImpl;
import java.io.*;
public class BufferedStream {
    public static void main(String[] args) {
        String inputFile = "src/IOStream/ByteStream/BufferedImpl/input.txt";
        String outputFile = "src/IOStream/ByteStream/BufferedImpl/output.txt";

        // Buffer size (optional, default is 8 KB)
        int bufferSize = 8192;

        try (
                // Create streams
                BufferedInputStream bis = new BufferedInputStream(new FileInputStream(inputFile), bufferSize);
                BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(outputFile), bufferSize);
        ) {
            byte[] buffer = new byte[bufferSize];
            int bytesRead;

            // Read from input and write to output
            while ((bytesRead = bis.read(buffer)) != -1) {
                bos.write(buffer, 0, bytesRead); // write only valid bytes into the file when buffer is fill then why using flush is because some time buffer may not be filled in 8kb buffer 6kb data will be there at the time we need to flush it
            }

            // Flush any remaining bytes in BufferedOutputStream
            bos.flush();

            System.out.println("File copied successfully using buffered streams.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

/*
 Step 1: How FileInputStream behaves

fis.read(buffer) reads up to 8 KB per call.

File size = 32 KB → requires 4 read calls (4 system calls).

✅ Efficient for large chunk reading like this.

Observation: In this case, the number of system calls = number of chunks (32 KB / 8 KB = 4).

Step 2: How BufferedInputStream behaves

BufferedInputStream has internal buffer = 8 KB (default).

Each time the buffer is empty, it fills 8 KB from the underlying FileInputStream (1 system call).

For 32 KB file, 4 buffer fills → 4 system calls — same as FileInputStream with 8 KB array.

Observation: So at first glance, the number of disk reads is the same if you read in exact multiples of buffer size.

Step 3: Where BufferedInputStream wins

BufferedInputStream shines when your read pattern is not aligned with big chunks:

Reading single bytes at a time:

int data;
while ((data = bis.read()) != -1) { ... }


With FileInputStream, every read() is a system call → 32 KB → 32,768 system calls.

With BufferedInputStream, internal buffer fills 8 KB at a time → 32 KB → only 4 system calls.

✅ Huge performance gain.

Unknown or irregular read sizes:

Your program may request 1 byte, then 100 bytes, then 50 bytes, etc.

BufferedInputStream serves all of these requests from memory if possible.

FileInputStream will call the OS each time → slower.

Step 4: Conclusion
Case	FileInputStream + byte array	BufferedInputStream
Large, aligned reads (32 KB, 8 KB chunks)	4 system calls	4 system calls
Single byte reads	32,768 system calls	4 system calls
Irregular reads	Multiple system calls	Fewer system calls, better memory caching
 */
