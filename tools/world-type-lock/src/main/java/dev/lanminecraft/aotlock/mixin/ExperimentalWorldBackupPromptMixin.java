package dev.lanminecraft.aotlock.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "net.minecraft.class_7196", remap = false)
public abstract class ExperimentalWorldBackupPromptMixin {
    @Inject(method = "method_41898(Lnet/minecraft/class_32$class_5143;ZLjava/lang/Runnable;Ljava/lang/Runnable;)V",
            at = @At("HEAD"), cancellable = true, require = 1, remap = false)
    private void aot$skipExperimentalBackupPrompt(@Coerce Object session, boolean customized,
            Runnable proceed, Runnable cancel, CallbackInfo callback) {
        if (customized) return;

        proceed.run();
        callback.cancel();
    }
}
