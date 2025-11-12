import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Main {
    public static void main(String[] args) throws IOException {
        Path fileToWrite = Paths.get("newFile.js");
        Files.delete(fileToWrite);
        FileCatcher.recurFileCatcher("../lk2_front/src");
    }
}