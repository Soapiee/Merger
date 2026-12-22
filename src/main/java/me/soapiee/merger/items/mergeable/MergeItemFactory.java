package me.soapiee.merger.items.mergeable;

import me.soapiee.merger.Merger;
import me.soapiee.merger.factories.IconFactory;
import me.soapiee.merger.utils.ConfigPath;
import me.soapiee.merger.utils.CustomLogger;
import me.soapiee.merger.utils.MessageManager;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;

public class MergeItemFactory {

    private final CustomLogger customLogger;
    private final MessageManager messageManager;
    private final IconFactory iconFactory;

    public MergeItemFactory(Merger main) {
        customLogger = main.getCustomLogger();
        messageManager = main.getMessageManager();
        iconFactory = main.getIconFactory();
    }

    public MergableItem createItem(String id, FileConfiguration file, CommandSender sender) {
        return new MergableItem(id, iconFactory.createIcon(file, getPath(id), sender));
    }

    private String getPath(String id) {
        return ConfigPath.MERGE_ITEM.getPath().replace("{item}", id);
    }
}
