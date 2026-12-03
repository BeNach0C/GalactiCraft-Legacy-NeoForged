/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core.datagen;

import java.util.concurrent.CompletableFuture;
import micdoodle8.mods.galacticraft.core.Constants;
import micdoodle8.mods.galacticraft.core.GCItems;
import micdoodle8.mods.galacticraft.core.GCTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

public class GCItemTagsProvider extends ItemTagsProvider {
    public GCItemTagsProvider(
            PackOutput output,
            CompletableFuture<HolderLookup.Provider> lookupProvider,
            CompletableFuture<TagLookup<Block>> blockTags,
            @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, Constants.MOD_ID_CORE, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        copy(GCTags.Blocks.ORES_COPPER, GCTags.Items.ORES_COPPER);
        copy(GCTags.Blocks.ORES_TIN, GCTags.Items.ORES_TIN);
        copy(GCTags.Blocks.ORES_ALUMINUM, GCTags.Items.ORES_ALUMINUM);
        copy(GCTags.Blocks.ORES_SILICON, GCTags.Items.ORES_SILICON);
        copy(Tags.Blocks.ORES, Tags.Items.ORES);

        copy(GCTags.Blocks.STORAGE_BLOCKS_COPPER, GCTags.Items.STORAGE_BLOCKS_COPPER);
        copy(GCTags.Blocks.STORAGE_BLOCKS_TIN, GCTags.Items.STORAGE_BLOCKS_TIN);
        copy(GCTags.Blocks.STORAGE_BLOCKS_ALUMINUM, GCTags.Items.STORAGE_BLOCKS_ALUMINUM);
        copy(GCTags.Blocks.STORAGE_BLOCKS_METEORIC_IRON, GCTags.Items.STORAGE_BLOCKS_METEORIC_IRON);
        copy(GCTags.Blocks.STORAGE_BLOCKS_SILICON, GCTags.Items.STORAGE_BLOCKS_SILICON);
        copy(Tags.Blocks.STORAGE_BLOCKS, Tags.Items.STORAGE_BLOCKS);

        // Keep GC Copper tagged alongside vanilla Copper under c: tags
        tag(GCTags.Items.INGOTS_COPPER).add(GCItems.INGOT_COPPER.get(), Items.COPPER_INGOT);
        tag(GCTags.Items.INGOTS_TIN).add(GCItems.INGOT_TIN.get());
        tag(GCTags.Items.INGOTS_ALUMINUM).add(GCItems.INGOT_ALUMINUM.get());
        tag(GCTags.Items.INGOTS_METEORIC_IRON).add(GCItems.METEORIC_IRON_INGOT.get());
        tag(Tags.Items.INGOTS).add(
                GCItems.INGOT_COPPER.get(),
                GCItems.INGOT_TIN.get(),
                GCItems.INGOT_ALUMINUM.get(),
                GCItems.METEORIC_IRON_INGOT.get());

        tag(GCTags.Items.RAW_MATERIALS_SILICON).add(GCItems.RAW_SILICON.get());
        tag(GCTags.Items.SILICON).add(GCItems.RAW_SILICON.get());

        tag(GCTags.Items.PLATES_COPPER).add(GCItems.COMPRESSED_COPPER.get());
        tag(GCTags.Items.PLATES_TIN).add(GCItems.COMPRESSED_TIN.get());
        tag(GCTags.Items.PLATES_ALUMINUM).add(GCItems.COMPRESSED_ALUMINUM.get());
        tag(GCTags.Items.PLATES_STEEL).add(GCItems.COMPRESSED_STEEL.get());
        tag(GCTags.Items.PLATES_BRONZE).add(GCItems.COMPRESSED_BRONZE.get());
        tag(GCTags.Items.PLATES_IRON).add(GCItems.COMPRESSED_IRON.get());
        tag(GCTags.Items.PLATES_METEORIC_IRON).add(GCItems.COMPRESSED_METEORIC_IRON.get());

        tag(ItemTags.PICKAXES).add(GCItems.STEEL_PICKAXE.get());
        tag(ItemTags.AXES).add(GCItems.STEEL_AXE.get());
        tag(ItemTags.SHOVELS).add(GCItems.STEEL_SHOVEL.get());
        tag(ItemTags.HOES).add(GCItems.STEEL_HOE.get());
        tag(ItemTags.SWORDS).add(GCItems.STEEL_SWORD.get());
        tag(ItemTags.HEAD_ARMOR).add(GCItems.STEEL_HELMET.get());
        tag(ItemTags.CHEST_ARMOR).add(GCItems.STEEL_CHESTPLATE.get());
        tag(ItemTags.LEG_ARMOR).add(GCItems.STEEL_LEGGINGS.get());
        tag(ItemTags.FOOT_ARMOR).add(GCItems.STEEL_BOOTS.get());

        tag(GCTags.Items.OXYGEN_TANKS).add(
                GCItems.OXYGEN_TANK_LIGHT.get(),
                GCItems.OXYGEN_TANK_MEDIUM.get(),
                GCItems.OXYGEN_TANK_HEAVY.get());
        tag(GCTags.Items.PARACHUTES).add(
                GCItems.PARACHUTE_PLAIN.get(),
                GCItems.PARACHUTE_BLACK.get(),
                GCItems.PARACHUTE_BLUE.get(),
                GCItems.PARACHUTE_BROWN.get(),
                GCItems.PARACHUTE_DARKBLUE.get(),
                GCItems.PARACHUTE_DARKGRAY.get(),
                GCItems.PARACHUTE_DARKGREEN.get(),
                GCItems.PARACHUTE_GRAY.get(),
                GCItems.PARACHUTE_LIME.get(),
                GCItems.PARACHUTE_MAGENTA.get(),
                GCItems.PARACHUTE_ORANGE.get(),
                GCItems.PARACHUTE_PINK.get(),
                GCItems.PARACHUTE_PURPLE.get(),
                GCItems.PARACHUTE_RED.get(),
                GCItems.PARACHUTE_TEAL.get(),
                GCItems.PARACHUTE_YELLOW.get());
    }
}
