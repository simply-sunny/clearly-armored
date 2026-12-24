package mix.armortweaks;

import net.fabricmc.api.ClientModInitializer;

public final class ArmorTweaks implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ArmorTweaksConfig.INSTANCE.preload();
    }
}
