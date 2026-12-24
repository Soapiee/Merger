package me.soapiee.merger.commands.adminCmds;

import lombok.Getter;
import me.soapiee.merger.Merger;
import me.soapiee.merger.utils.BukkitExecutor;
import me.soapiee.merger.data.PlayerData;
import me.soapiee.merger.functionality.energy.EnergyChangeResult;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;

import java.util.ArrayList;
import java.util.List;

public class EnergySub extends AbstractAdminSub {

    @Getter private final String IDENTIFIER = "energy";

    public EnergySub(Merger main) {
        super(main, "merger.admin", 3, 4);
    }

    //TODO:
    // New cmd: adminmerger energy add <player> <amount>
    // New cmd: adminmerger energy remove <player> <amount>
    // New cmd: adminmerger energy view <player>

    // /adminmerger give <player> <amount>
    @Override
    public void execute(CommandSender sender, String label, String[] args) {
        if (!checkRequirements(sender, args, label)) return;

        OfflinePlayer player = getTarget(sender, args[1]);
        if (player == null) return;

        if (!validateArgs(sender, label, args)) return;

        int amount = getValue(sender, args[2]);
        if (amount <= 0) return;

        playerDataManager.getOrLoad(player)
                .thenAcceptAsync(playerData -> {
                    switch (args[1]) {
                        case "give":
                            addEnergy(sender, playerData, amount);
                            break;
                        case "take":
                            removeEnergy(sender, playerData, amount);
                            break;
                        case "view":
                            viewEnergy(sender, playerData);
                            break;
                    }

                }, BukkitExecutor.sync(main))

                .exceptionally(error -> {
                    logError(sender, error, player.getName());
                    return null;
                });
    }

    private boolean validateArgs(CommandSender sender, String label, String[] args) {
        if (args.length == 3 && !args[1].equalsIgnoreCase("view")) {
//            sendMessage(sender, messageManager.getWithPlaceholder(Message.ENERGYHELPCMD, label));
            return false;
        }

        if (args.length == 4 && !args[1].equalsIgnoreCase("add") && (!args[1].equalsIgnoreCase("remove"))) {
//            sendMessage(sender, messageManager.getWithPlaceholder(Message.ENERGYHELPCMD, label));
            return false;
        }

        return true;
    }

    private void addEnergy(CommandSender sender, PlayerData playerData, int amount) {
        EnergyChangeResult result = playerData.addEnergy(amount);

        //TODO:
        switch (result) {
            case ENERGY_ADDED_SUCCESS:
//                sendMessage(sender, messageManager.getWithPlaceholder(Message.ENERGYADDED, playerData.getEnergy()));
//                sendAdminUpdateMsg(sender, playerData.getPlayer(), Message.PLAYERENERGYADDED);
                break;
            case ENERGY_ADDED_FAIL:
//                sendMessage(sender, messageManager.getWithPlaceholder(Message.ENERGYADDEDERROR, amount));
        }
    }
    private void removeEnergy(CommandSender sender, PlayerData playerData, int amount) {
        EnergyChangeResult result = playerData.addEnergy(amount);

        //TODO:
        switch (result) {
            case ENERGY_ADDED_SUCCESS:
//                sendMessage(sender, messageManager.getWithPlaceholder(Message.ENERGYADDED, playerData.getEnergy()));
//                sendAdminUpdateMsg(sender, playerData.getPlayer(), Message.PLAYERENERGYADDED);
                break;
            case ENERGY_ADDED_FAIL:
//                sendMessage(sender, messageManager.getWithPlaceholder(Message.ENERGYADDEDERROR, amount));
        }
    }

    private void viewEnergy(CommandSender sender, PlayerData playerData) {
//        sendMessage(sender, messageManager.getWithPlaceholder(Message.VIEWENERGY, playerData.getEnergy()));
    }

    @Override
    public List<String> getTabCompletions(String[] args) {
        return new ArrayList<>();
    }
}
