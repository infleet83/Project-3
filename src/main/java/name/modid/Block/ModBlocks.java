package name.modid.Block;

import name.modid.Project3;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;

public class ModBlocks {

    public static final Block FLUORITE_BLOCK = registerBlock(
            "fluorite_block",
            properties -> new Block(
                    properties.strength(4f)
                            .requiresCorrectToolForDrops()
                            .sound(SoundType.AMETHYST)
            )
    );

    public static final Block FLUORITE_ORE = registerBlock(
            "fluorite_ore",
            properties -> new Block(
                    properties.strength(4f)
                            .requiresCorrectToolForDrops()
            )
    );


    public static final Block NETHER_FLUORITE_ORE = registerBlock(
            "nether_fluorite_ore",
            properties -> new Block(
                    properties.strength(4f)
                            .requiresCorrectToolForDrops()
            )
    );


    public static final Block END_FLUORITE_ORE = registerBlock(
            "end_fluorite_ore",
            properties -> new Block(
                    properties.strength(4f)
                            .requiresCorrectToolForDrops()
            )
    );


    public static final Block DEEPSLATE_FLUORITE_ORE = registerBlock(
            "deepslate_fluorite_ore",
            properties -> new Block(
                    properties.strength(4f)
                            .requiresCorrectToolForDrops()
            )
    );


    public static final Block RAW_FLUORITE_BLOCK = registerBlock(
            "raw_fluorite_block",
            properties -> new Block(
                    properties.strength(3f)
                            .requiresCorrectToolForDrops()
            )
    );

    private static Block registerBlock(String name,
                                       Function<BlockBehaviour.Properties, Block> function) {

        Block block = function.apply(
                BlockBehaviour.Properties.of()
                        .setId(ResourceKey.create(
                                Registries.BLOCK,
                                Identifier.fromNamespaceAndPath(Project3.MOD_ID, name)))
        );

        registerBlockItem(name, block);

        return Registry.register(
                BuiltInRegistries.BLOCK,
                Identifier.fromNamespaceAndPath(Project3.MOD_ID, name),
                block
        );
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(
                BuiltInRegistries.ITEM,
                Identifier.fromNamespaceAndPath(Project3.MOD_ID, name),
                new BlockItem(
                        block,
                        new Item.Properties()
                                .useBlockDescriptionPrefix()
                                .setId(ResourceKey.create(
                                        Registries.ITEM,
                                        Identifier.fromNamespaceAndPath(Project3.MOD_ID, name)))
                )
        );
    }

    public static void registerModBlocks() {
        Project3.LOGGER.info("Registering Mod Blocks for " + Project3.MOD_ID);
    }
}