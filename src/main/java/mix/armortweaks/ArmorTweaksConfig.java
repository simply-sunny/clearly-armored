package mix.armortweaks;

import org.polyfrost.oneconfig.api.config.v1.Config;
import org.polyfrost.oneconfig.api.config.v1.Tree;
import org.polyfrost.oneconfig.api.config.v1.annotations.Slider;
import org.polyfrost.oneconfig.api.config.v1.annotations.Switch;

public final class ArmorTweaksConfig extends Config {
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

    public static final ArmorTweaksConfig INSTANCE = new ArmorTweaksConfig();

    private ArmorTweaksConfig() {
        super("armortweaks.json", "assets/armortweaks/armortweaks_dark.svg", "Armor Tweaks", Category.VISUALS);
    }

    @Override
    protected Tree makeTree() {
        Tree tree = super.makeTree();
        tree.addMetadata("preview", new ArmorPreview());
        tree.addMetadata("previewHeight", 104);
        return tree;
    }
}
