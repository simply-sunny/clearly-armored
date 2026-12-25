package mix.clearlyarmored;

import java.util.ArrayList;
import java.util.List;
import org.polyfrost.oneconfig.api.config.v1.Config;
import org.polyfrost.oneconfig.api.config.v1.Property;
import org.polyfrost.oneconfig.api.config.v1.Tree;
import org.polyfrost.oneconfig.api.config.v1.TreeList;
import org.polyfrost.oneconfig.api.config.v1.annotations.Slider;
import org.polyfrost.oneconfig.api.config.v1.annotations.Switch;

public final class ClearlyArmoredConfig extends Config {
    @Switch(title = "Hide Armor", description = "Same as the eye button in the inventory")
    public static boolean hideArmor = false;

    @Slider(title = "Armor Opacity", description = "How solid armor looks while it is shown, in percent", min = 0, max = 100)
    public static float opacity = 100;

    @Switch(title = "Show Toggle in Inventory", description = "Adds an eye button next to your player in the inventory")
    public static boolean inventoryToggle = true;

    @Switch(title = "Show When Hit", description = "Hidden armor comes back for 5 seconds after taking damage")
    public static boolean showWhenHit = true;

    @Switch(title = "Hide Heads", description = "Skulls, pumpkins and other blocks on the head hide along with armor")
    public static boolean hideHeads = true;

    @Switch(title = "Other Players", description = "Hide and fade armor on other players too")
    public static boolean otherPlayers = false;

    public static List<ArmorRule> rules = new ArrayList<>();

    public static final ClearlyArmoredConfig INSTANCE = new ClearlyArmoredConfig();

    private ClearlyArmoredConfig() {
        super("clearlyarmored.json", "assets/clearlyarmored/clearlyarmored_dark.svg", "Clearly Armored", Category.VISUALS);
    }

    @Override
    protected Tree makeTree() {
        Tree tree = super.makeTree();
        Property<List<ArmorRule>> list = TreeList.property("rules", "Rules", "The first rule that fits a player and a piece decides. The General settings cover the rest",
            () -> rules, value -> rules = value, ArmorRule::new, (rule, index) -> rule.buildTree(), ArrayList::new);
        list.addMetadata("category", "Rules");
        list.addMetadata("addText", "Add Rule");
        list.addMetadata(TreeList.ENTRY_TITLE, "Rule %s");
        list.addMetadata(TreeList.ENTRY_TOGGLE, "enabled");
        tree.put(list);
        tree.addMetadata("preview", new ArmorPreview());
        tree.addMetadata("previewHeight", 104);
        return tree;
    }
}
