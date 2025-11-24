import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class ChannelNdBuffer {
    public static void main(String[] args) {

        Path source = Path.of("src/NIO/pathfile.txt");
        Path target = Path.of("target.txt");

        // 8 KB buffer (common size)
        ByteBuffer buffer = ByteBuffer.allocate(8192);

        try (
                FileChannel sourceChannel = FileChannel.open(source, StandardOpenOption.READ);
                FileChannel targetChannel = FileChannel.open(target,
                        StandardOpenOption.CREATE,
                        StandardOpenOption.WRITE,
                        StandardOpenOption.TRUNCATE_EXISTING)
        ) {

            while (sourceChannel.read(buffer) != -1) {
                buffer.flip();                 // Prepare buffer for reading
                targetChannel.write(buffer);   // Write buffer to target file
                buffer.clear();                // Prepare buffer for next read
            }

            System.out.println("File copied using NIO Channel + Buffer!");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
