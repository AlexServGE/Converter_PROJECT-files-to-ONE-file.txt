import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FileCatcher {

    public static List<String> ignoreList = new ArrayList<>(List.of("gitignore", "node_modules", "cert", "gitlab", "CONTRIB",
            "package","imgforanalitics","scannerwork", "idea", "old", "img", "sounds", "assets", ".env.",".eslintrc",".postcssrc",
            "babel.config","front.code-workspace","sonar-project","vue.config.js","i18n", "fonts"));

    public static void recurFileCatcher(String pathName) throws IOException {
        File folder = new File(pathName); //lk2_back, lk2_front "../lk2_back"

        for (File file: folder.listFiles()){
            boolean ignoreTrue = ignoreList.stream().anyMatch(ignoreItem -> file.getName().contains(ignoreItem));
            if(!ignoreTrue){
                String pathNameAbs = file.getAbsolutePath();
                if(file.isDirectory()){
                    recurFileCatcher(pathNameAbs);
                } else if(file.isFile()) {
                    System.out.println(file.getName());
                    FileReaderWriter.readTextFile(pathNameAbs, file.getName());
                }
            }

        }
    }
}
