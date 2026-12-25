package mix.clearlyarmored.mixin;

import mix.clearlyarmored.ArmorFade;
import mix.clearlyarmored.ArmorWearer;
import mix.clearlyarmored.Piece;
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
    private int clearlyarmored$ticksShown;
    @Unique
    private final float[] clearlyarmored$opacities = new float[Piece.values().length];
    @Unique
    private long clearlyarmored$worked;

    @Inject(method = "tick", at = @At("HEAD"))
    private void clearlyarmored$noticeHit(CallbackInfo ci) {
        LivingEntity self = (LivingEntity) (Object) this;
        //? if >=1.21.1 {
        boolean hit = self.hurtTime > 0 && self.hurtTime == self.hurtDuration;
        //?} else
        /*boolean hit = self.damagedTimer > 0 && self.damagedTimer == self.damagedTime;*/
        if (hit) clearlyarmored$ticksShown = 100;
        else if (clearlyarmored$ticksShown > 0) clearlyarmored$ticksShown--;
    }

    @Override
    public boolean clearlyarmored$recentlyHit() {
        return clearlyarmored$ticksShown > 0;
    }

    /** Rules look at a lot, so each player is worked out once per tick's length and not once per piece per frame. */
    @Override
    public float clearlyarmored$opacity(Piece piece) {
        long now = System.nanoTime() / 50_000_000;
        if (clearlyarmored$worked != now) {
            clearlyarmored$worked = now;
            //? if >=1.21.1 {
            for (Piece each : Piece.values()) clearlyarmored$opacities[each.ordinal()] = ArmorFade.work((Player) (Object) this, each);
            //?} else
            /*for (Piece each : Piece.values()) clearlyarmored$opacities[each.ordinal()] = ArmorFade.work((PlayerEntity) (Object) this, each);*/
        }
        return clearlyarmored$opacities[piece.ordinal()];
    }
}
