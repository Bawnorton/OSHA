package com.bawnorton.osha.block.state;

import com.bawnorton.osha.OSHA;
import com.bawnorton.osha.mixin.accessor.WoodTypeAccessor;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;

public class OSHAWoodTypes {
	public static final WoodType OSHA_WOOD_TYPE = register("wood");

	private static WoodType register(String id) {
		String name = OSHA.rl(id).toString();
		WoodType woodType = new WoodType(
				name,
				BlockSetType.IRON,
				SoundType.METAL,
				SoundType.HANGING_SIGN,
				SoundEvents.FENCE_GATE_CLOSE,
				SoundEvents.FENCE_GATE_OPEN
		);
		WoodTypeAccessor.getWoodTypes().put(name, woodType);
		return woodType;
	}
}
