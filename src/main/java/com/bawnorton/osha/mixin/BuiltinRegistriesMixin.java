package com.bawnorton.osha.mixin;

import com.bawnorton.osha.registry.OSHARegistries;
import net.minecraft.core.registries.BuiltInRegistries;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BuiltInRegistries.class)
abstract class BuiltinRegistriesMixin {
	@Inject(
			method = "createContents",
			at = @At("TAIL")
	)
	private static void createOSHAContent(CallbackInfo ci) {
		OSHARegistries.createContent();
	}
}
