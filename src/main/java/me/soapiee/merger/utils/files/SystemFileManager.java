package me.soapiee.merger.utils.files;

import me.soapiee.merger.Merger;
import me.soapiee.merger.utils.CustomLogger;
import me.soapiee.merger.utils.language.Message;
import me.soapiee.merger.utils.language.MessageManager;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class SystemFileManager {

    private final Merger main;
    private final CustomLogger customLogger;
    private final MessageManager messageManager;

    private final String[] EXAMPLEFILES = new String[]{"system1","system_example2"};
    private final String FOLDERNAME = "systems";

    public SystemFileManager(Merger main) {
        this.main = main;
        customLogger = main.getCustomLogger();
        messageManager = main.getMessageManager();
    }

    public boolean createItems() {
        if (!checkDirectory()) return false;

        File folder = new File(main.getDataFolder(), FOLDERNAME);
        checkEmptyDirectory(folder);

        for (File file : folder.listFiles()) {
            if (file.getName().endsWith(".yml")) new SystemFileLoader(main, file.getName());
        }

        return true;
    }

    private boolean checkDirectory() {
        if (Files.isDirectory(Paths.get(main.getDataFolder() + File.separator + FOLDERNAME))) return true;

        try {
            Files.createDirectories(Paths.get(main.getDataFolder() + File.separator + FOLDERNAME));
        } catch (IOException e) {
            customLogger.logToFile(e, messageManager.get(Message.SYSTEMSFOLDERERROR));
            return false;
        }

        return true;
    }

    private void checkEmptyDirectory(File folder) {
        if (folder.listFiles().length > 0) return;

        for (String defaultFiles : EXAMPLEFILES) {
            File exampleFile = new File(folder + File.separator + defaultFiles + ".yml");
            if (!exampleFile.exists()) main.saveResource(FOLDERNAME + File.separator + defaultFiles + ".yml", false);
        }
    }
}
