package mix.clearlyarmored.mixin;

//? if >=1.21.11 {
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.PoseStack;
import mix.clearlyarmored.ArmorFade;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.EquipmentLayerRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.EquipmentAsset;
//? if <26.3
/*import net.minecraft.client.renderer.Sheets;*/
//? if <26.1
/*import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;*/
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

// After OverflowAnimations, which swaps in a solid type for hurt armor
@Mixin(value = EquipmentLayerRenderer.class, priority = 1500)
abstract class EquipmentLayerMixin {
    //? if <26.1 {
    /*@Unique
    private static boolean clearlyarmored$hurt;

    *///?}
    // Faded armor goes in at 0% first: that only fills the depth buffer, so the far side can't show through the near side.
    //? if >=26.4 {
    @WrapMethod(method = "renderLayers(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;II)I")
    private <S> int clearlyarmored$depthFirst(EquipmentClientInfo.LayerType type, ResourceKey<EquipmentAsset> asset, Model<? super S> model, S state, ItemStack stack, PoseStack pose, SubmitNodeCollector collector, int light, Identifier playerTexture, int outline, int order, Operation<Integer> original) {
    //?} else {
    /*@WrapMethod(method = "renderLayers(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;II)V")
    private <S> void clearlyarmored$depthFirst(EquipmentClientInfo.LayerType type, ResourceKey<EquipmentAsset> asset, Model<? super S> model, S state, ItemStack stack, PoseStack pose, SubmitNodeCollector collector, int light, Identifier playerTexture, int outline, int order, Operation<Void> original) {
    *///?}
        float opacity = ArmorFade.current;
        //? if <26.1
        /*clearlyarmored$hurt = state instanceof LivingEntityRenderState living && living.hasRedOverlay;*/
        if (opacity < 1) {
            ArmorFade.current = 0;
            original.call(type, asset, model, state, stack, pose, collector, light, playerTexture, outline, 1);
            ArmorFade.current = opacity;
            order += 3; // both layers of leather armor and a trim
        }
        //? if >=26.4
        return
        original.call(type, asset, model, state, stack, pose, collector, light, playerTexture, outline, order);
    }

    @WrapOperation(method = "renderLayers*", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/rendertype/RenderTypes;armorCutoutNoCull(Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/rendertype/RenderType;"))
    private RenderType clearlyarmored$translucentArmor(Identifier texture, Operation<RenderType> original) {
        return ArmorFade.current < 1 ? clearlyarmored$translucent(texture) : original.call(texture);
    }

    //? if >=26.3 {
    @WrapOperation(method = "renderLayers*", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/rendertype/RenderTypes;armorTrim(Lnet/minecraft/resources/Identifier;Z)Lnet/minecraft/client/renderer/rendertype/RenderType;"))
    private RenderType clearlyarmored$translucentTrim(Identifier texture, boolean decal, Operation<RenderType> original) {
        return ArmorFade.current < 1 ? clearlyarmored$translucent(texture) : original.call(texture, decal);
    }

    @ModifyArg(method = "renderLayers*", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/OrderedSubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/texture/UvMapping;I)V"), index = 6)
    //?} else {
    /*@WrapOperation(method = "renderLayers*", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/Sheets;armorTrimsSheet(Z)Lnet/minecraft/client/renderer/rendertype/RenderType;"))
    private RenderType clearlyarmored$translucentTrim(boolean decal, Operation<RenderType> original) {
        return ArmorFade.current < 1 ? clearlyarmored$translucent(Sheets.ARMOR_TRIMS_SHEET) : original.call(decal);
    }

    @ModifyArg(method = "renderLayers*", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/OrderedSubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/texture/TextureAtlasSprite;ILnet/minecraft/client/renderer/feature/ModelFeatureRenderer$CrumblingOverlay;)V"), index = 6)
    *///?}
    private int clearlyarmored$fadeArmor(int color) {
        return ArmorFade.tint(color);
    }

    @ModifyExpressionValue(method = "renderLayers*", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;hasFoil()Z"))
    private boolean clearlyarmored$noGlintWhenFaded(boolean foil) {
        return foil && ArmorFade.current == 1;
    }

    // Shader packs may drop the 0% pass, so the visible one skips the far side itself too. Under 10% some versions of that type draw nothing
    @Unique
    private static RenderType clearlyarmored$translucent(Identifier texture) {
        if (ArmorFade.current < 0.1F) return RenderTypes.entityTranslucent(texture, false);
        //? if >=26.3 {
        return RenderTypes.entityTranslucentCull(texture);
        //?} else if >=26.1 {
        /*return RenderTypes.entityTranslucentCullItemTarget(texture);
        *///?} else
        /*return clearlyarmored$hurt ? RenderTypes.entityTranslucent(texture, false) : RenderTypes.itemEntityTranslucentCull(texture); // the second can't turn red*/
    }
}
//?}
