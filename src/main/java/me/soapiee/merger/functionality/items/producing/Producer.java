package me.soapiee.merger.functionality.items.producing;

import lombok.Getter;
import me.soapiee.merger.functionality.gui.core.Icon;
import me.soapiee.merger.functionality.items.Item;
import me.soapiee.merger.utils.ProbabilityCollection;

import java.util.Map;

public class Producer extends Item {

    @Getter private final ProbabilityCollection<Item> producedItems;
    @Getter private final int overHeatCount;
    @Getter private final int overHeatCooldown;
    @Getter private final int maxUses;
    @Getter private final double upgradeCost;
    @Getter private final Icon upgradeIcon;

    public Producer(String identifier, Icon icon, Icon updgradeIcon, Map<String, Object> data) {
        super(identifier, icon);
        this.upgradeIcon = updgradeIcon;
        this.overHeatCount = (int) data.get("overHeatCount");
        this.overHeatCooldown = (int) data.get("overHeatCooldown");
        this.maxUses = (int) data.get("maxUses");
        this.producedItems = (ProbabilityCollection<Item>) data.get("producerItems");
        this.upgradeCost = (double) data.get("upgradeCost");;
    }

    public Item produce() {
        return producedItems.get();
    }
}
