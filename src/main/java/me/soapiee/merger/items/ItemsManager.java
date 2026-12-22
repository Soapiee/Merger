package me.soapiee.merger.items;

import lombok.Getter;
import me.soapiee.merger.items.mergeable.MergableItem;
import me.soapiee.merger.items.producing.Producer;
import me.soapiee.merger.items.consume.ConsumableItem;
import me.soapiee.merger.utils.Utils;

import java.util.HashSet;

public class ItemsManager {

    @Getter private final HashSet<Producer> producers = new HashSet<>();
    private final HashSet<MergableItem> mergableItems = new HashSet<>();
    private final HashSet<ConsumableItem> consumableItems = new HashSet<>();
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
        for (MergableItem item : mergableItems) {
            if (item.getIdentifier().equalsIgnoreCase(rawIdentifier)) {
                return true;
            }
        }

        return false;
    }

    public MergableItem getMergableItem(String identifier) {
        for (MergableItem item : mergableItems) {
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

    public void registerMergableItem(MergableItem mergabletem) {
        mergableItems.add(mergabletem);

    }

    public void registerConsumableItem(ConsumableItem consumableItem) {
        consumableItems.add(consumableItem);
    }

    public void setStarterProducer(String string) {
        Producer producer = getProducer(string);
        if (producer == null) producer = producers.iterator().next();

        starterProducer = producer;

        //TODO: Remove msg
        Utils.consoleMsg("&cStarter producer set to " + starterProducer.getIdentifier());
    }

}
