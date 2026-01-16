package com.bawnorton.osha.data;

import com.bawnorton.osha.util.SignInfo;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;

import java.util.HashMap;
import java.util.Map;

public class OSHASavedData extends SavedData {
	private final Map<BlockPos, SignInfo> complianceSigns = new HashMap<>();
	private final ServerLevel level;

	public static SavedData.Factory<OSHASavedData> factory(ServerLevel level) {
		return new SavedData.Factory<>(() -> new OSHASavedData(level), (tag, provider) -> load(level, tag), null);
	}

	public OSHASavedData(ServerLevel level) {
		this.level = level;
		this.setDirty();
	}

	public Map<BlockPos, SignInfo> getComplianceSigns() {
		return complianceSigns;
	}

	public static OSHASavedData load(ServerLevel level, CompoundTag tag) {
		OSHASavedData savedData = new OSHASavedData(level);
		CompoundTag signs = tag.getCompound("complianceSigns");
		for (String key : signs.getAllKeys()) {
			CompoundTag signTag = signs.getCompound(key);
			BlockPos pos = BlockPos.of(Long.parseLong(key));
			SignInfo info = SignInfo.fromTag(signTag);
			savedData.complianceSigns.put(pos, info);
		}
		return savedData;
	}

	@Override
	public CompoundTag save(CompoundTag tag, HolderLookup.Provider registries) {
		CompoundTag signs = new CompoundTag();
		for (Map.Entry<BlockPos, SignInfo> entry : complianceSigns.entrySet()) {
			CompoundTag signTag = entry.getValue().toTag();
			signs.put(Long.toString(entry.getKey().asLong()), signTag);
		}
		tag.put("complianceSigns", signs);
		return tag;
	}
}
