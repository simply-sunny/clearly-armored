package mix.clearlyarmored.mixin;

import mix.clearlyarmored.InventoryEye;
//? if >=26.1 {
import net.minecraft.client.gui.GuiGraphicsExtractor;
//?} else if >=1.21.1 {
/*import net.minecraft.client.gui.GuiGraphics;
*///?}
//? if >=1.21.11
import net.minecraft.client.input.MouseButtonEvent;
//? if >=1.21.1 {
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
//?} else {
/*import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.game.inventory.InventoryMenuScreen;
import net.minecraft.client.render.platform.Lighting;
*///?}
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

//? if >=1.21.1 {
@Mixin(AbstractContainerScreen.class)
//?} else
/*@Mixin(InventoryMenuScreen.class)*/
abstract class ContainerScreenMixin extends Screen {
    //? if >=1.21.1 {
    @Shadow
    protected int leftPos;
    @Shadow
    protected int topPos;

    protected ContainerScreenMixin(Component title) {
        super(title);
    }
    //?} else {
    /*@Shadow
    protected int x;
    @Shadow
    protected int y;
    *///?}

    //? if >=26.4 {
    @Inject(method = "extractContents", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/inventory/AbstractContainerScreen;extractLabels(Lnet/minecraft/client/gui/GuiGraphicsExtractor;)V", shift = At.Shift.AFTER))
    private void clearlyarmored$drawEye(GuiGraphicsExtractor graphics, CallbackInfo ci) {
        InventoryEye eye = InventoryEye.on(this);
        if (eye == null) return;
        double mouseX = minecraft.mouseHandler.getScaledXPos(minecraft.getWindow());
        double mouseY = minecraft.mouseHandler.getScaledYPos(minecraft.getWindow());
        boolean hovered = eye.isHovered(mouseX - leftPos, mouseY - topPos);
        eye.draw(graphics, hovered);
        if (hovered) graphics.setTooltipForNextFrame(Component.literal(eye.tooltip()), (int) mouseX, (int) mouseY);
    }
    //?} else if >=26.1 {
    /*@Inject(method = "extractContents", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/inventory/AbstractContainerScreen;extractLabels(Lnet/minecraft/client/gui/GuiGraphicsExtractor;II)V", shift = At.Shift.AFTER))
    private void clearlyarmored$drawEye(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
        InventoryEye eye = InventoryEye.on(this);
        if (eye == null) return;
        boolean hovered = eye.isHovered(mouseX - leftPos, mouseY - topPos);
        eye.draw(graphics, hovered);
        if (hovered) graphics.setTooltipForNextFrame(Component.literal(eye.tooltip()), mouseX, mouseY);
    }
    *///?} else if >=1.21.11 {
    /*@Inject(method = "renderContents", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/inventory/AbstractContainerScreen;renderLabels(Lnet/minecraft/client/gui/GuiGraphics;II)V", shift = At.Shift.AFTER))
    private void clearlyarmored$drawEye(GuiGraphics graphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
        InventoryEye eye = InventoryEye.on(this);
        if (eye == null) return;
        boolean hovered = eye.isHovered(mouseX - leftPos, mouseY - topPos);
        eye.draw(graphics, hovered);
        if (hovered) graphics.setTooltipForNextFrame(Component.literal(eye.tooltip()), mouseX, mouseY);
    }
    *///?} else if >=1.21.1 {
    /*@Inject(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/inventory/AbstractContainerScreen;renderLabels(Lnet/minecraft/client/gui/GuiGraphics;II)V", shift = At.Shift.AFTER))
    private void clearlyarmored$drawEye(GuiGraphics graphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
        InventoryEye eye = InventoryEye.on(this);
        if (eye == null) return;
        boolean hovered = eye.isHovered(mouseX - leftPos, mouseY - topPos);
        eye.draw(graphics, hovered);
        if (hovered) setTooltipForNextRenderPass(Component.literal(eye.tooltip()));
    }
    *///?} else {
    /*@Inject(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screen/game/inventory/InventoryMenuScreen;renderLabels(II)V", shift = At.Shift.AFTER))
    private void clearlyarmored$drawEye(int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
        InventoryEye eye = InventoryEye.on(this);
        if (eye == null) return;
        boolean hovered = eye.isHovered(mouseX - x, mouseY - y);
        eye.draw(hovered);
        if (!hovered) return;
        renderTooltip(eye.tooltip(), mouseX - x, mouseY - y);
        Lighting.turnOff();
    }
    *///?}

    //? if >=1.21.11 {
    @Inject(method = "mouseClicked", at = @At("HEAD"), cancellable = true)
    private void clearlyarmored$clickEye(MouseButtonEvent event, boolean doubleClick, CallbackInfoReturnable<Boolean> cir) {
        if (event.button() == InputConstants.MOUSE_BUTTON_LEFT && clearlyarmored$click(event.x() - leftPos, event.y() - topPos)) cir.setReturnValue(true);
    }
    //?} else if >=1.21.1 {
    /*@Inject(method = "mouseClicked", at = @At("HEAD"), cancellable = true)
    private void clearlyarmored$clickEye(double mouseX, double mouseY, int button, CallbackInfoReturnable<Boolean> cir) {
        if (button == InputConstants.MOUSE_BUTTON_LEFT && clearlyarmored$click(mouseX - leftPos, mouseY - topPos)) cir.setReturnValue(true);
    }
    *///?} else {
    /*@Inject(method = "mouseClicked", at = @At("HEAD"), cancellable = true)
    private void clearlyarmored$clickEye(int mouseX, int mouseY, int button, CallbackInfo ci) {
        if (button == 0 && clearlyarmored$click(mouseX - x, mouseY - y)) ci.cancel();
    }
    *///?}

    @Unique
    private boolean clearlyarmored$click(double mouseX, double mouseY) {
        InventoryEye eye = InventoryEye.on(this);
        if (eye == null || !eye.isHovered(mouseX, mouseY)) return false;
        eye.toggle();
        return true;
    }
}
