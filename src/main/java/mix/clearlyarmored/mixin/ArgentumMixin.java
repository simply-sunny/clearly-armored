package mix.clearlyarmored.mixin;

//? if <1.21.1 {
/*import com.llamalad7.mixinextras.sugar.Local;
import mix.clearlyarmored.ArmorFade;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(targets = "dev.rdh.argentum.impl.render.entity.instancing.EntityInstancing", remap = false)
abstract class ArgentumMixin {
    // Its batches draw armor solid whatever the opacity
    @Inject(method = "beginEntity", at = @At("HEAD"), cancellable = true, require = 0)
    private void clearlyarmored$leaveFaded(CallbackInfoReturnable<Object> cir, @Local(argsOnly = true) Entity entity) {
        if (ArmorFade.fades(entity)) cir.setReturnValue(null);
    }
}
*///?}
