package mix.clearlyarmored;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.Minecraft;
//? if >=1.21.1 {
import net.minecraft.world.entity.player.Player;
//?} else
/*import net.minecraft.entity.living.player.PlayerEntity;*/
import org.polyfrost.oneconfig.api.config.v1.Properties;
import org.polyfrost.oneconfig.api.config.v1.Property;
import org.polyfrost.oneconfig.api.config.v1.Tree;
import org.polyfrost.oneconfig.api.config.v1.Trees;
import org.polyfrost.oneconfig.api.config.v1.Visualizer;
import org.polyfrost.oneconfig.api.config.v1.annotations.Button;
import org.polyfrost.oneconfig.api.config.v1.annotations.Dropdown;
import org.polyfrost.oneconfig.api.config.v1.annotations.ItemList;
import org.polyfrost.oneconfig.api.config.v1.annotations.MultiSelectDropdown;
import org.polyfrost.oneconfig.api.config.v1.annotations.RadioButton;
import org.polyfrost.oneconfig.api.config.v1.annotations.RangeSlider;
import org.polyfrost.oneconfig.api.config.v1.annotations.Slider;
import org.polyfrost.oneconfig.api.config.v1.annotations.Switch;
import org.polyfrost.oneconfig.api.config.v1.annotations.TextList;
import org.polyfrost.oneconfig.internal.ui.components.settings.OptionsKt;

public final class ArmorRule {
    public enum Who { ME, EVERYONE, OTHERS, ONLY, EXCEPT, TEAM, OTHER_TEAMS }

    public enum Where { ANYWHERE, SINGLEPLAYER, MULTIPLAYER, ONLY, EXCEPT }

    public enum Want {
        ANY, YES, NO;

        boolean allows(boolean is) {
            return this == ANY || (this == YES) == is;
        }
    }

    private static final int ANY_DISTANCE = 64;

    @Switch(title = "Enabled", category = "Rule")
    public boolean enabled = true;

    @Slider(title = "Armor Opacity", description = "0 hides it, 100 shows it as normal", min = 0, max = 100, category = "Rule")
    public float opacity = 0;

    @MultiSelectDropdown(title = "Pieces", description = "Heads are skulls, pumpkins and blocks. They hide at 0 but can't fade", category = "Rule",
        //? if >=1.21.1 {
        options = {"Helmet", "Chestplate", "Leggings", "Boots", "Heads", "Elytra"})
        //?} else
        /*options = {"Helmet", "Chestplate", "Leggings", "Boots", "Heads"})*/
    public boolean[] pieces = Arrays.copyOf(new boolean[] {true, true, true, true, true}, Piece.values().length);

    @Switch(title = "Ignore the Hide Armor Toggle", description = "This rule also decides while the eye in the inventory hides armor", category = "Rule")
    public boolean beatsToggle = false;

    @Dropdown(title = "Who", options = {"Me", "Everyone", "Everyone but Me", "Only These Players", "Everyone but These Players", "My Team and Me", "Other Teams"}, category = "Who")
    public Who who = Who.ME;

    @TextList(title = "Players", placeholder = "Player name", addText = "Add Player", category = "Who")
    public String[] players = {};

    @Dropdown(title = "Where", options = {"Anywhere", "Singleplayer", "Multiplayer", "Only These Places", "Everywhere but These Places"}, category = "Where")
    public Where where = Where.ANYWHERE;

    @TextList(title = "Servers and Worlds", description = "A server address also covers its subdomains", placeholder = "hypixel.net or a world name", addText = "Add Place", category = "Where")
    public String[] places = {};

    @MultiSelectDropdown(title = "Dimensions", options = {"Overworld", "Nether", "End", "Any Other"}, category = "Where")
    public boolean[] dimensions = {true, true, true, true};

    @TextList(title = "Scoreboard Titles", description = "Only while the sidebar's title contains one of these. For minigames on one server", placeholder = "Bed Wars", addText = "Add Title", category = "Where")
    public String[] titles = {};

    @RadioButton(title = "Enchanted", category = "Armor")
    public Want enchanted = Want.ANY;

    @RangeSlider(title = "Durability Left", description = "In percent", category = "Armor")
    public float[] durability = {0, 100};

    @RadioButton(title = "Listed Below", description = "Yes covers only these items, No covers everything else", category = "Armor")
    public Want listed = Want.ANY;

    @ItemList(title = "Items", category = "Armor")
    public String[] items = {};

    @RadioButton(title = "Recently Hit", description = "Took damage in the last 5 seconds", category = "When")
    public Want hit = Want.ANY;

    @RadioButton(title = "Sneaking", category = "When")
    public Want sneaking = Want.ANY;

    @RadioButton(title = "Sprinting", category = "When")
    public Want sprinting = Want.ANY;

    @RadioButton(title = "On the Ground", category = "When")
    public Want grounded = Want.ANY;

    @RadioButton(title = "In Water", category = "When")
    public Want wet = Want.ANY;

    @RadioButton(title = "On Fire", category = "When")
    public Want burning = Want.ANY;

    @RadioButton(title = "Riding", category = "When")
    public Want riding = Want.ANY;

    //? if >=1.21.1 {
    @RadioButton(title = "Gliding", category = "When")
    public Want gliding = Want.ANY;
    //?}

    @RadioButton(title = "Using an Item", description = "Eating, blocking, drawing a bow", category = "When")
    public Want using = Want.ANY;

    @RadioButton(title = "Raining", category = "When")
    public Want raining = Want.ANY;

    @RadioButton(title = "Night", category = "When")
    public Want night = Want.ANY;

    @RangeSlider(title = "Health Left", description = "In percent", category = "When")
    public float[] health = {0, 100};

    @RangeSlider(title = "Distance", description = "Blocks between you and them. 64 means any distance", max = ANY_DISTANCE, category = "When")
    public float[] distance = {0, ANY_DISTANCE};

    @RadioButton(title = "Holding", description = "One of the items below", category = "When")
    public Want holding = Want.ANY;

    @ItemList(title = "Held Items", category = "When")
    public String[] heldItems = {};

    private Tree tree;

    @Button(title = "Add This Server or World", text = "Add", category = "Where")
    private void addPlace() {
        add("places", Game.place());
    }

    @Button(title = "Add Current Scoreboard Title", text = "Add", category = "Where")
    private void addTitle() {
        add("titles", Game.scoreboardTitle());
    }

    private void add(String list, String value) {
        Property<String[]> property = Property.recast(tree.getProp(list));
        String[] old = property.get();
        if (value.isBlank() || Arrays.asList(old).contains(value)) return;
        String[] grown = Arrays.copyOf(old, old.length + 1);
        grown[old.length] = value;
        property.setReferential(grown);
        // an open list keeps its old entries, and would save them over this one
        OptionsKt.bumpResetEpoch(property);
    }

    Tree buildTree() {
        tree = Trees.fromObject(this, "rule");
        tree.onAll((id, node) -> {
            if (node instanceof Property<?> property && property.type == Want.class) property.addMetadata("options", new String[] {"Any", "Yes", "No"});
        });

        Property<String> online = Properties.functional(() -> "", name -> add("players", name), "online", "Add Online Player", null, String.class);
        online.addMetadata("visualizer", Visualizer.DropdownVisualizer.class);
        online.addMetadata("category", "Who");
        online.addMetadata("options", onlineOptions("Choose a player"));
        online.addMetadata("optionValues", onlineOptions(""));
        tree.put(online);

        // buttons are collected last, but belong under the list they add to
        for (String id : new String[] {"addPlace", "dimensions", "titles", "addTitle"}) tree.put(tree.remove(id));

        showWhile("who", "players", () -> who == Who.ONLY || who == Who.EXCEPT);
        showWhile("who", "online", () -> who == Who.ONLY || who == Who.EXCEPT);
        showWhile("where", "places", () -> where == Where.ONLY || where == Where.EXCEPT);
        showWhile("where", "addPlace", () -> where == Where.ONLY || where == Where.EXCEPT);
        showWhile("listed", "items", () -> listed != Want.ANY);
        showWhile("holding", "heldItems", () -> holding != Want.ANY);
        return tree;
    }

    /** Reads the tab list whenever the page opens, because the tree outlives the server it was made on. */
    private static List<String> onlineOptions(String first) {
        return new AbstractList<>() {
            @Override
            public String get(int index) {
                return index == 0 ? first : Game.onlinePlayers().get(index - 1);
            }

            @Override
            public int size() {
                return Game.onlinePlayers().size() + 1;
            }
        };
    }

    private void showWhile(String choice, String option, java.util.function.BooleanSupplier shown) {
        Property<?> property = tree.getProp(option);
        property.addDisplayCondition(() -> shown.getAsBoolean() ? Property.Display.SHOWN : Property.Display.HIDDEN);
        tree.getProp(choice).addDependent(property);
    }

    //? if >=1.21.1 {
    boolean matches(Player player, Piece piece) {
    //?} else
    /*boolean matches(PlayerEntity player, Piece piece) {*/
        return pieces[piece.ordinal()] && isWho(player) && isWhere() && isWorn(player, piece) && isWhen(player);
    }

    //? if >=1.21.1 {
    private boolean isWho(Player player) {
    //?} else
    /*private boolean isWho(PlayerEntity player) {*/
        boolean me = player == Minecraft.getInstance().player;
        return switch (who) {
            case ME -> me;
            case EVERYONE -> true;
            case OTHERS -> !me;
            case ONLY -> isListed(Game.name(player));
            case EXCEPT -> !isListed(Game.name(player));
            case TEAM -> me || Game.teammate(player);
            case OTHER_TEAMS -> !me && !Game.teammate(player);
        };
    }

    private boolean isListed(String name) {
        return typed(players).contains(plain(name));
    }

    private boolean isWhere() {
        return switch (where) {
            case ANYWHERE -> true;
            case SINGLEPLAYER -> Game.singleplayer();
            case MULTIPLAYER -> !Game.singleplayer();
            case ONLY -> isPlace(Game.place());
            case EXCEPT -> !isPlace(Game.place());
        } && dimensions[Game.dimension().ordinal()] && isTitle();
    }

    boolean isPlace(String here) {
        String place = plain(here);
        for (String entry : typed(places)) {
            String wanted = entry.replaceFirst(":\\d+$", "");
            if (place.equals(wanted) || !Game.singleplayer() && place.endsWith("." + wanted)) return true;
        }
        return false;
    }

    private boolean isTitle() {
        List<String> wanted = typed(titles);
        String title = plain(Game.scoreboardTitle());
        return wanted.isEmpty() || wanted.stream().anyMatch(title::contains);
    }

    /** The entries a player filled in. A new entry stays empty until they type, and an empty one would match everything. */
    private static List<String> typed(String[] entries) {
        return Arrays.stream(entries).map(ArmorRule::plain).filter(entry -> !entry.isEmpty()).toList();
    }

    private static String plain(String text) {
        return text.strip().toLowerCase(Locale.ROOT);
    }

    //? if >=1.21.1 {
    private boolean isWorn(Player player, Piece piece) {
    //?} else
    /*private boolean isWorn(PlayerEntity player, Piece piece) {*/
        var stack = Game.worn(player, piece);
        return enchanted.allows(Game.enchanted(stack))
            && within(durability, Game.durability(stack))
            && (listed == Want.ANY || listed.allows(Arrays.asList(items).contains(Game.id(stack))));
    }

    //? if >=1.21.1 {
    private boolean isWhen(Player player) {
        return sneaking.allows(player.isShiftKeyDown())
            && grounded.allows(player.onGround())
            && riding.allows(player.isPassenger())
            && gliding.allows(player.isFallFlying())
            && isNear(player.distanceTo(Minecraft.getInstance().player))
    //?} else {
    /*private boolean isWhen(PlayerEntity player) {
        return sneaking.allows(player.isSneaking())
            && grounded.allows(player.onGround)
            && riding.allows(player.isRiding())
            && isNear((float) Math.sqrt(player.squaredDistanceTo(Minecraft.getInstance().player)))
    *///?}
            && hit.allows(((ArmorWearer) player).clearlyarmored$recentlyHit())
            && sprinting.allows(player.isSprinting())
            && wet.allows(player.isInWater())
            && burning.allows(player.isOnFire())
            && using.allows(player.isUsingItem())
            && raining.allows(Game.raining())
            && night.allows(Game.night())
            && within(health, 100 * player.getHealth() / player.getMaxHealth())
            && (holding == Want.ANY || holding.allows(Game.holds(player, Arrays.asList(heldItems))));
    }

    private boolean isNear(float blocks) {
        return within(distance, Math.min(blocks, ANY_DISTANCE));
    }

    private static boolean within(float[] range, float value) {
        return value >= range[0] && value <= range[1];
    }
}
