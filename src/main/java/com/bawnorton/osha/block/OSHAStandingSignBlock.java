package com.bawnorton.osha.block;

import com.bawnorton.osha.OSHA;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.StandingSignBlock;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.WoodType;

public class OSHAStandingSignBlock extends StandingSignBlock {
	public OSHAStandingSignBlock(WoodType type, Properties properties) {
		super(type, properties);
	}

	@Override
	protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
		return true;
	}

	@Override
	public void openTextEdit(Player player, SignBlockEntity signEntity, boolean isFrontText) {
		if (OSHA.isOfficer(player.getUUID())) {
			super.openTextEdit(player, signEntity, isFrontText);
		} else {
			player.displayClientMessage(Component.translatable("message.osha.cannot_edit_sign"), true);
		}
	}
}
