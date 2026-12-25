package mix.clearlyarmored;

import net.minecraft.client.Minecraft;
//? if >=26.1 {
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.item.equipment.Equippable;
//?}
//? if >=1.21.11 {
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
//? if >=26.2 {
import net.minecraft.world.entity.EntityTypes;
//?} else
/*import net.minecraft.world.entity.EntityType;*/
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.PlayerModelPart;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
//?} else if >=1.21.1 {
/*import com.mojang.blaze3d.platform.Lighting;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.PlayerSkin;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.PlayerModelPart;
import net.minecraft.world.item.ArmorMaterials;
import org.joml.Quaternionf;
*///?} else {
/*import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import net.minecraft.client.render.model.ModelPart;
import net.minecraft.client.render.model.PlayerModelPart;
import net.minecraft.client.render.model.entity.HumanoidModel;
import net.minecraft.client.render.model.entity.PlayerModel;
import net.minecraft.client.render.platform.GlStateManager;
import net.minecraft.client.render.platform.Lighting;
import net.minecraft.client.resource.skin.DefaultSkinUtils;
import net.minecraft.entity.living.player.PlayerEntity;
import net.minecraft.resource.Identifier;
*///?}

/** You in diamond armor, for settings opened from the title screen, where the game has no player to draw. */
final class MenuPlayer {
    private MenuPlayer() {
    }

    //? if >=1.21.11 {
    static AvatarRenderState state;

    static AvatarRenderState state() {
        var minecraft = Minecraft.getInstance();
        if (state == null) {
            state = new AvatarRenderState();
            state.entityType = /*? if >=26.2 {*/EntityTypes/*?} else {*//*EntityType*//*?}*/.PLAYER;
            state.boundingBoxWidth = 0.6F;
            state.boundingBoxHeight = 1.8F;
            state.lightCoords = 0xF000F0;
            state.headEquipment = armor(Items.DIAMOND_HELMET, EquipmentSlot.HEAD);
            state.chestEquipment = armor(Items.DIAMOND_CHESTPLATE, EquipmentSlot.CHEST);
            state.legsEquipment = armor(Items.DIAMOND_LEGGINGS, EquipmentSlot.LEGS);
            state.feetEquipment = armor(Items.DIAMOND_BOOTS, EquipmentSlot.FEET);
        }
        state.skin = minecraft.getSkinManager().createLookup(minecraft.getGameProfile(), false).get();
        state.showHat = minecraft.options.isModelPartEnabled(PlayerModelPart.HAT);
        state.showJacket = minecraft.options.isModelPartEnabled(PlayerModelPart.JACKET);
        state.showLeftSleeve = minecraft.options.isModelPartEnabled(PlayerModelPart.LEFT_SLEEVE);
        state.showRightSleeve = minecraft.options.isModelPartEnabled(PlayerModelPart.RIGHT_SLEEVE);
        state.showLeftPants = minecraft.options.isModelPartEnabled(PlayerModelPart.LEFT_PANTS_LEG);
        state.showRightPants = minecraft.options.isModelPartEnabled(PlayerModelPart.RIGHT_PANTS_LEG);
        return state;
    }

    private static ItemStack armor(Item item, EquipmentSlot slot) {
        //? if >=26.1 {
        // Items only get their own components once a world loads
        var equippable = Equippable.builder(slot).setAsset(EquipmentAssets.DIAMOND).build();
        return new ItemStack(Holder.direct(item, DataComponentMap.builder().set(DataComponents.EQUIPPABLE, equippable).build()), 1, DataComponentPatch.EMPTY);
        //?} else
        /*return new ItemStack(item);*/
    }
    //?} else if >=1.21.1 {
    /*static void draw(GuiGraphics graphics, int width, int height, int mouseX, int mouseY) {
        var minecraft = Minecraft.getInstance();
        float turn = (float) Math.atan((width / 2f - mouseX) / 40) * 20, tilt = (float) Math.atan((mouseY - height / 2f) / 40) * 20;
        int size = height * 2 / 5;
        PoseStack pose = graphics.pose();
        pose.pushPose();
        pose.translate(width / 2f, height / 2f, 50);
        pose.scale(size, size, -size);
        pose.translate(0, 0.9F, 0);
        pose.mulPose(new Quaternionf().rotateZ((float) Math.PI).rotateX((float) Math.toRadians(-tilt)).rotateY((float) Math.toRadians(-turn)));
        pose.scale(-0.9375F, -0.9375F, 0.9375F);
        pose.translate(0, -1.501F, 0);
        Lighting.setupForEntityInInventory();

        PlayerSkin skin = minecraft.getSkinManager().getInsecureSkin(minecraft.getGameProfile());
        boolean slim = skin.model() == PlayerSkin.Model.SLIM;
        var models = minecraft.getEntityModels();
        var body = new PlayerModel<LivingEntity>(models.bakeLayer(slim ? ModelLayers.PLAYER_SLIM : ModelLayers.PLAYER), slim);
        body.young = false;
        look(body, turn, tilt);
        body.hat.visible = minecraft.options.isModelPartEnabled(PlayerModelPart.HAT);
        body.jacket.visible = minecraft.options.isModelPartEnabled(PlayerModelPart.JACKET);
        body.leftSleeve.visible = minecraft.options.isModelPartEnabled(PlayerModelPart.LEFT_SLEEVE);
        body.rightSleeve.visible = minecraft.options.isModelPartEnabled(PlayerModelPart.RIGHT_SLEEVE);
        body.leftPants.visible = minecraft.options.isModelPartEnabled(PlayerModelPart.LEFT_PANTS_LEG);
        body.rightPants.visible = minecraft.options.isModelPartEnabled(PlayerModelPart.RIGHT_PANTS_LEG);
        body.renderToBuffer(pose, graphics.bufferSource().getBuffer(RenderType.entityTranslucent(skin.texture())), LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY);

        var inner = new HumanoidModel<LivingEntity>(models.bakeLayer(slim ? ModelLayers.PLAYER_SLIM_INNER_ARMOR : ModelLayers.PLAYER_INNER_ARMOR));
        var outer = new HumanoidModel<LivingEntity>(models.bakeLayer(slim ? ModelLayers.PLAYER_SLIM_OUTER_ARMOR : ModelLayers.PLAYER_OUTER_ARMOR));
        look(outer, turn, tilt);
        armor(graphics, false, List.of(outer.body, outer.rightArm, outer.leftArm));
        armor(graphics, true, List.of(inner.body, inner.rightLeg, inner.leftLeg));
        armor(graphics, false, List.of(outer.rightLeg, outer.leftLeg));
        armor(graphics, false, List.of(outer.head, outer.hat));
        graphics.flush();
        pose.popPose();
        Lighting.setupFor3DItems();
    }

    private static void look(HumanoidModel<?> model, float turn, float tilt) {
        model.head.setRotation((float) Math.toRadians(tilt), (float) Math.toRadians(turn), 0);
        model.hat.copyFrom(model.head);
    }

    private static void armor(GuiGraphics graphics, boolean inner, List<ModelPart> parts) {
        var texture = ArmorMaterials.DIAMOND.value().layers().getFirst().texture(inner);
        ArmorFade.draw(ArmorFade.general(), () -> {
            var buffer = graphics.bufferSource().getBuffer(ArmorFade.current < 1 ? ArmorFade.translucent(texture) : RenderType.armorCutoutNoCull(texture));
            for (ModelPart part : parts) part.render(graphics.pose(), buffer, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, ArmorFade.tint(-1));
        });
    }
    *///?} else {
    /*private static Identifier skin;
    private static boolean slim;
    // The game never frees a model's display lists, so these are kept
    private static PlayerModel wide, thin;
    private static HumanoidModel inner, outer;

    static void draw(int width, int height, int mouseX, int mouseY) {
        if (skin == null) {
            wide = new PlayerModel(0, false);
            thin = new PlayerModel(0, true);
            inner = new HumanoidModel(0.5F);
            outer = new HumanoidModel(1);
            GameProfile profile = Minecraft.getInstance().getSession().getProfile();
            UUID id = PlayerEntity.getUuid(profile);
            skin = DefaultSkinUtils.getDefaultSkin(id);
            slim = DefaultSkinUtils.getDefaultModelType(id).equals("slim");
            Minecraft.getInstance().getSkinManager().register(profile, (type, location, texture) -> {
                if (type != MinecraftProfileTexture.Type.SKIN) return;
                skin = location;
                slim = "slim".equals(texture.getMetadata("model"));
            }, false);
        }
        float turn = (float) Math.atan((width / 2f - mouseX) / 40) * 20, tilt = (float) Math.atan((mouseY - height / 4f) / 40) * 20;
        int size = height * 2 / 5;
        GlStateManager.enableColorMaterial();
        GlStateManager.pushMatrix();
        GlStateManager.translatef(width / 2, height * 9 / 10, 50);
        GlStateManager.scalef(-size, size, size);
        GlStateManager.rotatef(180, 0, 0, 1);
        GlStateManager.rotatef(135, 0, 1, 0);
        Lighting.turnOn();
        GlStateManager.rotatef(-135, 0, 1, 0);
        GlStateManager.rotatef(tilt, 1, 0, 0);
        GlStateManager.rotatef(180 - turn, 0, 1, 0);
        GlStateManager.enableRescaleNormal();
        GlStateManager.scalef(-0.9375F, -0.9375F, 0.9375F);
        GlStateManager.translatef(0, -1.5078125F, 0);
        GlStateManager.disableCull();
        GlStateManager.enableAlphaTest();

        PlayerModel body = slim ? thin : wide;
        look(body, turn, tilt);
        Set<PlayerModelPart> shown = Minecraft.getInstance().options.getPlayerModelParts();
        body.hat.visible = shown.contains(PlayerModelPart.HAT);
        body.jacket.visible = shown.contains(PlayerModelPart.JACKET);
        body.leftSleeve.visible = shown.contains(PlayerModelPart.LEFT_SLEEVE);
        body.rightSleeve.visible = shown.contains(PlayerModelPart.RIGHT_SLEEVE);
        body.leftPants.visible = shown.contains(PlayerModelPart.LEFT_PANTS_LEG);
        body.rightPants.visible = shown.contains(PlayerModelPart.RIGHT_PANTS_LEG);
        render(skin, List.of(body.head, body.body, body.rightArm, body.leftArm, body.rightLeg, body.leftLeg,
            body.hat, body.jacket, body.leftSleeve, body.rightSleeve, body.leftPants, body.rightPants));

        look(outer, turn, tilt);
        armor(1, List.of(outer.body, outer.rightArm, outer.leftArm));
        armor(2, List.of(inner.body, inner.rightLeg, inner.leftLeg));
        armor(1, List.of(outer.rightLeg, outer.leftLeg));
        armor(1, List.of(outer.head, outer.hat));

        GlStateManager.enableCull();
        GlStateManager.popMatrix();
        Lighting.turnOff();
        GlStateManager.disableRescaleNormal();
        GlStateManager.disableColorMaterial();
    }

    private static void look(HumanoidModel model, float turn, float tilt) {
        model.head.rotationX = model.hat.rotationX = (float) Math.toRadians(tilt);
        model.head.rotationY = model.hat.rotationY = (float) Math.toRadians(turn);
    }

    private static void armor(int layer, List<ModelPart> parts) {
        ArmorFade.draw(ArmorFade.general(), alpha -> {
            GlStateManager.color4f(1, 1, 1, alpha);
            render(new Identifier("textures/models/armor/diamond_layer_" + layer + ".png"), parts);
        });
    }

    private static void render(Identifier texture, List<ModelPart> parts) {
        Minecraft.getInstance().getTextureManager().bind(texture);
        for (ModelPart part : parts) part.render(0.0625F);
    }
    *///?}
}
