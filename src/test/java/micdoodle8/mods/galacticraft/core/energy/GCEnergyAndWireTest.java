package micdoodle8.mods.galacticraft.core.energy;

import net.minecraft.nbt.CompoundTag;
import net.neoforged.neoforge.energy.IEnergyStorage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GCEnergyAndWireTest {

    @Test
    public void testReceiveExtractAndClamping() {
        // Test GCEnergyStorage(1000, 100, 50, cb) respects maxReceive=100, maxExtract=50
        Runnable callback = () -> {};
        GCEnergyStorage storage = new GCEnergyStorage(1000, 100, 50, callback);
        
        // Test receiveEnergy with simulate=true/false
        assertEquals(100, storage.receiveEnergy(200, true), "Should simulate receiving up to maxReceive");
        assertEquals(0, storage.getEnergyStored(), "Storage should be empty after simulated receive");
        assertEquals(100, storage.receiveEnergy(200, false), "Should actually receive up to maxReceive");
        assertEquals(100, storage.getEnergyStored(), "Storage should hold 100 after actual receive");
        
        // Test extractEnergy with simulate=true/false
        storage.setEnergy(100);
        assertEquals(50, storage.extractEnergy(200, true), "Should simulate extracting up to maxExtract");
        assertEquals(50, storage.extractEnergy(200, false), "Should actually extract up to maxExtract");
        assertEquals(50, storage.getEnergyStored(), "Storage should have 50 energy left after extraction");
        
        // Test clamping [0, 1000]
        storage.setEnergy(1500);
        assertEquals(1000, storage.getEnergyStored(), "Should clamp energy to capacity when set above capacity");
        
        storage.setEnergy(-50);
        assertEquals(0, storage.getEnergyStored(), "Should clamp energy to zero when set below zero");
        
        // Test receiveInternal and extractInternal bypassing limits
        storage.setEnergy(100);
        assertEquals(500, storage.receiveInternal(500, false), "Should bypass maxReceive limit");
        assertEquals(600, storage.getEnergyStored(), "Storage should have 600 energy after internal receive");
        
        storage.setEnergy(100);
        assertEquals(100, storage.extractInternal(500, false), "Should bypass maxExtract limit");
        assertEquals(0, storage.getEnergyStored(), "Storage should have 0 energy after internal extraction");
    }

    @Test
    public void testNbtRoundTrip() {
        GCEnergyStorage storage = new GCEnergyStorage(1000, 100, 50, null);
        
        // Save to NBT and load back
        CompoundTag tag = new CompoundTag();
        storage.save(tag);
        GCEnergyStorage loadedStorage = new GCEnergyStorage(1000, 100, 50, null);
        loadedStorage.load(tag);
        
        assertEquals(storage.getEnergyStored(), loadedStorage.getEnergyStored(), "Loaded energy should match saved energy");
        
        // Test clamping oversized NBT values to capacity
        tag.putInt("Energy", 2000); // Oversized value
        GCEnergyStorage loadedStorage2 = new GCEnergyStorage(1000, 100, 50, null);
        loadedStorage2.load(tag);
        assertEquals(1000, loadedStorage2.getEnergyStored(), "Should clamp oversized NBT values to capacity");
    }

    @Test
    public void testWireDistributeFairSplitAndCap() {
        // 1 producer (GCEnergyStorage(10000, 0, 500, null) pre-filled to 1000)
        GCEnergyStorage source = new GCEnergyStorage(10000, 0, 500, null);
        source.setEnergy(1000);
        
        // 2 sinks (GCEnergyStorage(1000, 500, 0, null) each)
        GCEnergyStorage sink1 = new GCEnergyStorage(1000, 500, 0, null);
        GCEnergyStorage sink2 = new GCEnergyStorage(1000, 500, 0, null);
        
        int transferred = GCEnergyStorage.distribute(
            java.util.List.of(source),
            java.util.List.of(sink1, sink2),
            200
        );
        
        assertEquals(200, transferred, "Should transfer 200 total energy");
        assertEquals(800, source.getEnergyStored(), "Source should have 800 energy left");
        assertEquals(100, sink1.getEnergyStored(), "Sink1 should have 100 energy");
        assertEquals(100, sink2.getEnergyStored(), "Sink2 should have 100 energy");
    }

    @Test
    public void testWireDistributeOverflowAndEmptySource() {
        // Test when 1 sink only has 30 room left and another has 500 room left with budget 200
        GCEnergyStorage source = new GCEnergyStorage(10000, 0, 500, null);
        source.setEnergy(1000);
        
        // Sink1 has only 30 room left (capacity 1000, currently 970)
        GCEnergyStorage sink1 = new GCEnergyStorage(1000, 500, 0, null);
        sink1.setEnergy(970); // Only 30 room available
        
        // Sink2 has 500 room left (capacity 1000, currently 500)
        GCEnergyStorage sink2 = new GCEnergyStorage(1000, 500, 0, null);
        sink2.setEnergy(500); // 500 room available
        
        int transferred = GCEnergyStorage.distribute(
            java.util.List.of(source),
            java.util.List.of(sink1, sink2),
            200
        );
        
        assertEquals(200, transferred, "Should transfer 200 total energy");
        assertEquals(800, source.getEnergyStored(), "Source should have 800 energy left");
        assertEquals(1000, sink1.getEnergyStored(), "Sink1 should be full (30 added to 970)");
        assertEquals(500 + 170, sink2.getEnergyStored(), "Sink2 should have 670 energy (170 added to 500)");
        
        // Test when source is empty
        source.setEnergy(0);
        int transferredEmpty = GCEnergyStorage.distribute(
            java.util.List.of(source),
            java.util.List.of(sink1, sink2),
            200
        );
        
        assertEquals(0, transferredEmpty, "Should transfer 0 when source is empty");
    }
}