package mix.armortweaks.mixin;

import mix.armortweaks.HitTimer;
//? if >=1.21.1 {
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
//?} else {
/*import net.minecraft.entity.living.LivingEntity;
import net.minecraft.entity.living.player.PlayerEntity;
*///?}
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

//? if >=1.21.1 {
@Mixin(Player.class)
//?} else
/*@Mixin(PlayerEntity.class)*/
abstract class PlayerMixin implements HitTimer {
    @Unique
    private int armortweaks$ticksShown;

    @Inject(method = "tick", at = @At("HEAD"))
    private void armortweaks$noticeHit(CallbackInfo ci) {
        LivingEntity self = (LivingEntity) (Object) this;
        //? if >=1.21.1 {
        boolean hit = self.hurtTime > 0 && self.hurtTime == self.hurtDuration;
        //?} else
        /*boolean hit = self.damagedTimer > 0 && self.damagedTimer == self.damagedTime;*/
        if (hit) armortweaks$ticksShown = 100;
        else if (armortweaks$ticksShown > 0) armortweaks$ticksShown--;
    }

    @Override
    public boolean armortweaks$recentlyHit() {
        return armortweaks$ticksShown > 0;
    }
}
