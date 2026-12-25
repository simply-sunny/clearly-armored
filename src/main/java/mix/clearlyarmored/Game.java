package mix.clearlyarmored;

import java.util.List;
import net.minecraft.client.Minecraft;
//? if >=1.21.1 {
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.scores.DisplaySlot;
//?} else {
/*import net.minecraft.entity.living.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
*///?}

/** What rules ask about the game, under one name on every Minecraft version. */
final class Game {
    private Game() {
    }

    static boolean singleplayer() {
        //? if >=1.21.1 {
        return Minecraft.getInstance().hasSingleplayerServer();
        //?} else
        /*return Minecraft.getInstance().isSingleplayer();*/
    }

    /** The world's name in singleplayer, the server's address without its port in multiplayer. */
    static String place() {
        Minecraft minecraft = Minecraft.getInstance();
        //? if >=1.21.1 {
        if (singleplayer()) return minecraft.getSingleplayerServer().getWorldData().getLevelName();
        var server = minecraft.getCurrentServer();
        //?} else {
        /*if (singleplayer()) return minecraft.getServer().getWorldName();
        var server = minecraft.getCurrentServerEntry();
        *///?}
        return server == null ? "" : server.ip.replaceFirst(":\\d+$", "");
    }

    static Dimension dimension() {
        //? if >=1.21.11 {
        String name = Minecraft.getInstance().level.dimension().identifier().toString();
        //?} else if >=1.21.1 {
        /*String name = Minecraft.getInstance().level.dimension().location().toString();
        *///?} else
        /*String name = Minecraft.getInstance().world.dimension.getName();*/
        return switch (name) {
            case "minecraft:overworld", "Overworld" -> Dimension.OVERWORLD;
            case "minecraft:the_nether", "Nether" -> Dimension.NETHER;
            case "minecraft:the_end", "The End" -> Dimension.END;
            default -> Dimension.OTHER;
        };
    }

    static String scoreboardTitle() {
        //? if >=1.21.1 {
        var level = Minecraft.getInstance().level;
        var objective = level == null ? null : level.getScoreboard().getDisplayObjective(DisplaySlot.SIDEBAR);
        return objective == null ? "" : objective.getDisplayName().getString().replaceAll("§.", "").strip();
        //?} else {
        /*var world = Minecraft.getInstance().world;
        var objective = world == null ? null : world.getScoreboard().getDisplayObjective(1);
        return objective == null ? "" : objective.getDisplayName().replaceAll("§.", "").strip();
        *///?}
    }

    static boolean raining() {
        //? if >=1.21.1 {
        return Minecraft.getInstance().level.isRaining();
        //?} else
        /*return Minecraft.getInstance().world.isRaining();*/
    }

    static boolean night() {
        //? if >=26.1 {
        long time = Minecraft.getInstance().level.getDefaultClockTime() % 24000;
        //?} else if >=1.21.1 {
        /*long time = Minecraft.getInstance().level.getDayTime() % 24000;
        *///?} else
        /*long time = Minecraft.getInstance().world.getTimeOfDay() % 24000;*/
        return time >= 13000 && time < 23000;
    }

    static List<String> onlinePlayers() {
        //? if >=1.21.11 {
        var connection = Minecraft.getInstance().getConnection();
        return connection == null ? List.of() : connection.getOnlinePlayers().stream().map(info -> info.getProfile().name()).sorted(String.CASE_INSENSITIVE_ORDER).toList();
        //?} else if >=1.21.1 {
        /*var connection = Minecraft.getInstance().getConnection();
        return connection == null ? List.of() : connection.getOnlinePlayers().stream().map(info -> info.getProfile().getName()).sorted(String.CASE_INSENSITIVE_ORDER).toList();
        *///?} else {
        /*var connection = Minecraft.getInstance().getNetworkHandler();
        return connection == null ? List.of() : connection.getOnlinePlayers().stream().map(info -> info.getProfile().getName()).sorted(String.CASE_INSENSITIVE_ORDER).toList();
        *///?}
    }

    //? if >=1.21.1 {
    static String id(ItemStack stack) {
        return BuiltInRegistries.ITEM.getKey(stack.getItem()).toString();
    }

    static ItemStack worn(Player player, Piece piece) {
        return player.getItemBySlot(switch (piece) {
            case HELMET, HEAD -> EquipmentSlot.HEAD;
            case CHESTPLATE, ELYTRA -> EquipmentSlot.CHEST;
            case LEGGINGS -> EquipmentSlot.LEGS;
            case BOOTS -> EquipmentSlot.FEET;
        });
    }

    static boolean enchanted(ItemStack stack) {
        return stack.isEnchanted();
    }

    static float durability(ItemStack stack) {
        return stack.isDamageableItem() ? 100 - 100F * stack.getDamageValue() / stack.getMaxDamage() : 100;
    }

    static String name(Player player) {
        return player.getScoreboardName();
    }

    static boolean teammate(Player player) {
        return player.isAlliedTo(Minecraft.getInstance().player);
    }

    static boolean holds(Player player, List<String> ids) {
        return ids.contains(id(player.getMainHandItem())) || ids.contains(id(player.getOffhandItem()));
    }
    //?} else {
    /*static String id(ItemStack stack) {
        return stack == null ? "minecraft:air" : Item.REGISTRY.getKey(stack.getItem()).toString();
    }

    static ItemStack worn(PlayerEntity player, Piece piece) {
        return player.getArmor(switch (piece) {
            case HELMET, HEAD -> 3;
            case CHESTPLATE -> 2;
            case LEGGINGS -> 1;
            case BOOTS -> 0;
        });
    }

    static boolean enchanted(ItemStack stack) {
        return stack != null && stack.hasEnchantments();
    }

    static float durability(ItemStack stack) {
        return stack != null && stack.isDamageable() ? 100 - 100F * stack.getDamage() / stack.getMaxDamage() : 100;
    }

    static String name(PlayerEntity player) {
        return player.getName();
    }

    static boolean teammate(PlayerEntity player) {
        return player.isInSameTeam(Minecraft.getInstance().player);
    }

    static boolean holds(PlayerEntity player, List<String> ids) {
        return ids.contains(id(player.getDisplayItemInHand()));
    }
    *///?}
}
