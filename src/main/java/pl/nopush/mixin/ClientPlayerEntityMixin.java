package pl.nopush.mixin;

import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayerEntity.class)
public abstract class ClientPlayerEntityMixin {

    // Anuluje wypychanie gracza z bloków (to ono "wyrzuca" cię po perle w blok).
    @Inject(method = "pushOutOfBlocks(DD)V", at = @At("HEAD"), cancellable = true)
    private void nopush$cancelPush(double x, double z, CallbackInfo ci) {
        ci.cancel();
    }
}
