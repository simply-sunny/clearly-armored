package mix.armortweaks.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import mix.armortweaks.ArmorFade;
//? if <1.21.1
/*import mix.armortweaks.Piece;*/
//? if >=1.21.11 {
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
//?} else if >=1.21.1 {
/*import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.At;
*///?} else {
/*import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.render.entity.layer.AbstractArmorLayer;
import net.minecraft.client.render.platform.GlStateManager;
import net.minecraft.entity.living.LivingEntity;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
*///?}
import org.spongepowered.asm.mixin.Mixin;

//? if >=1.21.1 {
@Mixin(HumanoidArmorLayer.class)
//?} else
/*@Mixin(AbstractArmorLayer.class)*/
abstract class ArmorLayerMixin {
    //? if >=1.21.11 {
    @WrapMethod(method = "renderArmorPiece")
    private void armortweaks$fade(PoseStack pose, SubmitNodeCollector collector, ItemStack stack, EquipmentSlot slot, int light, HumanoidRenderState state, Operation<Void> original) {
        ArmorFade.current = ArmorFade.ofState(state, ArmorFade.piece(slot));
        if (ArmorFade.current > 0) original.call(pose, collector, stack, slot, light, state);
        ArmorFade.current = 1;
    }
    //?} else if >=1.21.1 {
    /*@WrapMethod(method = "renderArmorPiece")
    private void armortweaks$fade(PoseStack pose, MultiBufferSource buffers, LivingEntity entity, EquipmentSlot slot, int light, HumanoidModel<?> model, Operation<Void> original) {
        ArmorFade.draw(ArmorFade.of(entity, ArmorFade.piece(slot)), () -> original.call(pose, buffers, entity, slot, light, model));
    }

    @WrapOperation(method = "renderModel", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/RenderType;armorCutoutNoCull(Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/client/renderer/RenderType;"))
    private RenderType armortweaks$translucentArmor(ResourceLocation texture, Operation<RenderType> original) {
        return ArmorFade.current < 1 ? ArmorFade.translucent(texture) : original.call(texture);
    }

    @ModifyVariable(method = "renderModel", at = @At("HEAD"), argsOnly = true, ordinal = 1)
    private int armortweaks$fadeArmor(int color) {
        return ArmorFade.tint(color);
    }

    @WrapOperation(method = "renderTrim", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/Sheets;armorTrimsSheet(Z)Lnet/minecraft/client/renderer/RenderType;"))
    private RenderType armortweaks$translucentTrim(boolean decal, Operation<RenderType> original) {
        return ArmorFade.current < 1 ? ArmorFade.translucent(Sheets.ARMOR_TRIMS_SHEET) : original.call(decal);
    }

    @WrapOperation(method = "renderTrim", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/model/HumanoidModel;renderToBuffer(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;II)V"))
    private void armortweaks$fadeTrim(HumanoidModel<?> model, PoseStack pose, VertexConsumer buffer, int light, int overlay, Operation<Void> original) {
        model.renderToBuffer(pose, buffer, light, overlay, ArmorFade.tint(-1));
    }

    @ModifyExpressionValue(method = "renderArmorPiece", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;hasFoil()Z"))
    private boolean armortweaks$noGlintWhenFaded(boolean foil) {
        return foil && ArmorFade.current == 1;
    }
    *///?} else {
    /*@Shadow
    private float alpha;

    @WrapMethod(method = "renderArmor(Lnet/minecraft/entity/living/LivingEntity;FFFFFFFI)V")
    private void armortweaks$fade(LivingEntity entity, float a, float b, float c, float d, float e, float f, float g, int slot, Operation<Void> original) {
        ArmorFade.current = ArmorFade.of(entity, Piece.values()[4 - slot]);
        if (ArmorFade.current == 1) {
            original.call(entity, a, b, c, d, e, f, g, slot);
        } else if (ArmorFade.current > 0) {
            // depth first, so the far side of the armor can't show through the near side
            GlStateManager.colorMask(false, false, false, false);
            original.call(entity, a, b, c, d, e, f, g, slot);
            GlStateManager.colorMask(true, true, true, true);
            alpha = ArmorFade.current;
            GlStateManager.enableBlend();
            GlStateManager.blendFuncSeparate(770, 771, 1, 0);
            GlStateManager.alphaFunc(516, 0);
            original.call(entity, a, b, c, d, e, f, g, slot);
            GlStateManager.alphaFunc(516, 0.1F);
            GlStateManager.disableBlend();
            GlStateManager.color4f(1, 1, 1, 1);
            alpha = 1;
        }
        ArmorFade.current = 1;
    }

    @ModifyExpressionValue(method = "renderArmor", at = @At(value = "INVOKE", target = "Lnet/minecraft/item/ItemStack;hasEnchantments()Z"))
    private boolean armortweaks$noGlintWhenFaded(boolean enchanted) {
        return enchanted && ArmorFade.current == 1;
    }
    *///?}
}
