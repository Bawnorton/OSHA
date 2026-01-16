package com.bawnorton.osha.util;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.world.level.block.entity.SignText;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public record SignInfo(SignText frontText, SignText backText, @Nullable BlockState state) {
	public static SignInfo fromTag(CompoundTag signTag) {
		SignText frontText = SignText.DIRECT_CODEC.parse(NbtOps.INSTANCE, signTag.getCompound("frontText")).result().orElse(new SignText());
		SignText backText = SignText.DIRECT_CODEC.parse(NbtOps.INSTANCE, signTag.getCompound("backText")).result().orElse(new SignText());
		BlockState state = BlockState.CODEC.parse(NbtOps.INSTANCE, signTag.getCompound("blockState")).result().orElse(null);
		return new SignInfo(frontText, backText, state);
	}

	public CompoundTag toTag() {
		CompoundTag signTag = new CompoundTag();
		SignText.DIRECT_CODEC.encodeStart(NbtOps.INSTANCE, frontText).result().ifPresent(tag -> signTag.put("frontText", tag));
		SignText.DIRECT_CODEC.encodeStart(NbtOps.INSTANCE, backText).result().ifPresent(tag -> signTag.put("backText", tag));
		if (state != null) {
			BlockState.CODEC.encodeStart(NbtOps.INSTANCE, state).result().ifPresent(tag -> signTag.put("blockState", tag));
		}
		return signTag;
	}
}
