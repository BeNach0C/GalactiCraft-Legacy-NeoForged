/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.dimension;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.saveddata.SavedData;

/**
 * Overworld-persisted registry of player Space Stations, access lists, and spin physics state.
 */
public class SpaceStationData extends SavedData {
    private static final String DATA_NAME = "galacticraft_space_stations";

    public static final class StationEntry {
        private final int id;
        private final UUID ownerUuid;
        private String ownerName;
        private String stationName;
        private final BlockPos center;
        private final Set<String> allowedPlayers = new HashSet<>();
        private boolean allowAll;
        private boolean generated;
        private float spinAngle;
        private float angularVelocity;
        private int thrustersPlus;
        private int thrustersMinus;

        public StationEntry(int id, UUID ownerUuid, String ownerName, String stationName, BlockPos center) {
            this.id = id;
            this.ownerUuid = ownerUuid;
            this.ownerName = ownerName;
            this.stationName = stationName;
            this.center = center;
        }

        public int id() {
            return id;
        }

        public UUID ownerUuid() {
            return ownerUuid;
        }

        public String ownerName() {
            return ownerName;
        }

        public String stationName() {
            return stationName;
        }

        public BlockPos center() {
            return center;
        }

        public boolean isAllowAll() {
            return allowAll;
        }

        public void setAllowAll(boolean allowAll) {
            this.allowAll = allowAll;
        }

        public boolean isGenerated() {
            return generated;
        }

        public void setGenerated(boolean generated) {
            this.generated = generated;
        }

        public float spinAngle() {
            return spinAngle;
        }

        public float angularVelocity() {
            return angularVelocity;
        }

        public int thrustersPlus() {
            return thrustersPlus;
        }

        public int thrustersMinus() {
            return thrustersMinus;
        }

        public boolean canAccess(Player player) {
            return ownerUuid.equals(player.getUUID())
                    || allowAll
                    || allowedPlayers.contains(player.getScoreboardName().toLowerCase(Locale.ROOT));
        }

        public Set<String> allowedPlayers() {
            return Collections.unmodifiableSet(allowedPlayers);
        }
    }

    private final Map<Integer, StationEntry> stations = new LinkedHashMap<>();
    private int nextId = 0;

    public static SpaceStationData get(MinecraftServer server) {
        return server.overworld().getDataStorage().computeIfAbsent(
                new SavedData.Factory<>(SpaceStationData::new, SpaceStationData::load),
                DATA_NAME);
    }

    public StationEntry createStation(ServerPlayer owner) {
        StationEntry existing = findOwnedStation(owner.getUUID());
        if (existing != null) {
            return existing;
        }
        int id = this.nextId++;
        BlockPos center = new BlockPos(SpinPhysics.stationCenterX(id), SpinPhysics.STATION_Y, 0);
        String name = owner.getScoreboardName() + "'s Space Station";
        StationEntry entry = new StationEntry(id, owner.getUUID(), owner.getScoreboardName(), name, center);
        this.stations.put(id, entry);
        this.setDirty();
        return entry;
    }

    public StationEntry getById(int id) {
        return this.stations.get(id);
    }

    public StationEntry findOwnedStation(UUID ownerUuid) {
        for (StationEntry entry : this.stations.values()) {
            if (entry.ownerUuid().equals(ownerUuid)) {
                return entry;
            }
        }
        return null;
    }

    public List<StationEntry> findAccessibleStations(Player player) {
        List<StationEntry> list = new ArrayList<>();
        for (StationEntry entry : this.stations.values()) {
            if (entry.canAccess(player)) {
                list.add(entry);
            }
        }
        return list;
    }

    public Collection<StationEntry> allStations() {
        return Collections.unmodifiableCollection(this.stations.values());
    }

    public StationEntry findNearestStation(BlockPos pos) {
        for (StationEntry entry : this.stations.values()) {
            if (Math.abs(pos.getX() - entry.center().getX()) <= 512
                    && Math.abs(pos.getZ() - entry.center().getZ()) <= 512) {
                return entry;
            }
        }
        return null;
    }

    public boolean invitePlayer(int stationId, String playerName) {
        StationEntry entry = this.stations.get(stationId);
        if (entry == null || playerName == null || playerName.isBlank()) {
            return false;
        }
        boolean added = entry.allowedPlayers.add(playerName.trim().toLowerCase(Locale.ROOT));
        if (added) {
            this.setDirty();
        }
        return added;
    }

    public boolean uninvitePlayer(int stationId, String playerName) {
        StationEntry entry = this.stations.get(stationId);
        if (entry == null || playerName == null || playerName.isBlank()) {
            return false;
        }
        boolean removed = entry.allowedPlayers.remove(playerName.trim().toLowerCase(Locale.ROOT));
        if (removed) {
            this.setDirty();
        }
        return removed;
    }

    public boolean renameStation(int stationId, String newName) {
        StationEntry entry = this.stations.get(stationId);
        if (entry == null || newName == null || newName.isBlank()) {
            return false;
        }
        entry.stationName = newName.trim();
        this.setDirty();
        return true;
    }

    public void adjustThruster(BlockPos thrusterPos, int torqueSign, int delta) {
        if (torqueSign == 0 || delta == 0) {
            return;
        }
        StationEntry entry = findNearestStation(thrusterPos);
        if (entry == null) {
            return;
        }
        if (torqueSign > 0) {
            entry.thrustersPlus = Math.max(0, entry.thrustersPlus + delta);
        } else {
            entry.thrustersMinus = Math.max(0, entry.thrustersMinus + delta);
        }
        this.setDirty();
    }

    public void tickAllStations() {
        boolean anyChanged = false;
        for (StationEntry entry : this.stations.values()) {
            float target = SpinPhysics.computeTargetVelocity(entry.thrustersPlus, entry.thrustersMinus);
            float prevVel = entry.angularVelocity;
            float prevAngle = entry.spinAngle;
            entry.angularVelocity = SpinPhysics.stepAngularVelocity(prevVel, target);
            if (Math.abs(entry.angularVelocity) > 1e-6F) {
                entry.spinAngle = SpinPhysics.advanceAngleDeg(prevAngle, entry.angularVelocity);
            }
            if (entry.angularVelocity != prevVel || entry.spinAngle != prevAngle) {
                anyChanged = true;
            }
        }
        if (anyChanged) {
            this.setDirty();
        }
    }

    @Override
    public CompoundTag save(CompoundTag tag, HolderLookup.Provider registries) {
        tag.putInt("NextId", this.nextId);
        ListTag list = new ListTag();
        for (StationEntry entry : this.stations.values()) {
            CompoundTag st = new CompoundTag();
            st.putInt("Id", entry.id);
            st.putUUID("OwnerUuid", entry.ownerUuid);
            st.putString("OwnerName", entry.ownerName);
            st.putString("StationName", entry.stationName);
            st.putInt("CenterX", entry.center.getX());
            st.putInt("CenterY", entry.center.getY());
            st.putInt("CenterZ", entry.center.getZ());
            st.putBoolean("AllowAll", entry.allowAll);
            st.putBoolean("Generated", entry.generated);
            st.putFloat("SpinAngle", entry.spinAngle);
            st.putFloat("AngularVelocity", entry.angularVelocity);
            st.putInt("ThrustersPlus", entry.thrustersPlus);
            st.putInt("ThrustersMinus", entry.thrustersMinus);
            ListTag allowedTag = new ListTag();
            for (String name : entry.allowedPlayers) {
                allowedTag.add(StringTag.valueOf(name));
            }
            st.put("Allowed", allowedTag);
            list.add(st);
        }
        tag.put("Stations", list);
        return tag;
    }

    private static SpaceStationData load(CompoundTag tag, HolderLookup.Provider registries) {
        SpaceStationData data = new SpaceStationData();
        data.nextId = tag.getInt("NextId");
        ListTag list = tag.getList("Stations", Tag.TAG_COMPOUND);
        for (int i = 0; i < list.size(); i++) {
            CompoundTag st = list.getCompound(i);
            int id = st.getInt("Id");
            UUID ownerUuid = st.getUUID("OwnerUuid");
            String ownerName = st.getString("OwnerName");
            String stationName = st.getString("StationName");
            BlockPos center = new BlockPos(st.getInt("CenterX"), st.getInt("CenterY"), st.getInt("CenterZ"));
            StationEntry entry = new StationEntry(id, ownerUuid, ownerName, stationName, center);
            entry.allowAll = st.getBoolean("AllowAll");
            entry.generated = st.getBoolean("Generated");
            entry.spinAngle = st.getFloat("SpinAngle");
            entry.angularVelocity = st.getFloat("AngularVelocity");
            entry.thrustersPlus = st.getInt("ThrustersPlus");
            entry.thrustersMinus = st.getInt("ThrustersMinus");
            ListTag allowedTag = st.getList("Allowed", Tag.TAG_STRING);
            for (int j = 0; j < allowedTag.size(); j++) {
                entry.allowedPlayers.add(allowedTag.getString(j));
            }
            data.stations.put(id, entry);
            if (id >= data.nextId) {
                data.nextId = id + 1;
            }
        }
        return data;
    }
}
