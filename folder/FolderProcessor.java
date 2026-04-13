package folder;

import config.Config;
import utils.Utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

public class FolderProcessor {

    public static void processDirectory(File dir, Config config) throws IOException {
        if (!dir.exists() || !dir.isDirectory())
            return;

        // Create coded folder
        File codedFolder = new File(config.rootFolderPath, config.codedFolder);
        createFolder(codedFolder);

        File[] files = dir.listFiles();
        if (files == null)
            return;

        for (File file : files) {

            // Skip ignored folders
            if (Utils.contains(config.leaveFolder, file.getName())) {
                continue;
            }

            if (file.isDirectory()) {
                processDirectory(file, config);
                continue;
            }

            String fileName = file.getName();
            String extension = getExtension(fileName).toLowerCase();

            for (String ext : config.extensions) {
                if (ext.equalsIgnoreCase(extension)) {

                    String extName = ext.replace(".", "").toUpperCase();

                    File destDir = new File(config.rootFolderPath + "/" + config.codedFolder + "/" + extName);
                    createFolder(destDir);

                    File destFile = new File(destDir, fileName);

                    // Skip if already in destination
                    if (file.getAbsolutePath().equals(destFile.getAbsolutePath())) {
                        continue;
                    }

                    // Move file
                    Files.move(file.toPath(), destFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
                    break;
                }
            }
        }
    }

    private static String getExtension(String fileName) {
        int lastDot = fileName.lastIndexOf(".");
        return (lastDot == -1) ? "" : fileName.substring(lastDot);
    }

    private static void createFolder(File folder) {
        if (!folder.exists()) {
            folder.mkdirs();
        }
    }
}
