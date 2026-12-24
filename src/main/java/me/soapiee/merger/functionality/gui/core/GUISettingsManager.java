package me.soapiee.merger.functionality.gui.core;

import me.soapiee.merger.Merger;
import me.soapiee.merger.functionality.gui.pages.PageType;
import me.soapiee.merger.functionality.IconFactory;
import me.soapiee.merger.functionality.gui.pages.PageSettings;
import me.soapiee.merger.functionality.gui.pages.game.GamePageSettings;
import me.soapiee.merger.functionality.gui.pages.order.OrderPageSettings;
import me.soapiee.merger.functionality.gui.pages.upgrade.UpgradePageSettings;

import java.util.HashMap;
import java.util.Map;

public class GUISettingsManager {

    private final Map<PageType, PageSettings> pageSettings = new HashMap<>();

    public GUISettingsManager(Merger main){
        IconFactory iconFactory = main.getIconFactory();
        addSettings(PageType.GAME_PAGE, new GamePageSettings(main, iconFactory));
        addSettings(PageType.UPGRADE_PAGE, new UpgradePageSettings(main, iconFactory));

        //TODO: Move to orders module
        addSettings(PageType.ORDER_PAGE, new OrderPageSettings(main, iconFactory));
    }

    public PageSettings getPageSettings(PageType page){
        return pageSettings.get(page);
    }

    public void addSettings(PageType page, PageSettings settings){
        pageSettings.put(page, settings);
    }
}
