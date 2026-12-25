package mix.clearlyarmored;

import net.minecraft.client.Minecraft;
//? if >=26.1 {
import net.minecraft.client.gui.GuiGraphicsExtractor;
//?} else if >=1.21.1 {
/*import net.minecraft.client.gui.GuiGraphics;
*///?} else {
/*import net.minecraft.client.gui.GuiElement;
*///?}
//? if >=1.21.1 {
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvents;
//?} else {
/*import net.minecraft.client.gui.screen.game.inventory.CreativeInventoryScreen;
import net.minecraft.client.gui.screen.game.inventory.SurvivalInventoryScreen;
import net.minecraft.client.sound.instance.SimpleSoundInstance;
import net.minecraft.item.CreativeModeTab;
import net.minecraft.resource.Identifier;
*///?}

public final class InventoryEye {
    private static final String[] OPEN = {
        "...#####...",
        ".##.....##.",
        "#...###...#",
        "#...###...#",
        "#...###...#",
        ".##.....##.",
        "...#####...",
    };
    private static final String[] CLOSED = {
        "...........",
        "...........",
        "#.........#",
        ".##.....##.",
        "...#####...",
        "..#..#..#..",
        ".#...#...#.",
    };

    private final int x;
    private final int y;

    private InventoryEye(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /** The eye in the corner of the player preview, or null on screens without one. */
    public static InventoryEye on(Object screen) {
        if (!ClearlyArmoredConfig.inventoryToggle) return null;
        //? if >=1.21.1 {
        if (screen instanceof InventoryScreen) return new InventoryEye(62, 10);
        if (screen instanceof CreativeModeInventoryScreen creative && creative.isInventoryOpen()) return new InventoryEye(92, 8);
        //?} else {
        /*if (screen instanceof SurvivalInventoryScreen) return new InventoryEye(62, 10);
        if (screen instanceof CreativeInventoryScreen creative && creative.getSelectedTab() == CreativeModeTab.INVENTORY.getId()) return new InventoryEye(47, 8);
        *///?}
        return null;
    }

    public boolean isHovered(double mouseX, double mouseY) {
        return mouseX >= x - 1 && mouseX < x + 12 && mouseY >= y - 1 && mouseY < y + 8;
    }

    public String tooltip() {
        return ClearlyArmoredConfig.hideArmor ? "Show Armor" : "Hide Armor";
    }

    public void toggle() {
        ClearlyArmoredConfig.hideArmor = !ClearlyArmoredConfig.hideArmor;
        ClearlyArmoredConfig.INSTANCE.save();
        //? if >=26.4 {
        Minecraft.getInstance().getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK));
        //?} else if >=1.21.1 {
        /*Minecraft.getInstance().getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.UI_BUTTON_CLICK, 1));
        *///?} else
        /*Minecraft.getInstance().getSoundManager().play(SimpleSoundInstance.of(new Identifier("gui.button.press"), 1));*/
    }

    //? if >=26.1 {
    public void draw(GuiGraphicsExtractor graphics, boolean hovered) {
    //?} else if >=1.21.1 {
    /*public void draw(GuiGraphics graphics, boolean hovered) {
    *///?} else
    /*public void draw(boolean hovered) {*/
        String[] rows = ClearlyArmoredConfig.hideArmor ? CLOSED : OPEN;
        int color = hovered ? 0xFFFFFFFF : 0xFFA0A0A0;
        for (int row = 0; row < rows.length; row++) {
            for (int column = 0; column < rows[row].length(); column++) {
                if (rows[row].charAt(column) != '#') continue;
                //? if >=1.21.1 {
                graphics.fill(x + column, y + row, x + column + 1, y + row + 1, color);
                //?} else
                /*GuiElement.fill(x + column, y + row, x + column + 1, y + row + 1, color);*/
            }
        }
    }
}
