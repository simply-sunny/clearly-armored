package mix.clearlyarmored.mixin;

import mix.clearlyarmored.ArmorFade;
import mix.clearlyarmored.Piece;
//? if >=1.21.11 {
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.CustomHeadLayer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
//?} else if >=1.21.1 {
/*import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.layers.CustomHeadLayer;
import net.minecraft.world.entity.LivingEntity;
*///?} else {
/*import net.minecraft.client.render.entity.layer.WornSkullLayer;
import net.minecraft.entity.living.LivingEntity;
*///?}
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

//? if >=1.21.1 {
@Mixin(CustomHeadLayer.class)
//?} else
/*@Mixin(WornSkullLayer.class)*/
abstract class HeadLayerMixin {
    //? if >=1.21.11 {
    @Inject(method = "submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;FF)V", at = @At("HEAD"), cancellable = true)
    private void clearlyarmored$hideHead(PoseStack pose, SubmitNodeCollector collector, int light, LivingEntityRenderState state, float yRot, float xRot, CallbackInfo ci) {
        if (ArmorFade.ofState(state, Piece.HEAD) == 0) ci.cancel();
    }
    //?} else if >=1.21.1 {
    /*@Inject(method = "render(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;ILnet/minecraft/world/entity/LivingEntity;FFFFFF)V", at = @At("HEAD"), cancellable = true)
    private void clearlyarmored$hideHead(PoseStack pose, MultiBufferSource buffers, int light, LivingEntity entity, float a, float b, float c, float d, float e, float f, CallbackInfo ci) {
        if (ArmorFade.of(entity, Piece.HEAD) == 0) ci.cancel();
    }
    *///?} else {
    /*@Inject(method = "render(Lnet/minecraft/entity/living/LivingEntity;FFFFFFF)V", at = @At("HEAD"), cancellable = true)
    private void clearlyarmored$hideHead(LivingEntity entity, float a, float b, float c, float d, float e, float f, float g, CallbackInfo ci) {
        if (ArmorFade.of(entity, Piece.HEAD) == 0) ci.cancel();
    }
    *///?}
}
