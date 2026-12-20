package me.soapiee.merger.logic;

import me.soapiee.merger.Merger;
import me.soapiee.merger.factories.IconFactory;
import me.soapiee.merger.factories.ProducerFactory;
import me.soapiee.merger.utils.CustomLogger;
import me.soapiee.merger.utils.FileLoader;
import me.soapiee.merger.utils.MessageManager;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;

public class SystemFileLoader implements FileLoader {

    private final Merger main;
    private final CustomLogger customLogger;
    private final MessageManager messageManager;
    private final ProducerFactory producerFactory;
    private final IconFactory iconFactory;
    private final ItemsManager itemsManager;

    private final File file;
    private final YamlConfiguration config;


    public SystemFileLoader(Merger main, String fileName) {
        this.main = main;
        customLogger = main.getCustomLogger();
        messageManager = main.getMessageManager();
        itemsManager = main.getItemsManager();
        producerFactory = main.getProducerFactory();
        iconFactory = main.getIconFactory();

//        file = new File(main.getDataFolder(), "producers.yml");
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
        return true;
    }

    @Override
    public void save() {

    }

//    public MergePath getMergePaths(CommandSender sender) {}
}
