package me.soapiee.merger.items;

import me.soapiee.merger.Merger;
import me.soapiee.merger.factories.IconFactory;
import me.soapiee.merger.factories.ProducerFactory;
import me.soapiee.merger.items.mergeable.MergableItem;
import me.soapiee.merger.items.mergeable.MergeItemFactory;
import me.soapiee.merger.utils.ConfigPath;
import me.soapiee.merger.utils.CustomLogger;
import me.soapiee.merger.utils.FileLoader;
import me.soapiee.merger.utils.MessageManager;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.util.ArrayList;

public class SystemFileLoader implements FileLoader {

    private final Merger main;
    private final CustomLogger customLogger;
    private final MessageManager messageManager;
    private final ItemsManager itemsManager;

    private final MergeItemFactory mergeItemFactory;
    //    private final ConsumableItemFactory consumableItemFactory;
    private final ProducerFactory producerFactory;
    private final IconFactory iconFactory;

    private final File file;
    private final YamlConfiguration config;


    public SystemFileLoader(Merger main, String fileName) {
        this.main = main;
        customLogger = main.getCustomLogger();
        messageManager = main.getMessageManager();
        itemsManager = main.getItemsManager();
        mergeItemFactory = main.getMergeItemFactory();
        producerFactory = main.getProducerFactory();
        iconFactory = main.getIconFactory();

        file = new File(main.getDataFolder(), fileName + ".yml");
        config = new YamlConfiguration();

        load(Bukkit.getConsoleSender());
    }

    @Override
    public boolean load(CommandSender sender) {
        return true;
    }

    @Override
    public boolean read(CommandSender sender) {

        //Setup Mergeable Items
        ArrayList<MergableItem> mergerItems = new ArrayList<>();
        //TODO: Add to own method, unsure if I need an arraylist for these
        for (String itemID : config.getConfigurationSection(ConfigPath.MERGE_ITEMS_LIST.getPath()).getKeys(false)) {
            MergableItem mergableItem = mergeItemFactory.createItem(itemID, config, sender);
            itemsManager.registerMergableItem(mergableItem);
            mergerItems.add(mergableItem);
        }

        //Setup Merge Paths
        //Setup Consumable Items
        //Setup Producer

        return true;
    }

    @Override
    public void save() {

    }

//    public MergePath getMergePaths(CommandSender sender) {}
}
