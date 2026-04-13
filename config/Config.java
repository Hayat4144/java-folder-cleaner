package config;

import java.util.List;

public class Config {
    public String rootFolderPath;
    public List<String> extensions;
    public String codedFolder;
    public List<String> leaveFolder;

    public Config(String rootFolderPath, List<String> extensions, String codedFolder, List<String> leaveFolder) {
        this.rootFolderPath = rootFolderPath;
        this.extensions = extensions;
        this.codedFolder = codedFolder;
        this.leaveFolder = leaveFolder;
    }
}
