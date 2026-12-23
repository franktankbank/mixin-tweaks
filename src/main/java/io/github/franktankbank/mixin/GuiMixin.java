package io.github.franktankbank.mixin;

import io.github.franktankbank.config.MixinTweaksConfig;

import net.minecraft.client.gui.Gui;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public class GuiMixin {
    @Inject(
            method = "extractSelectedItemName",
            at = @At("HEAD"),
            cancellable = true
    )
    private void init(CallbackInfo info) {
        if (MixinTweaksConfig.getConfig().DisableHeldItemTooltips) {
            info.cancel();
        }
    }
}
