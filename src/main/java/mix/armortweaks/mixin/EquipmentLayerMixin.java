package mix.armortweaks.mixin;

//? if >=1.21.11 {
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import mix.armortweaks.ArmorFade;
import net.minecraft.client.renderer.entity.layers.EquipmentLayerRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
//? if <26.3
/*import net.minecraft.client.renderer.Sheets;*/
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(EquipmentLayerRenderer.class)
abstract class EquipmentLayerMixin {
    @WrapOperation(method = "renderLayers*", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/rendertype/RenderTypes;armorCutoutNoCull(Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/rendertype/RenderType;"))
    private RenderType armortweaks$translucentArmor(Identifier texture, Operation<RenderType> original) {
        return ArmorFade.current < 1 ? armortweaks$translucent(texture) : original.call(texture);
    }

    //? if >=26.3 {
    @WrapOperation(method = "renderLayers*", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/rendertype/RenderTypes;armorTrim(Lnet/minecraft/resources/Identifier;Z)Lnet/minecraft/client/renderer/rendertype/RenderType;"))
    private RenderType armortweaks$translucentTrim(Identifier texture, boolean decal, Operation<RenderType> original) {
        return ArmorFade.current < 1 ? armortweaks$translucent(texture) : original.call(texture, decal);
    }

    @ModifyArg(method = "renderLayers*", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/OrderedSubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/texture/UvMapping;I)V"), index = 6)
    //?} else {
    /*@WrapOperation(method = "renderLayers*", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/Sheets;armorTrimsSheet(Z)Lnet/minecraft/client/renderer/rendertype/RenderType;"))
    private RenderType armortweaks$translucentTrim(boolean decal, Operation<RenderType> original) {
        return ArmorFade.current < 1 ? armortweaks$translucent(Sheets.ARMOR_TRIMS_SHEET) : original.call(decal);
    }

    @ModifyArg(method = "renderLayers*", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/OrderedSubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/texture/TextureAtlasSprite;ILnet/minecraft/client/renderer/feature/ModelFeatureRenderer$CrumblingOverlay;)V"), index = 6)
    *///?}
    private int armortweaks$fadeArmor(int color) {
        return ArmorFade.tint(color);
    }

    @ModifyExpressionValue(method = "renderLayers*", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;hasFoil()Z"))
    private boolean armortweaks$noGlintWhenFaded(boolean foil) {
        return foil && ArmorFade.current == 1;
    }

    @Unique
    private static RenderType armortweaks$translucent(Identifier texture) {
        //? if >=26.3 {
        return RenderTypes.entityTranslucent(texture);
        //?} else
        /*return RenderTypes.armorTranslucent(texture);*/
    }
}
//?}
