package com.gzmetro.block;

import com.gzmetro.GzMetro;
import net.fabricmc.fabric.api.block.v1.FabricBlockSettings;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.Block;
import net.minecraft.block.BlockSoundGroup;
import net.minecraft.block.MapColor;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.List;

public class ModBlocks {

    public static final Block WALL_LINE1 = register("wall_line1", new Block(FabricBlockSettings.create()
            .mapColor(MapColor.YELLOW)
            .strength(2.0F, 6.0F)
            .requiresTool()
            .sounds(BlockSoundGroup.METAL)));
    public static final Block WALL_LINE2 = register("wall_line2", new Block(FabricBlockSettings.create()
            .mapColor(MapColor.GRAY)
            .strength(2.0F, 6.0F)
            .requiresTool()
            .sounds(BlockSoundGroup.METAL)));
    public static final Block WALL_LINE3 = register("wall_line3", new Block(FabricBlockSettings.create()
            .mapColor(MapColor.GRAY)
            .strength(2.0F, 6.0F)
            .requiresTool()
            .sounds(BlockSoundGroup.METAL)));
    public static final Block WALL_LINE5 = register("wall_line5", new Block(FabricBlockSettings.create()
            .mapColor(MapColor.GRAY)
            .strength(2.0F, 6.0F)
            .requiresTool()
            .sounds(BlockSoundGroup.METAL)));
    public static final Block WALL_LINE8 = register("wall_line8", new Block(FabricBlockSettings.create()
            .mapColor(MapColor.GRAY)
            .strength(2.0F, 6.0F)
            .requiresTool()
            .sounds(BlockSoundGroup.METAL)));
    public static final Block WALL_LINE18 = register("wall_line18", new Block(FabricBlockSettings.create()
            .mapColor(MapColor.GRAY)
            .strength(2.0F, 6.0F)
            .requiresTool()
            .sounds(BlockSoundGroup.METAL)));
    public static final Block WALL_LINE22 = register("wall_line22", new Block(FabricBlockSettings.create()
            .mapColor(MapColor.GRAY)
            .strength(2.0F, 6.0F)
            .requiresTool()
            .sounds(BlockSoundGroup.METAL)));
    public static final Block SIGN_LINE1 = register("sign_line1", new Block(FabricBlockSettings.create()
            .mapColor(MapColor.YELLOW)
            .strength(2.0F, 6.0F)
            .requiresTool()
            .sounds(BlockSoundGroup.METAL)));
    public static final Block SIGN_LINE2 = register("sign_line2", new Block(FabricBlockSettings.create()
            .mapColor(MapColor.GRAY)
            .strength(2.0F, 6.0F)
            .requiresTool()
            .sounds(BlockSoundGroup.METAL)));
    public static final Block SIGN_LINE3 = register("sign_line3", new Block(FabricBlockSettings.create()
            .mapColor(MapColor.GRAY)
            .strength(2.0F, 6.0F)
            .requiresTool()
            .sounds(BlockSoundGroup.METAL)));
    public static final Block SIGN_LINE5 = register("sign_line5", new Block(FabricBlockSettings.create()
            .mapColor(MapColor.GRAY)
            .strength(2.0F, 6.0F)
            .requiresTool()
            .sounds(BlockSoundGroup.METAL)));
    public static final Block SIGN_LINE8 = register("sign_line8", new Block(FabricBlockSettings.create()
            .mapColor(MapColor.GRAY)
            .strength(2.0F, 6.0F)
            .requiresTool()
            .sounds(BlockSoundGroup.METAL)));
    public static final Block SIGN_LINE18 = register("sign_line18", new Block(FabricBlockSettings.create()
            .mapColor(MapColor.GRAY)
            .strength(2.0F, 6.0F)
            .requiresTool()
            .sounds(BlockSoundGroup.METAL)));
    public static final Block SIGN_LINE22 = register("sign_line22", new Block(FabricBlockSettings.create()
            .mapColor(MapColor.GRAY)
            .strength(2.0F, 6.0F)
            .requiresTool()
            .sounds(BlockSoundGroup.METAL)));
    public static final Block PLATFORM_DOOR = register("platform_door", new Block(FabricBlockSettings.create()
            .mapColor(MapColor.GRAY)
            .strength(2.0F, 6.0F)
            .requiresTool()
            .sounds(BlockSoundGroup.METAL)));
    public static final Block GUIDE_ARROW = register("guide_arrow", new Block(FabricBlockSettings.create()
            .mapColor(MapColor.GRAY)
            .strength(2.0F, 6.0F)
            .requiresTool()
            .sounds(BlockSoundGroup.METAL)));

    private static final List<Block> ALL_BLOCKS = new ArrayList<>();

    private static Block register(String id, Block block) {
        ALL_BLOCKS.add(block);
        return Registry.register(Registries.BLOCK, new Identifier(GzMetro.MOD_ID, id), block);
    }

    public static void registerAll() {
        for (Block block : ALL_BLOCKS) {
            Identifier id = Registries.BLOCK.getId(block);
            Registry.register(Registries.ITEMS, id, new BlockItem(block, new Item.Settings()));
        }

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> {
            for (Block block : ALL_BLOCKS) {
                entries.add(block);
            }
        });
    }
}
