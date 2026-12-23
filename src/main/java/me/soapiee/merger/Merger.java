package me.soapiee.merger;

import lombok.Getter;
import me.soapiee.merger.commands.AdminCmd;
import me.soapiee.merger.commands.PlayerCmd;
import me.soapiee.merger.data.DataManager;
import me.soapiee.merger.factories.IconFactory;
import me.soapiee.merger.factories.OrderFactory;
import me.soapiee.merger.gui.core.GUIManager;
import me.soapiee.merger.gui.core.GUISettingsManager;
import me.soapiee.merger.hooks.PlaceHolderAPIHook;
import me.soapiee.merger.items.ItemsManager;
import me.soapiee.merger.items.SystemFileLoader;
import me.soapiee.merger.items.mergeable.ItemFactory;
import me.soapiee.merger.items.mergeable.MergePathFactory;
import me.soapiee.merger.listeners.ConnectListener;
import me.soapiee.merger.listeners.GUIListener;
import me.soapiee.merger.managers.ConfigManager;
import me.soapiee.merger.utils.*;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public final class Merger extends JavaPlugin {

    @Getter private DataManager dataManager;
    @Getter private MessageManager messageManager;
    @Getter private PlayerCache playerCache;
    @Getter private CustomLogger customLogger;
    @Getter private ConfigManager configManager;

    @Getter private IconFactory iconFactory;
    @Getter private OrderFactory orderFactory;
    @Getter private ItemFactory itemFactory;
    @Getter private MergePathFactory mergePathFactory;
//    @Getter private ConsumableItemFactory consumableItemFactory;
//    @Getter private ProducerFactory producerFactory;

    @Getter private GUISettingsManager guiSettingsManager;
    @Getter private GUIManager guiManager;
    @Getter private ItemsManager itemsManager;
//    @Getter private ItemsFileManager itemsFileManager;
//    @Getter private ProducersFileManager producersFileManager;
//    @Getter private MergePathsManager mergePathsManager;
//    @Getter private UpdateManager updateManager;

    @Override
    public void onEnable() {
        saveDefaultConfig();

        playerCache = new PlayerCache(Bukkit.getServer().getOfflinePlayers());
        messageManager = new MessageManager(this);
        customLogger = new CustomLogger(this);
        initiateFactories();
        initiateManagers();

        //Data setup
        dataManager = new DataManager(this);

        try {
            dataManager.initialise(this);
        } catch (IOException e) {
            customLogger.logToFile(e, messageManager.get(Message.MAJORDATAERROR));
            Bukkit.getPluginManager().disablePlugin(this);
            return;
        }

        registerHooks();
        registerListeners();
        registerCommands();

        // TODO:
//        updateManager = new UpdateManager(this, 125077);
//        updateManager.updateAlert(Bukkit.getConsoleSender());
//        new Metrics(this, 28832);
    }

    @Override
    public void onDisable() {
        guiManager.closeAll();

        if (dataManager == null) return;

        //Save player data
        dataManager.saveAll();

        if (dataManager.getDatabase() != null) dataManager.getDatabase().disconnect();
    }

    private void registerHooks() {
        if (getServer().getPluginManager().getPlugin("PlaceholderAPI") != null) {
            new PlaceHolderAPIHook(this).register();
            Utils.consoleMsg(messageManager.get(Message.HOOKEDPLACEHOLDERAPI));
        }
    }

    private void registerListeners() {
        getServer().getPluginManager().registerEvents(new ConnectListener(this), this);
        getServer().getPluginManager().registerEvents(new GUIListener(this), this);
    }

    private void initiateFactories() {
        iconFactory = new IconFactory(this);
        itemFactory = new ItemFactory(this);
        mergePathFactory = new MergePathFactory(this);
        orderFactory = new OrderFactory();
    }

    private void initiateManagers() {
        configManager = new ConfigManager(this);
        itemsManager = new ItemsManager();

        if (!createItems()) {
            Bukkit.getPluginManager().disablePlugin(this);
            return;
        }

//        mergePathsManager.validateMergePaths(this, Bukkit.getConsoleSender());
        itemsManager.setStarterProducer(configManager.getString(ConfigPath.STARTERPRODUCER));
        guiSettingsManager = new GUISettingsManager(this);
        guiManager = new GUIManager();
    }

    private void registerCommands() {
        getCommand("amerge").setExecutor(new AdminCmd(this));
        getCommand("merge").setExecutor(new PlayerCmd(this));
    }

    private boolean createItems() {
        if (!checkDirectory()) return false;

        File folder = new File(getDataFolder(), "systems");
        checkEmptyDirectory(folder);

        for (File file : folder.listFiles()) {

            //TOOD: remove
            Utils.consoleMsg(ChatColor.GREEN + "Creating " + file.getName());

            if (file.getName().endsWith(".yml")) new SystemFileLoader(this, file.getName());
        }

        return true;
    }

    private boolean checkDirectory() {
        if (Files.isDirectory(Paths.get(getDataFolder() + File.separator + "systems"))) return true;

        try {
            Files.createDirectories(Paths.get(getDataFolder() + File.separator + "systems"));
        } catch (IOException e) {
            customLogger.logToFile(e, messageManager.get(Message.SYSTEMSFOLDERERROR));
            return false;
        }

        return true;
    }

    private void checkEmptyDirectory(File folder) {
        if (folder.listFiles().length > 0) return;

        File exampleFile = new File(folder + File.separator + "system1.yml");
        if (!exampleFile.exists()) saveResource("systems" + File.separator + "system1.yml", false);

        File exampleFileTwo = new File(folder + File.separator + "system_example2.yml");
        if (!exampleFileTwo.exists()) saveResource("systems" + File.separator + "system_example2.yml", false);
    }
}
