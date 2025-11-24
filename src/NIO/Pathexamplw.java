package NIO;

import java.nio.file.Path;
import java.io.IOException;
import java.nio.file.*;
import java.util.List;
public class Pathexamplw {
        public static void main(String[] args) {
            try {

                // CREATE PATHS
                Path filePath = Paths.get("data/example.txt");
                Path dirPath = Paths.get("data");

                System.out.println("File Path      : " + filePath);
                System.out.println("Absolute Path  : " + filePath.toAbsolutePath());
                System.out.println("Parent Folder  : " + filePath.getParent());
                System.out.println("File Name      : " + filePath.getFileName());
                System.out.println();


                // CHECK IF FOLDER EXISTS — IF NOT CREATE
                if (!Files.exists(dirPath)) {
                    Files.createDirectories(dirPath);
                     System.out.println("Created directory: " + dirPath);
                }


                // CREATE A FILE
                if (!Files.exists(filePath)) {
                    Files.createFile(filePath);
                    System.out.println("Created file: " + filePath);
                }


                // WRITE TO FILE
                Files.write(filePath, "Hello NIO Path Demo!".getBytes());
                System.out.println("Wrote to file.");


                // READ FROM FILE
                List<String> lines = Files.readAllLines(filePath);
                System.out.println("\nFile Content:");
                lines.forEach(System.out::println);


                // COPY FILE
                Path copyPath = Paths.get("data/example_copy.txt");
                Files.copy(filePath, copyPath, StandardCopyOption.REPLACE_EXISTING); // copy attributes it copies the meta data of the files.
                System.out.println("\nCopied file to: " + copyPath);  // Atomic move 1.The file is completely moved to the new location or 2.Nothing happens at all


                // MOVE FILE
                Path movedPath = Paths.get("data/moved_example.txt");
                Files.move(copyPath, movedPath, StandardCopyOption.REPLACE_EXISTING);
                System.out.println("Moved file to: " + movedPath);


                // LIST ALL FILES IN DIRECTORY
                System.out.println("\nFiles inside 'data' folder:");
                try (DirectoryStream<Path> stream = Files.newDirectoryStream(dirPath)) { //supports filtering too Files.newDirectoryStream(dirPath, "*.txt"))
                    for (Path p : stream) {
                        System.out.println(" -> " + p.getFileName());
                    }
                }


                // DELETE THE MOVED FILE
                Files.delete(movedPath);
                System.out.println("\nDeleted file: " + movedPath);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
