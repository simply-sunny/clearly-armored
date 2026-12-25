package mix.clearlyarmored.mixin;

//? if >=1.21.1 {
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.vertex.PoseStack;
import mix.clearlyarmored.ArmorFade;
import mix.clearlyarmored.Piece;
//? if >=1.21.11 {
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.WingsLayer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
//?} else {
/*import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.ElytraModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.layers.ElytraLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.injection.At;
*///?}
import org.spongepowered.asm.mixin.Mixin;

//? if >=1.21.11 {
@Mixin(WingsLayer.class)
//?} else
/*@Mixin(ElytraLayer.class)*/
abstract class WingsLayerMixin {
    //? if >=1.21.11 {
    @WrapMethod(method = "submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/HumanoidRenderState;FF)V")
    private void clearlyarmored$fade(PoseStack pose, SubmitNodeCollector collector, int light, HumanoidRenderState state, float yRot, float xRot, Operation<Void> original) {
        ArmorFade.current = ArmorFade.ofState(state, Piece.ELYTRA);
        if (ArmorFade.current > 0) original.call(pose, collector, light, state, yRot, xRot);
        ArmorFade.current = 1;
    }
    //?} else {
    /*@WrapMethod(method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/LivingEntity;FFFFFF)V")
    private void clearlyarmored$fade(PoseStack pose, MultiBufferSource buffers, int light, LivingEntity entity, float a, float b, float c, float d, float e, float f, Operation<Void> original) {
        ArmorFade.draw(ArmorFade.of(entity, Piece.ELYTRA), () -> original.call(pose, buffers, light, entity, a, b, c, d, e, f));
    }

    @WrapOperation(method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/LivingEntity;FFFFFF)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/RenderType;armorCutoutNoCull(Lnet/minecraft/resources/ResourceLocation;)Lnet/minecraft/client/renderer/RenderType;"))
    private RenderType clearlyarmored$translucentWings(ResourceLocation texture, Operation<RenderType> original) {
        return ArmorFade.current < 1 ? ArmorFade.translucent(texture) : original.call(texture);
    }

    @WrapOperation(method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/LivingEntity;FFFFFF)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/model/ElytraModel;renderToBuffer(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;II)V"))
    private void clearlyarmored$fadeWings(ElytraModel<?> model, PoseStack pose, VertexConsumer buffer, int light, int overlay, Operation<Void> original) {
        model.renderToBuffer(pose, buffer, light, overlay, ArmorFade.tint(-1));
    }

    @ModifyExpressionValue(method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/LivingEntity;FFFFFF)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;hasFoil()Z"))
    private boolean clearlyarmored$noGlintWhenFaded(boolean foil) {
        return foil && ArmorFade.current == 1;
    }
    *///?}
}
//?}
