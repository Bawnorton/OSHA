package com.bawnorton.osha.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import javax.annotation.Nullable;

@Mixin(Level.class)
abstract class LevelMixin {
	@Shadow
	@Nullable
	public abstract BlockEntity getBlockEntity(BlockPos pos);

	@Shadow
	public abstract boolean setBlock(BlockPos pos, BlockState state, int flags, int recursionLeft);

	@WrapMethod(
			method = "setBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;II)Z"
	)
	protected boolean recordPlacedSigns(BlockPos pos, BlockState state, int flags, int recursionLeft, Operation<Boolean> original) {
		return original.call(pos, state, flags, recursionLeft);
	}
}
