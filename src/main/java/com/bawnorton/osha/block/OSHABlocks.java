package com.bawnorton.osha.block;

import com.bawnorton.osha.OSHA;
import com.bawnorton.osha.block.state.OSHAWoodTypes;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.StandingSignBlock;
import net.minecraft.world.level.block.WallSignBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

public class OSHABlocks {
	public static final Block OSHA_COMPLIANCE_SIGN = register(
			"compliance_sign",
			new OSHAStandingSignBlock(
					OSHAWoodTypes.OSHA_WOOD_TYPE,
					BlockBehaviour.Properties.of()
							.mapColor(MapColor.WOOD)
							.forceSolidOn()
							.instrument(NoteBlockInstrument.BASS)
							.noCollission()
							.strength(-1.0F)
							.pushReaction(PushReaction.BLOCK)
			)
	);

	public static final Block OSHA_COMPLIANCE_WALL_SIGN = register(
			"compliance_wall_sign",
			new OSHAWallSignBlock(
					OSHAWoodTypes.OSHA_WOOD_TYPE,
					BlockBehaviour.Properties.of()
							.mapColor(MapColor.WOOD)
							.forceSolidOn()
							.instrument(NoteBlockInstrument.BASS)
							.noCollission()
							.strength(-1.0F)
							.dropsLike(OSHA_COMPLIANCE_SIGN)
							.pushReaction(PushReaction.BLOCK)
			)
	);

	private static <T extends Block> T register(String name, T block) {
		return Registry.register(BuiltInRegistries.BLOCK, OSHA.rl(name), block);
	}

	public static void init() {
		// no-op
	}
}
