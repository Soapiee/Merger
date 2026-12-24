package me.soapiee.merger.functionality.items;

import me.soapiee.merger.Merger;
import me.soapiee.merger.functionality.IconFactory;
import me.soapiee.merger.functionality.gui.core.Icon;
import me.soapiee.merger.functionality.items.consume.ConsumableItem;
import me.soapiee.merger.functionality.items.mergeable.MergeableItem;
import me.soapiee.merger.functionality.items.producing.Producer;
import me.soapiee.merger.utils.files.ConfigPath;
import me.soapiee.merger.utils.language.Message;
import me.soapiee.merger.utils.language.MessageManager;
import me.soapiee.merger.utils.*;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ItemFactory {

    private final CustomLogger customLogger;
    private final MessageManager messageManager;
    private final IconFactory iconFactory;

    public ItemFactory(Merger main) {
        customLogger = main.getCustomLogger();
        messageManager = main.getMessageManager();
        iconFactory = main.getIconFactory();
    }

    public MergeableItem createMergeableItem(String id, FileConfiguration config, CommandSender sender) {
        return new MergeableItem(id, iconFactory.createIcon(config, getMergeablePath(id), sender));
    }

    public ConsumableItem createConsumableItem(String id, FileConfiguration config, CommandSender sender) {
        return new ConsumableItem(id, iconFactory.createIcon(config, getConsumablePath(id), sender));
    }

    public Producer createProducerItem(String fileName, FileConfiguration config, CommandSender sender, ArrayList<Item> createdItems) {
        String id = validateID(fileName, config, sender);
        if (id == null) return null;

        ProbabilityCollection<Item> producerItems = createItemsList(id, config, sender, createdItems);
        if (producerItems.isEmpty()) return null;

        Icon icon = iconFactory.createIcon(config, ConfigPath.PRODUCER_ICON.getPath(), sender);
        Icon upgradeIcon = iconFactory.createIcon(config, ConfigPath.PRODUCER_UPGRADE_ICON.getPath(), sender);

        Map<String, Object> data = getVariables(fileName, config, sender, producerItems);

        return new Producer(id, icon, upgradeIcon, data);
    }

    private String getMergeablePath(String id) {
        return ConfigPath.MERGE_ITEM.getPath().replace("{item}", id);
    }

    private String getConsumablePath(String id) {
        return ConfigPath.CONSUMABLE_ITEM.getPath().replace("{item}", id);
    }

    private ProbabilityCollection<Item> createItemsList(String producerID, FileConfiguration config, CommandSender sender, ArrayList<Item> items) {
        List<String> rawProducerItems = getProducerItems(config, ConfigPath.PRODUCER_ITEMS.getPath());
        ProbabilityCollection<Item> list = new ProbabilityCollection<>();

//        if (rawProducerItems.isEmpty()) {
//            customLogger.logToPlayer(sender, null, messageManager.getWithPlaceholder(Message.INVALIDPRODUCERITEM, producerID));
//            return list;
//        }

        for (String rawString : rawProducerItems) {
            String[] split = rawString.split(";");

            Item producerItem = null;

            for (Item item : items) {
                if (item.getIdentifier().equalsIgnoreCase(split[0])) {
                    producerItem = item;
                    break;
                }
            }

            if (producerItem == null) {
                customLogger.logToPlayer(sender, null, messageManager.getWithPlaceholder(Message.INVALIDPRODUCERITEM, producerID, rawString));
                continue;
            }

            int probability = getProbability(split[1], producerID, sender);
            if (probability < 0) continue;

            list.add(producerItem, probability);
        }

        if (list.isEmpty())
            customLogger.logToPlayer(sender, null, messageManager.getWithPlaceholder(Message.INVALIDPRODUCERITEMS, producerID));

        return list;
    }

    private Map<String, Object> getVariables(String fileName, FileConfiguration config, CommandSender sender, ProbabilityCollection<Item> producerItems) {
        Map<String, Object> data = new HashMap<>();

        data.put("overHeatCount", validateOverheatCount(fileName, config, sender));
        data.put("overHeatCooldown", validateOverheatCooldown(fileName, config, sender));
        data.put("maxUses", validateMaxUses(fileName, config, sender));
        data.put("producerItems", producerItems);
        data.put("upgradeCost", validateUpgradeCost(fileName, config, sender));

        return data;
    }

    private String validateID(String fileName, FileConfiguration config, CommandSender sender) {
        String def = (String) ConfigPath.PRODUCER_NAME.getDefaultValue();
        String path = ConfigPath.PRODUCER_NAME.getPath();
        String input = config.getString(path, def);

        if (input == null)
            customLogger.logToPlayer(sender, null, messageManager.getWithPlaceholder(Message.INVALIDPRODUCERNAME, fileName));

        return input;
    }

    private double validateUpgradeCost(String fileName, FileConfiguration config, CommandSender sender) {
        String def = (String) ConfigPath.PRODUCER_UPGRADE_COST.getDefaultValue();
        String path = ConfigPath.PRODUCER_UPGRADE_COST.getPath();
        String input = config.getString(path, def);
        int cost;

        try {
            cost = Integer.parseInt(input);
        } catch (NumberFormatException ex) {
            cost = Integer.parseInt(def);
            customLogger.logToPlayer(sender, null, messageManager.getWithPlaceholder(Message.INVALIDPRODUCERUPGRADE_COST, fileName));
        }

        return cost;
    }

    private int validateOverheatCount(String fileName, FileConfiguration config, CommandSender sender) {
        String def = (String) ConfigPath.PRODUCER_OVERHEAT_COUNT.getDefaultValue();
        String path = ConfigPath.PRODUCER_OVERHEAT_COUNT.getPath();
        String input = config.getString(path, def);
        int count;

        try {
            count = Integer.parseInt(input);
        } catch (NumberFormatException ex) {
            count = Integer.parseInt(def);
            customLogger.logToPlayer(sender, null, messageManager.getWithPlaceholder(Message.INVALIDPRODUCEROVERHEAT_COUNT, fileName));
        }

        return count;
    }

    private int validateOverheatCooldown(String fileName, FileConfiguration config, CommandSender sender) {
        String def = (String) ConfigPath.PRODUCER_OVERHEAT_COOLDOWN.getDefaultValue();
        String path = ConfigPath.PRODUCER_OVERHEAT_COOLDOWN.getPath();
        String input = config.getString(path, def);
        int cooldown;

        try {
            cooldown = Integer.parseInt(input);
        } catch (NumberFormatException ex) {
            cooldown = Integer.parseInt(def);
            customLogger.logToPlayer(sender, null, messageManager.getWithPlaceholder(Message.INVALIDPRODUCEROVERHEAT_COOLDOWN, fileName));
        }

        return cooldown;
    }

    private int validateMaxUses(String fileName, FileConfiguration config, CommandSender sender) {
        String def = (String) ConfigPath.PRODUCER_MAX.getDefaultValue();
        String path = ConfigPath.PRODUCER_MAX.getPath();
        String input = config.getString(path, def);
        int maxUses;

        try {
            maxUses = Integer.parseInt(input);
        } catch (NumberFormatException ex) {
            maxUses = Integer.parseInt(def);
            customLogger.logToPlayer(sender, null, messageManager.getWithPlaceholder(Message.INVALIDPRODUCERMAX, fileName));
        }

        return maxUses;
    }

    private List<String> getProducerItems(FileConfiguration config, String path) {
        return (config.isList(path) ? config.getStringList(path) : new ArrayList<>());
    }

    private int getProbability(String rawProbability, String producerID, CommandSender sender) {
        int probability;

        try {
            probability = Integer.parseInt(rawProbability);
        } catch (NumberFormatException ex) {
            probability = -1;
            customLogger.logToPlayer(sender, null, messageManager.getWithPlaceholder(Message.INVALIDPRODUCERPROBABILITY, producerID));
        }

        return probability;
    }
}
