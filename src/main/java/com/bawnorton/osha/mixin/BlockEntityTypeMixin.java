package com.bawnorton.osha.mixin;

import com.bawnorton.osha.block.OSHABlocks;
import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import org.apache.commons.lang3.ArrayUtils;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(BlockEntityType.class)
abstract class BlockEntityTypeMixin {
	@Definition(id = "register", method = "Lnet/minecraft/world/level/block/entity/BlockEntityType;register(Ljava/lang/String;Lnet/minecraft/world/level/block/entity/BlockEntityType$Builder;)Lnet/minecraft/world/level/block/entity/BlockEntityType;")
	@Definition(id = "of", method = "Lnet/minecraft/world/level/block/entity/BlockEntityType$Builder;of(Lnet/minecraft/world/level/block/entity/BlockEntityType$BlockEntitySupplier;[Lnet/minecraft/world/level/block/Block;)Lnet/minecraft/world/level/block/entity/BlockEntityType$Builder;")
	@Expression("register('sign', of(?, @(?)))")
	@ModifyExpressionValue(
			method = "<clinit>",
			at = @At("MIXINEXTRAS:EXPRESSION")
	)
	private static Block[] addSignBlocks(Block[] original) {
		return ArrayUtils.addAll(original, OSHABlocks.OSHA_COMPLIANCE_SIGN, OSHABlocks.OSHA_COMPLIANCE_WALL_SIGN);
	}
}
