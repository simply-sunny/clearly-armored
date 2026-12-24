package mix.armortweaks;

import net.minecraft.client.Minecraft;
//? if >=1.21.11 {
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
//?}

public final class ArmorFade {
    /** Opacity of the armor being drawn right now. */
    public static float current = 1;

    private ArmorFade() {
    }

    public static float of(Object entity) {
        if (!(entity instanceof HitTimer player)) return 1;
        if (entity != Minecraft.getInstance().player && !ArmorTweaksConfig.otherPlayers) return 1;
        if (ArmorTweaksConfig.hideArmor && !(ArmorTweaksConfig.showWhenHit && player.armortweaks$recentlyHit())) return 0;
        return ArmorTweaksConfig.opacity / 100;
    }

    //? if >=1.21.11 {
    public static float ofState(EntityRenderState state) {
        var level = Minecraft.getInstance().level;
        return level != null && state instanceof AvatarRenderState avatar ? of(level.getEntity(avatar.id)) : 1;
    }
    //?}

    public static int tint(int argb) {
        return Math.round((argb >>> 24) * current) << 24 | argb & 0xFFFFFF;
    }
}
