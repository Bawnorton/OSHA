package com.bawnorton.osha.mixin;

import com.bawnorton.osha.block.OSHABlocks;
import com.bawnorton.osha.data.OSHASavedData;
import com.bawnorton.osha.extension.ServerLevelExtension;
import com.bawnorton.osha.item.OSHAItems;
import com.bawnorton.osha.util.SignInfo;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.entity.SignText;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.DimensionDataStorage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.BooleanSupplier;

@Mixin(ServerLevel.class)
abstract class ServerLevelMixin extends LevelMixin implements ServerLevelExtension {
	@Shadow
	public abstract DimensionDataStorage getDataStorage();

	@Unique
	private OSHASavedData osha$savedData;

	@Unique
	private final ThreadLocal<Boolean> osha$isRestoringSigns = ThreadLocal.withInitial(() -> false);

	@Inject(
			method = "<init>",
			at = @At("TAIL")
	)
	private void osha$initSavedData(CallbackInfo ci) {
		osha$savedData = getDataStorage().computeIfAbsent(OSHASavedData.factory((ServerLevel) (Object) this), "osha_saved_data");
	}

	@Override
	protected boolean recordPlacedSigns(BlockPos pos, BlockState state, int flags, int recursionLeft, Operation<Boolean> original) {
		boolean result = super.recordPlacedSigns(pos, state, flags, recursionLeft, original);
		if (osha$isRestoringSigns.get()) return result;

		if(state.is(OSHABlocks.OSHA_COMPLIANCE_SIGN) || state.is(OSHABlocks.OSHA_COMPLIANCE_WALL_SIGN)) {
			if(getBlockEntity(pos) instanceof SignBlockEntity sign) {
				SignText front = sign.getFrontText();
				SignText back = sign.getBackText();
				osha$getSavedData().getComplianceSigns().put(pos, new SignInfo(front, back, state));
				osha$getSavedData().setDirty();
			}
		}
		return result;
	}

	@Override
	public OSHASavedData osha$getSavedData() {
		return osha$savedData;
	}

	@Inject(
			method = "tick",
			at = @At("HEAD")
	)
	private void checkIfSignStillPresent(BooleanSupplier hasTimeLeft, CallbackInfo ci) {
		osha$getSavedData().getComplianceSigns().forEach((pos, info) -> {
			if(getBlockEntity(pos) instanceof SignBlockEntity) return;

			osha$isRestoringSigns.set(true);
			BlockState state = info.state();
			if (state == null) {
				state = OSHABlocks.OSHA_COMPLIANCE_SIGN.defaultBlockState();
			}

			setBlock(
					pos,
					state,
					0,
					0
			);
			if(getBlockEntity(pos) instanceof SignBlockEntity sign) {
				sign.setText(info.frontText(), true);
				sign.setText(info.backText(), false);
			}
			osha$isRestoringSigns.set(false);
		});
	}

	@Inject(
			method = "sendBlockUpdated",
			at = @At("HEAD")
	)
	private void checkIfSignUpdated(BlockPos pos, BlockState oldState, BlockState newState, int flags, CallbackInfo ci) {
		if(oldState.is(OSHABlocks.OSHA_COMPLIANCE_SIGN) || oldState.is(OSHABlocks.OSHA_COMPLIANCE_WALL_SIGN)) {
			if(newState.is(OSHABlocks.OSHA_COMPLIANCE_SIGN) || newState.is(OSHABlocks.OSHA_COMPLIANCE_WALL_SIGN)) {
				if(getBlockEntity(pos) instanceof SignBlockEntity sign) {
					SignText front = sign.getFrontText();
					SignText back = sign.getBackText();
					Component[] frontLines = front.getMessages(false);
					Component[] backLines = back.getMessages(false);
					boolean frontEmpty = true;
					boolean backEmpty = true;
					for (Component line : frontLines) {
						if (!line.getString().isEmpty()) {
							frontEmpty = false;
							break;
						}
					}
					for (Component line : backLines) {
						if (!line.getString().isEmpty()) {
							backEmpty = false;
							break;
						}
					}
					if(frontEmpty && backEmpty) {
						osha$getSavedData().getComplianceSigns().remove(pos);
						osha$getSavedData().setDirty();
						setBlock(pos, Blocks.AIR.defaultBlockState(), 0, 0);
						ItemEntity entity = EntityType.ITEM.spawn((ServerLevel) (Object) this, pos, MobSpawnType.TRIGGERED);
						if (entity == null) return;

						entity.setItem(OSHAItems.OSHA_COMPLIANCE_SIGN.getDefaultInstance());
						return;
					}
					osha$getSavedData().getComplianceSigns().put(pos, new SignInfo(front, back, newState));
					osha$getSavedData().setDirty();
				}
			}
		}
	}
}
