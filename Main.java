import config.Config;
import folder.FolderProcessor;

import java.io.File;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("Folder Cleaner (Java)");

        Config config = new Config(
                "/home/hayat/Downloads/dummy",
                Arrays.asList(".jpg", ".png", ".jpeg", ".pdf", ".webp", ".docx", ".xlsx",
                        ".avif", ".pptx", ".gif", ".zip", ".json", ".txt", ".vcf"),
                "AICODED",
                Arrays.asList("AICODED", "node_modules", "src", "app", "cmd", "public", "api", "server"));

        try {
            FolderProcessor.processDirectory(new File(config.rootFolderPath), config);
            System.out.println("Folder organization completed");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
