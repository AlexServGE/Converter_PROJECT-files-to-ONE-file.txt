import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

public class FileReaderWriter {

    public static List<String> obfuscationList = new ArrayList<>(List.of("secret", "password",
            "username","url", "port", "server",
            "database", "host", "hostname","userId","prefix", "baseURL", "lk","bi"));

    public static void readTextFile(String fileToReadAbsPath, String fileToReadName) throws IOException {
        FileReader fileReader = null;
        BufferedReader bufferedFileReader = null;
        try {
            fileReader = new FileReader(fileToReadAbsPath);
            bufferedFileReader = new BufferedReader(fileReader);
            String lineRead = "";
            writeTextFile("newFile.js", "\n"+ fileToReadName + "\n");
//            writeTextFile("newFile.js", "\n"+ fileToReadAbsPath + "\n");
            while ((lineRead = bufferedFileReader.readLine()) != null) {
                System.out.println(lineRead);
                String finalLineRead = lineRead;
                AtomicReference<String> obfuscationItemFound = new AtomicReference<>("");
                boolean obfuscationRequired = obfuscationList.stream().anyMatch(obfuscationItem -> {
                    if(finalLineRead.contains(obfuscationItem)){
                        obfuscationItemFound.set(obfuscationItem);
                        return true;
                    } else {
                        return false;
                    }
                });
                if(obfuscationRequired){
                    StringBuilder sb = new StringBuilder(lineRead);
                    int position = lineRead.indexOf(String.valueOf(obfuscationItemFound));
                    sb.replace(position + String.valueOf(obfuscationItemFound).length(), lineRead.length(), "*********************");
                    lineRead = sb.toString();
                }
                writeTextFile("newFile.js", lineRead);
            }
            fileReader.close();
            bufferedFileReader.close();
        } catch (FileNotFoundException ex) {
            System.out.println(ex);
            System.out.println("*** Проблема при открытии файла ***");
        } catch (IOException ex) {
            System.out.println("*** Проблема при работе с файлом ***");
        } finally {
            try {
                if (fileReader != null) {
                    fileReader.close();
                }
                if (bufferedFileReader != null) {
                    bufferedFileReader.close();
                }
            } catch (IOException ex) {
                System.out.println("*** Не удалось закрыть поток работы с файлом ***");
            }
        }
    }

    public static void writeTextFile(String fileName, String lineToWrite) throws IOException {
        Path file = Paths.get(fileName);
        if (!Files.exists(file)) {
            file = Files.createFile(Paths.get(fileName));
        };
        Files.write(file, Collections.singleton(lineToWrite), StandardCharsets.UTF_8, StandardOpenOption.APPEND);
    }
}
