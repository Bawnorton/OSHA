package com.bawnorton.osha.mixin;

import com.bawnorton.osha.block.OSHABlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerPlayerGameMode;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayerGameMode.class)
abstract class ServerPlayerGameModeMixin {
	@Shadow
	@Final
	protected ServerPlayer player;

	@Shadow
	protected ServerLevel level;

	@Inject(
			method = "handleBlockBreakAction",
			at = @At("HEAD"),
			cancellable = true
	)
	private void preventOSHAComplianceSignBreaking(BlockPos pos, ServerboundPlayerActionPacket.Action action, Direction face, int maxBuildHeight, int sequence, CallbackInfo ci) {
		BlockState state = level.getBlockState(pos);
		if(state.is(OSHABlocks.OSHA_COMPLIANCE_SIGN) || state.is(OSHABlocks.OSHA_COMPLIANCE_WALL_SIGN)) {
			ci.cancel();
		}
	}
}
