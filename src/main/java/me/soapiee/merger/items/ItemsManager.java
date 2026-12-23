package me.soapiee.merger.items;

import lombok.Getter;
import me.soapiee.merger.items.consume.ConsumableItem;
import me.soapiee.merger.items.mergeable.MergePath;
import me.soapiee.merger.items.mergeable.MergeableItem;
import me.soapiee.merger.items.producing.Producer;
import me.soapiee.merger.utils.Utils;

import java.util.HashSet;
import java.util.Set;

public class ItemsManager {

    @Getter private final HashSet<Producer> producers = new HashSet<>();
    private final HashSet<MergeableItem> mergableItems = new HashSet<>();
    private final HashSet<ConsumableItem> consumableItems = new HashSet<>();
    private final Set<MergePath> mergePaths = new HashSet<>();
    @Getter private Producer starterProducer;

    public ItemsManager() {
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

        //TODO: Throw error
        if (producers.isEmpty()) {
            Utils.consoleMsg("&cNo producers have been created");
            return;
        }

        if (producer == null) producer = producers.iterator().next();

        starterProducer = producer;

        //TODO: Remove msg
        Utils.consoleMsg("&cStarter producer set to " + starterProducer.getIdentifier());
    }

}
