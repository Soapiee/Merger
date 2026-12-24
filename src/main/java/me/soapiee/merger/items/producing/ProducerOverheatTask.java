package me.soapiee.merger.items.producing;

import lombok.Getter;
import me.soapiee.merger.Merger;
import me.soapiee.merger.gui.buttons.ProducerButton;
import me.soapiee.merger.utils.Utils;
import org.bukkit.scheduler.BukkitRunnable;

public class ProducerOverheatTask extends BukkitRunnable {

    private final ProducerButton producerButton;
    @Getter private long timeRemaining;

    public ProducerOverheatTask(Merger main, ProducerButton producerButton, long delay) {
        this.producerButton = producerButton;
        timeRemaining = delay;
        runTaskTimer(main, 20L, 20L);
    }

    @Override
    public void run() {
        timeRemaining--;

        if (timeRemaining <= 0) {
            producerButton.resetOverHeating();
            this.cancel();
        }
    }
}
