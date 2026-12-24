package me.soapiee.merger.functionality.items.mergeable;

import me.soapiee.merger.Merger;
import me.soapiee.merger.functionality.items.Item;
import me.soapiee.merger.functionality.items.consume.ConsumableItem;
import me.soapiee.merger.utils.files.ConfigPath;
import me.soapiee.merger.utils.CustomLogger;
import me.soapiee.merger.utils.language.MessageManager;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;

import java.util.ArrayList;
import java.util.List;

public class MergePathFactory {

    private final CustomLogger customLogger;
    private final MessageManager messageManager;

    public MergePathFactory(Merger main) {
        customLogger = main.getCustomLogger();
        messageManager = main.getMessageManager();
    }

    public MergePath createMergePath(String id, FileConfiguration file, CommandSender sender, ArrayList<MergeableItem> mergerItems, ArrayList<ConsumableItem> consumableItems) {
        ArrayList<Item> items = validateItems(file.getStringList(getPath(id)), sender, mergerItems, consumableItems);

        if (items.isEmpty()) {
            //TODO:
            sender.sendMessage(ChatColor.RED + "Merge Path Error: Pathway contains no valid items");
            return null;
        }

        return new MergePath(items);
    }

    private String getPath(String id) {
        return ConfigPath.MERGE_PATH.getPath().replace("{id}", id);
    }

    private ArrayList<Item> validateItems(List<String> rawList, CommandSender sender, ArrayList<MergeableItem> mergerItems, ArrayList<ConsumableItem> consumableItems) {
        ArrayList<Item> items = new ArrayList<>();

        for (String rawString : rawList) {
            Item validatedItem = findItemMatch(rawString, mergerItems, consumableItems);

            if (validatedItem == null) {
                //TODO:
                sender.sendMessage(ChatColor.RED + "Merge Path Error: Could not find item called \"" + ChatColor.YELLOW + rawString + "\"");
                continue;
            }

            items.add(validatedItem);
        }

        return items;
    }

    private Item findItemMatch(String configString, ArrayList<MergeableItem> mergerItems, ArrayList<ConsumableItem> consumableItems) {
        Item validatedItem = findMergeableItem(configString, mergerItems);

        return validatedItem != null ? validatedItem : findConsumableItem(configString, consumableItems);
    }

    private Item findMergeableItem(String configString, ArrayList<MergeableItem> mergerItems) {
        Item validatedItem = null;

        if (!mergerItems.isEmpty()) {
            for (MergeableItem mergeableItem : mergerItems) {
                if (mergeableItem.getIdentifier().equals(configString)) {
                    validatedItem = mergeableItem;
                    break;
                }
            }
        }

        return validatedItem;
    }

    private Item findConsumableItem(String configString, ArrayList<ConsumableItem> consumableItems) {
        Item validatedItem = null;

        if (!consumableItems.isEmpty()) {
            for (ConsumableItem consumableItem : consumableItems) {
                if (consumableItem.getIdentifier().equals(configString)) {
                    validatedItem = consumableItem;
                    break;
                }
            }
        }

        return validatedItem;
    }
}
