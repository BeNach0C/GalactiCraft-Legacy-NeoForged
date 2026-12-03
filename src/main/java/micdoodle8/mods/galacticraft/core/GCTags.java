/*
 * Copyright (c) 2026 Team Galacticraft & Port Contributors
 *
 * Licensed under the MIT license.
 * See LICENSE file in the project root for details.
 */

package micdoodle8.mods.galacticraft.core;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;

public final class GCTags {
    private GCTags() {
    }

    public static final class Blocks {
        public static final TagKey<Block> ORES_COPPER = common("ores/copper");
        public static final TagKey<Block> ORES_TIN = common("ores/tin");
        public static final TagKey<Block> ORES_ALUMINUM = common("ores/aluminum");
        public static final TagKey<Block> ORES_SILICON = common("ores/silicon");

        public static final TagKey<Block> STORAGE_BLOCKS_COPPER = common("storage_blocks/copper");
        public static final TagKey<Block> STORAGE_BLOCKS_TIN = common("storage_blocks/tin");
        public static final TagKey<Block> STORAGE_BLOCKS_ALUMINUM = common("storage_blocks/aluminum");
        public static final TagKey<Block> STORAGE_BLOCKS_METEORIC_IRON = common("storage_blocks/meteoric_iron");
        public static final TagKey<Block> STORAGE_BLOCKS_SILICON = common("storage_blocks/silicon");
        public static final TagKey<Block> AIRTIGHT_SEALABLE = TagKey.create(Registries.BLOCK, Constants.rl("airtight_sealable"));

        private static TagKey<Block> common(String path) {
            return BlockTags.create(ResourceLocation.fromNamespaceAndPath("c", path));
        }
    }

    public static final class Items {
        public static final TagKey<Item> ORES_COPPER = common("ores/copper");
        public static final TagKey<Item> ORES_TIN = common("ores/tin");
        public static final TagKey<Item> ORES_ALUMINUM = common("ores/aluminum");
        public static final TagKey<Item> ORES_SILICON = common("ores/silicon");

        public static final TagKey<Item> STORAGE_BLOCKS_COPPER = common("storage_blocks/copper");
        public static final TagKey<Item> STORAGE_BLOCKS_TIN = common("storage_blocks/tin");
        public static final TagKey<Item> STORAGE_BLOCKS_ALUMINUM = common("storage_blocks/aluminum");
        public static final TagKey<Item> STORAGE_BLOCKS_METEORIC_IRON = common("storage_blocks/meteoric_iron");
        public static final TagKey<Item> STORAGE_BLOCKS_SILICON = common("storage_blocks/silicon");

        public static final TagKey<Item> INGOTS_COPPER = common("ingots/copper");
        public static final TagKey<Item> INGOTS_TIN = common("ingots/tin");
        public static final TagKey<Item> INGOTS_ALUMINUM = common("ingots/aluminum");
        public static final TagKey<Item> INGOTS_METEORIC_IRON = common("ingots/meteoric_iron");

        public static final TagKey<Item> RAW_MATERIALS_SILICON = common("raw_materials/silicon");
        public static final TagKey<Item> SILICON = common("silicon");

        public static final TagKey<Item> PLATES_COPPER = common("plates/copper");
        public static final TagKey<Item> PLATES_TIN = common("plates/tin");
        public static final TagKey<Item> PLATES_ALUMINUM = common("plates/aluminum");
        public static final TagKey<Item> PLATES_STEEL = common("plates/steel");
        public static final TagKey<Item> PLATES_BRONZE = common("plates/bronze");
        public static final TagKey<Item> PLATES_IRON = common("plates/iron");
        public static final TagKey<Item> PLATES_METEORIC_IRON = common("plates/meteoric_iron");
        public static final TagKey<Item> OXYGEN_TANKS = gcTag("oxygen_tanks");
        public static final TagKey<Item> PARACHUTES = gcTag("parachutes");

        private static TagKey<Item> common(String path) {
            return ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", path));
        }

        public static TagKey<Item> gcTag(String path) {
            return TagKey.create(Registries.ITEM, Constants.rl(path));
        }
    }

    public static final class Fluids {
        public static final TagKey<Fluid> OIL = common("oil");
        public static final TagKey<Fluid> FUEL = common("fuel");
        public static final TagKey<Fluid> OXYGEN = common("oxygen");

        private static TagKey<Fluid> common(String path) {
            return FluidTags.create(ResourceLocation.fromNamespaceAndPath("c", path));
        }
    }
}
