package me.soapiee.merger.utils.files;

import me.soapiee.merger.Merger;
import me.soapiee.merger.functionality.items.Item;
import me.soapiee.merger.functionality.items.ItemsManager;
import me.soapiee.merger.functionality.items.consume.ConsumableItem;
import me.soapiee.merger.functionality.items.ItemFactory;
import me.soapiee.merger.functionality.items.mergeable.MergePath;
import me.soapiee.merger.functionality.items.mergeable.MergePathFactory;
import me.soapiee.merger.functionality.items.mergeable.MergeableItem;
import me.soapiee.merger.functionality.items.producing.Producer;
import me.soapiee.merger.utils.language.Message;
import me.soapiee.merger.utils.language.MessageManager;
import me.soapiee.merger.utils.*;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.util.ArrayList;

public class SystemFileLoader implements FileLoader {

    private final Merger main;
    private final CustomLogger customLogger;
    private final MessageManager messageManager;
    private final ConfigManager configManager;
    private final ItemsManager itemsManager;

    private final ItemFactory itemFactory;
    private final MergePathFactory mergePathFactory;

    private final String fileName;
    private final File file;
    private final YamlConfiguration config;


    public SystemFileLoader(Merger main, String fileName) {
        this.main = main;
        customLogger = main.getCustomLogger();
        messageManager = main.getMessageManager();
        configManager = main.getConfigManager();
        itemsManager = main.getItemsManager();

        itemFactory = main.getItemFactory();
        mergePathFactory = main.getMergePathFactory();

        this.fileName = fileName;
        file = new File(main.getDataFolder(), "systems/" + fileName);
        config = new YamlConfiguration();

        load(Bukkit.getConsoleSender());
    }

    @Override
    public boolean load(CommandSender sender) {
        if (!file.exists()) main.saveResource("systems" + File.separator + fileName, false);

        try {
            config.load(file);
        } catch (Exception ex) {
            if (sender != null) {
                //TOOD:
//                customLogger.logToPlayer(sender, ex, get(Message.RELOADERROR));
                ex.printStackTrace();
            }
        }

        return read(sender);
    }

    @Override
    public boolean read(CommandSender sender) {

        //Setup Mergeable Items
        ArrayList<MergeableItem> mergerItems = getMergeItems(sender);

        //Setup Consumable Items
        ArrayList<ConsumableItem> consumableItems = getConsumableItems(sender);

        //Setup Merge Paths
        ArrayList<MergePath> mergePaths = getMergePaths(sender, mergerItems, consumableItems);
        if (mergePaths.isEmpty()) {
            customLogger.logToPlayer(sender, null, messageManager.getWithPlaceholder(Message.INVALIDMERGEPATH, fileName));
            return false;
        }

        //Setup Producer
        Producer producer = getProducer(sender, mergerItems, consumableItems);

        return producer != null;
    }

    @Override
    public void save() {

    }

    private ArrayList<MergeableItem> getMergeItems(CommandSender sender) {
        ArrayList<MergeableItem> mergerItems = new ArrayList<>();

        ConfigurationSection section = config.getConfigurationSection(ConfigPath.MERGE_ITEMS_LIST.getPath());
        if (section == null || section.getKeys(false).isEmpty()) return mergerItems;

        for (String itemID : section.getKeys(false)) {
            MergeableItem mergableItem = itemFactory.createMergeableItem(itemID, config, sender);

            itemsManager.registerMergableItem(mergableItem);
            mergerItems.add(mergableItem);

//            Utils.consoleMsg("&3Merge item created: " + mergableItem.getIdentifier());
        }

        return mergerItems;
    }

    private ArrayList<ConsumableItem> getConsumableItems(CommandSender sender) {
        ArrayList<ConsumableItem> consumableItems = new ArrayList<>();

        ConfigurationSection section = config.getConfigurationSection(ConfigPath.CONSUMABLE_ITEMS_LIST.getPath());
        if (section == null || section.getKeys(false).isEmpty()) return consumableItems;

        for (String itemID : section.getKeys(false)) {
            ConsumableItem consumableItem = itemFactory.createConsumableItem(itemID, config, sender);

            itemsManager.registerConsumableItem(consumableItem);
            consumableItems.add(consumableItem);

//            Utils.consoleMsg("&3Consume item created: " + consumableItem.getIdentifier());
        }

        return consumableItems;
    }

    private ArrayList<MergePath> getMergePaths(CommandSender sender, ArrayList<MergeableItem> mergerItems, ArrayList<ConsumableItem> consumableItems) {
        ArrayList<MergePath> mergePaths = new ArrayList<>();

        ConfigurationSection section = config.getConfigurationSection(ConfigPath.MERGE_PATHS_LIST.getPath());
        if (section == null || section.getKeys(false).isEmpty()) return mergePaths;

        for (String id : section.getKeys(false)) {
            MergePath path = mergePathFactory.createMergePath(id, config, sender, mergerItems, consumableItems);

            if (path == null) continue;

            if (configManager.isDebugMode()) {
                customLogger.logToPlayer(sender, null, messageManager.getWithPlaceholder(Message.MERGEPATHCREATED, id, path.getAllItems()));
            }

            itemsManager.registerMergePath(path);
            mergePaths.add(path);

//            Utils.consoleMsg("&3Pathway created: " + id);
        }

        return mergePaths;
    }

    private Producer getProducer(CommandSender sender, ArrayList<MergeableItem> mergerItems, ArrayList<ConsumableItem> consumableItems) {
        ArrayList<Item> allItems = new ArrayList<>();
        allItems.addAll(consumableItems);
        allItems.addAll(mergerItems);

        Producer producer = itemFactory.createProducerItem(fileName, config, sender, allItems);

        if (producer != null) itemsManager.registerProducer(producer);

        return producer;
    }
}
