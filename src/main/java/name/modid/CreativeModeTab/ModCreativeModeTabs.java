package name.modid.CreativeModeTab;


import name.modid.Block.ModBlocks;
import name.modid.Items.ModItems;
import name.modid.Project3;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModCreativeModeTabs {
    public static final CreativeModeTab FLUORITE_ITEM_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(Project3.MOD_ID, "fluorite_items"),
            FabricCreativeModeTab.builder().icon(() -> new ItemStack(ModItems.FLUORITE))
                    .title(Component.translatable("creativemodetab.project3.fluorite_items"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.FLUORITE);
                        output.accept(ModItems.CHISEL);
                        output.accept(ModItems.RAW_FLUORITE);
                        output.accept(ModBlocks.FLUORITE_BLOCK);
                        output.accept(ModBlocks.RAW_FLUORITE_BLOCK);
                        output.accept(ModBlocks.FLUORITE_ORE);
                        output.accept(ModBlocks.DEEPSLATE_FLUORITE_ORE);
                        output.accept(ModBlocks.NETHER_FLUORITE_ORE);
                        output.accept(ModBlocks.END_FLUORITE_ORE);


                    }).build());

    public static void registerModCreativeModeTabs() {
        Project3.LOGGER.info("Registering Creative Mode Tabs for " + Project3.MOD_ID);
    }
}
