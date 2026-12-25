package mix.clearlyarmored;

import net.minecraft.client.Minecraft;
//? if >=1.21.11 {
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
//?}
//? if 1.21.1 {
/*import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
*///?}
//? if >=1.21.1 {
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
//?} else {
/*import net.minecraft.client.render.platform.GlStateManager;
import net.minecraft.entity.living.player.PlayerEntity;
*///?}

public final class ArmorFade {
    /** Opacity of the armor being drawn right now. */
    public static float current = 1;

    private ArmorFade() {
    }

    //? if <1.21.1 {
    /*// Draws faded armor without colour first: that only fills the depth buffer, so the far side can't show through the near side
    public static void draw(float opacity, FloatConsumer armor) {
        if (opacity == 0) return;
        if (opacity < 1) {
            current = opacity;
            GlStateManager.colorMask(false, false, false, false);
            armor.accept(1);
            GlStateManager.colorMask(true, true, true, true);
            GlStateManager.enableBlend();
            GlStateManager.blendFuncSeparate(770, 771, 1, 0);
            GlStateManager.alphaFunc(516, 0);
        }
        armor.accept(opacity);
        if (opacity < 1) {
            GlStateManager.alphaFunc(516, 0.1F);
            GlStateManager.disableBlend();
            GlStateManager.color4f(1, 1, 1, 1);
        }
        current = 1;
    }

    public interface FloatConsumer {
        void accept(float alpha);
    }
    *///?}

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

    public static float of(Object entity, Piece piece) {
        return entity instanceof ArmorWearer wearer ? wearer.clearlyarmored$opacity(piece) : 1;
    }

    //? if >=1.21.11 {
    public static float ofState(EntityRenderState state, Piece piece) {
        if (state == MenuPlayer.state) return general();
        var level = Minecraft.getInstance().level;
        return level != null && state instanceof AvatarRenderState avatar ? of(level.getEntity(avatar.id), piece) : 1;
    }
    //?}

    //? if >=1.21.1 {
    public static Piece piece(EquipmentSlot slot) {
        return switch (slot) {
            case HEAD -> Piece.HELMET;
            case LEGS -> Piece.LEGGINGS;
            case FEET -> Piece.BOOTS;
            default -> Piece.CHESTPLATE;
        };
    }
    //?}

    //? if >=1.21.1 {
    public static float work(Player player, Piece piece) {
    //?} else
    /*public static float work(PlayerEntity player, Piece piece) {*/
        boolean general = (player == Minecraft.getInstance().player || ClearlyArmoredConfig.otherPlayers)
            //? if >=1.21.1
            && piece != Piece.ELYTRA
            && (piece != Piece.HEAD || ClearlyArmoredConfig.hideHeads);
        boolean hidden = general && ClearlyArmoredConfig.hideArmor
            && !(ClearlyArmoredConfig.showWhenHit && ((ArmorWearer) player).clearlyarmored$recentlyHit());
        boolean inGame = Minecraft.getInstance().player != null;
        for (ArmorRule rule : ClearlyArmoredConfig.rules) {
            if (inGame && rule.enabled && (!hidden || rule.beatsToggle) && rule.matches(player, piece)) return rule.opacity / 100;
        }
        return hidden ? 0 : general ? ClearlyArmoredConfig.opacity / 100 : 1;
    }

    /** What the General settings alone give your own armor. */
    public static float general() {
        return ClearlyArmoredConfig.hideArmor ? 0 : ClearlyArmoredConfig.opacity / 100;
    }

    public static int tint(int argb) {
        return Math.round((argb >>> 24) * current) << 24 | argb & 0xFFFFFF;
    }
}
