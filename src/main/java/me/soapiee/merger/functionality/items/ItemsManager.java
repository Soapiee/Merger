package me.soapiee.merger.functionality.items;

import lombok.Getter;
import me.soapiee.merger.Merger;
import me.soapiee.merger.functionality.items.consume.ConsumableItem;
import me.soapiee.merger.functionality.items.mergeable.MergePath;
import me.soapiee.merger.functionality.items.mergeable.MergeableItem;
import me.soapiee.merger.functionality.items.producing.Producer;
import me.soapiee.merger.utils.CustomLogger;
import me.soapiee.merger.utils.language.Message;
import me.soapiee.merger.utils.language.MessageManager;
import org.bukkit.Bukkit;

import java.util.HashSet;
import java.util.Set;

public class ItemsManager {

    private final CustomLogger logger;
    private final MessageManager messageManager;
    private final boolean debugMode;

    @Getter private final HashSet<Producer> producers = new HashSet<>();
    private final HashSet<MergeableItem> mergableItems = new HashSet<>();
    private final HashSet<ConsumableItem> consumableItems = new HashSet<>();
    private final Set<MergePath> mergePaths = new HashSet<>();
    @Getter private Producer starterProducer;

    public ItemsManager(Merger main) {
        logger = main.getCustomLogger();
        messageManager = main.getMessageManager();
        debugMode = main.getConfigManager().isDebugMode();
    }

    public int getProducerCount() {
        return producers.size();
    }

    public boolean isProducer(String rawIdentifier) {
        for (Producer producer : producers) {
            if (producer.getIdentifier().equalsIgnoreCase(rawIdentifier)) {
                return true;
            }
        }

        return false;
    }

    public boolean isMergableItem(String rawIdentifier) {
        for (MergeableItem item : mergableItems) {
            if (item.getIdentifier().equalsIgnoreCase(rawIdentifier)) {
                return true;
            }
        }

        return false;
    }

    public MergeableItem getMergableItem(String identifier) {
        for (MergeableItem item : mergableItems) {
            if (item.getIdentifier().equalsIgnoreCase(identifier)) {
                return item;
            }
        }

        return null;
    }

    public boolean isConsumableItem(String rawIdentifier) {
        for (ConsumableItem item : consumableItems) {
            if (item.getIdentifier().equalsIgnoreCase(rawIdentifier)) {
                return true;
            }
        }

        return false;
    }

    public ConsumableItem getConsumableItem(String identifier) {
        for (ConsumableItem item : consumableItems) {
            if (item.getIdentifier().equalsIgnoreCase(identifier)) {
                return item;
            }
        }

        return null;
    }

    public Producer getProducer(String identifier) {
        for (Producer producer : producers) {
            if (producer.getIdentifier().equalsIgnoreCase(identifier)) {
                return producer;
            }
        }

        return null;
    }

    public void registerProducer(Producer producer) {
        producers.add(producer);
    }

    public void registerMergableItem(MergeableItem mergabletem) {
        mergableItems.add(mergabletem);

    }

    public void registerConsumableItem(ConsumableItem consumableItem) {
        consumableItems.add(consumableItem);
    }

    public void registerMergePath(MergePath mergePath) {
        mergePaths.add(mergePath);
    }

    public void setStarterProducer(String string) {
        Producer producer = getProducer(string);

        if (producers.isEmpty()) {
            logger.logToPlayer(Bukkit.getConsoleSender(), null, messageManager.get(Message.NULLPRODUCERS));
            return;
        }

        if (producer == null) producer = producers.iterator().next();

        starterProducer = producer;

        if (debugMode) logger.logToPlayer(Bukkit.getConsoleSender(), null, messageManager.getWithPlaceholder(Message.STARTERPRODUCER, starterProducer.getIdentifier()));
    }

}
