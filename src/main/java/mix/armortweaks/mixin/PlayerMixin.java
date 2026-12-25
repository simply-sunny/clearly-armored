package mix.armortweaks.mixin;

import mix.armortweaks.ArmorFade;
import mix.armortweaks.ArmorWearer;
import mix.armortweaks.Piece;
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
abstract class PlayerMixin implements ArmorWearer {
    @Unique
    private int armortweaks$ticksShown;
    @Unique
    private final float[] armortweaks$opacities = new float[Piece.values().length];
    @Unique
    private long armortweaks$worked;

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

    /** Rules look at a lot, so each player is worked out once per tick's length and not once per piece per frame. */
    @Override
    public float armortweaks$opacity(Piece piece) {
        long now = System.nanoTime() / 50_000_000;
        if (armortweaks$worked != now) {
            armortweaks$worked = now;
            //? if >=1.21.1 {
            for (Piece each : Piece.values()) armortweaks$opacities[each.ordinal()] = ArmorFade.work((Player) (Object) this, each);
            //?} else
            /*for (Piece each : Piece.values()) armortweaks$opacities[each.ordinal()] = ArmorFade.work((PlayerEntity) (Object) this, each);*/
        }
        return armortweaks$opacities[piece.ordinal()];
    }
}
