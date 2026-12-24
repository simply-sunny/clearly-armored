package mix.armortweaks;

import net.minecraft.client.Minecraft;
//? if >=1.21.11 {
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
//?}
//? if 1.21.1 {
/*import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
*///?}

public final class ArmorFade {
    /** Opacity of the armor being drawn right now. */
    public static float current = 1;

    private ArmorFade() {
    }

    //? if 1.21.1 {
    /*// Draws faded armor at 0% first: that only fills the depth buffer, so the far side can't show through the near side
    public static void draw(float opacity, Runnable armor) {
        if (opacity == 0) return;
        if (opacity < 1) {
            current = 0;
            armor.run();
        }
        current = opacity;
        armor.run();
        current = 1;
    }

    // Shader packs may drop the 0% pass, so the visible one skips the far side itself too. Under 10% that type draws nothing
    public static RenderType translucent(ResourceLocation texture) {
        return current >= 0.1F ? RenderType.entityTranslucentCull(texture) : RenderType.entityTranslucent(texture, false);
    }
    *///?}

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
