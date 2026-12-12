package dev.constantiamtab.commands;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.constantiamtab.modules.ConstantiamTab;
import dev.constantiamtab.util.JoinYearCache;
import dev.constantiamtab.util.YearColors;
import meteordevelopment.meteorclient.commands.Command;
import meteordevelopment.meteorclient.systems.modules.Modules;
import meteordevelopment.meteorclient.utils.player.ChatUtils;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

public class ConstantiamTabCommand extends Command {
    public ConstantiamTabCommand() {
        super("constantiam-tab", "Shows the year and play time colours, and how many players are saved.");
    }

    @Override
    public void build(LiteralArgumentBuilder<ClientSuggestionProvider> builder) {
        builder.then(literal("refetch").executes(context -> {
            Modules.get().get(ConstantiamTab.class).refetchFriends();
            return SINGLE_SUCCESS;
        }));

        builder.executes(context -> {
            MutableComponent legend = Component.empty();
            for (int year = YearColors.FIRST_YEAR; year <= YearColors.LAST_YEAR; year++) {
                legend.append(Component.literal(year + " ").withColor(YearColors.of(year)));
            }
            ChatUtils.sendMsg(Component.literal("Remembered players: " + JoinYearCache.size() + ", saved in " + JoinYearCache.file().getFileName() + ". ").append(legend));

            MutableComponent days = Component.literal("Play time: ");
            for (int step : YearColors.DAY_STEPS) {
                days.append(Component.literal(step + "d+ ").withColor(YearColors.ofDays(step)));
            }
            ChatUtils.sendMsg(days);
            return SINGLE_SUCCESS;
        });
    }
}
