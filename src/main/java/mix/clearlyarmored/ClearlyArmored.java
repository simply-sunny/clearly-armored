package mix.clearlyarmored;

import net.fabricmc.api.ClientModInitializer;

public final class ClearlyArmored implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClearlyArmoredConfig.INSTANCE.preload();
    }
}
