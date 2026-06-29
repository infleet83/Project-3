package name.modid;

import name.modid.datagen.ModBlockLootTables;
import name.modid.datagen.ModBlockTagsProvider;
import name.modid.datagen.ModModelProvider;
import name.modid.datagen.ModRecipeProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class Project3DataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {


		var pack = fabricDataGenerator.createPack();


		pack.addProvider(ModModelProvider::new);
		pack.addProvider(ModBlockTagsProvider::new);
		pack.addProvider(ModBlockLootTables::new);
		pack.addProvider(ModRecipeProvider	 ::new);

	}
}