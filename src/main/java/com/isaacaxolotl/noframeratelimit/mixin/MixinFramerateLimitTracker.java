package com.isaacaxolotl.noframeratelimit.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.mojang.blaze3d.platform.FramerateLimitTracker;
import com.mojang.blaze3d.platform.FramerateLimitTracker.FramerateThrottleReason;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(FramerateLimitTracker.class)
public class MixinFramerateLimitTracker {
    @ModifyReturnValue(method = "getThrottleReason", at = @At("RETURN"))
    private FramerateThrottleReason disableMenuFramerateLimitThrottle (FramerateThrottleReason originalReason) {
        if (originalReason == FramerateThrottleReason.OUT_OF_LEVEL_MENU) {
            return FramerateThrottleReason.NONE;
        } else {
            return originalReason;
        }
    }
}
