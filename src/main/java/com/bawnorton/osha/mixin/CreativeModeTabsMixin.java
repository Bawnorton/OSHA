package com.bawnorton.osha.mixin;

import com.bawnorton.osha.item.OSHAItems;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CreativeModeTabs.class)
abstract class CreativeModeTabsMixin {
	@Inject(
			//? if fabric {
			method = "method_51325",
			//?} else {
			/*method = "lambda$bootstrap$20",
			*///?}
			at = @At(
					value = "FIELD",
					target = "Lnet/minecraft/world/item/Items;LEATHER_HORSE_ARMOR:Lnet/minecraft/world/item/Item;",
					opcode = Opcodes.GETSTATIC
			)
	)
	private static void addOSHAArmour(CreativeModeTab.ItemDisplayParameters itemDisplayParameters, CreativeModeTab.Output output, CallbackInfo ci) {
		output.accept(OSHAItems.OSHA_HELMET);
		output.accept(OSHAItems.OSHA_CHESTPLATE);
		output.accept(OSHAItems.OSHA_LEGGINGS);
		output.accept(OSHAItems.OSHA_BOOTS);
	}

	@Inject(
			//? if fabric {
			method = "method_51332",
			//?} else {
			/*method = "lambda$bootstrap$11",
			*///?}
			at = @At(
					value = "FIELD",
					target = "Lnet/minecraft/world/item/Items;CHEST:Lnet/minecraft/world/item/Item;",
					opcode = Opcodes.GETSTATIC
			)
	)
	private static void addOSHASign(CreativeModeTab.ItemDisplayParameters itemDisplayParameters, CreativeModeTab.Output output, CallbackInfo ci) {
		output.accept(OSHAItems.OSHA_COMPLIANCE_SIGN);
	}
}
