package mix.armortweaks;

import net.minecraft.client.Minecraft;
//? if >=26.1 {
import net.minecraft.client.gui.GuiGraphicsExtractor;
//?} else if >=1.21.1
/*import net.minecraft.client.gui.GuiGraphics;*/
//? if >=26.4 {
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import org.joml.Quaternionf;
import org.joml.Vector3f;
//?} else if >=1.21.1 {
/*import net.minecraft.client.gui.screens.inventory.InventoryScreen;
*///?} else {
/*import net.minecraft.client.gui.screen.game.inventory.SurvivalInventoryScreen;
import net.minecraft.client.render.platform.GlStateManager;
*///?}
import org.polyfrost.oneconfig.api.ui.v1.platform.ConfigPreview;

/** Your player next to the settings, drawn like in the inventory, so it follows the settings and rules by itself. */
final class ArmorPreview implements ConfigPreview {
    //? if >=26.4 {
    @Override
    public void render(GuiGraphicsExtractor graphics, int width, int height, int mouseX, int mouseY, float tickDelta) {
        var minecraft = Minecraft.getInstance();
        if (minecraft.player == null) return;
        EntityRenderState state = minecraft.getEntityRenderDispatcher().getRenderer(minecraft.player).createRenderState(minecraft.player, 1);
        state.shadowPieces.clear();
        state.outlineColor = 0;
        float turn = (float) Math.atan((width / 2f - mouseX) / 40) * 20, tilt = (float) Math.atan((mouseY - height / 2f) / 40) * 20;
        if (state instanceof LivingEntityRenderState living) {
            living.bodyRot = 180 + turn;
            living.yRot = turn;
            living.xRot = tilt;
            living.boundingBoxHeight /= living.scale;
            living.scale = 1;
        }
        Quaternionf camera = new Quaternionf().rotateX((float) Math.toRadians(-tilt));
        Quaternionf rotation = new Quaternionf().rotateZ((float) Math.PI).mul(camera);
        graphics.entity(state, height * 0.4f, new Vector3f(0, state.boundingBoxHeight / 2, 0), rotation, camera, 0, 0, width, height);
    }
    //?} else if >=26.1 {
    /*@Override
    public void render(GuiGraphicsExtractor graphics, int width, int height, int mouseX, int mouseY, float tickDelta) {
        var player = Minecraft.getInstance().player;
        if (player != null) InventoryScreen.extractEntityInInventoryFollowsMouse(graphics, 0, 0, width, height, height * 2 / 5, 0, mouseX, mouseY, player);
    }
    *///?} else if >=1.21.1 {
    /*@Override
    public void render(GuiGraphics graphics, int width, int height, int mouseX, int mouseY, float tickDelta) {
        var player = Minecraft.getInstance().player;
        if (player != null) InventoryScreen.renderEntityInInventoryFollowsMouse(graphics, 0, 0, width, height, height * 2 / 5, 0, mouseX, mouseY, player);
    }
    *///?} else {
    /*@Override
    public void render(int width, int height, int mouseX, int mouseY, float tickDelta) {
        var player = Minecraft.getInstance().player;
        if (player == null) return;
        GlStateManager.enableDepthTest();
        GlStateManager.color4f(1, 1, 1, 1);
        SurvivalInventoryScreen.renderEntity(width / 2, height * 9 / 10, height * 2 / 5, width / 2f - mouseX, height / 4f - mouseY, player);
    }
    *///?}
}
