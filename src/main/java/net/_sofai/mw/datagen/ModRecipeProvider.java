package net._sofai.mw.datagen;

import net._sofai.mw.block.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SingleItemRecipeBuilder;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.block.Blocks;

import java.util.concurrent.CompletableFuture;
public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
        return new RecipeProvider(recipes, advancements) {
            @Override
            public void buildRecipes() {

                //stone cutter
                SingleItemRecipeBuilder.stonecutting(Ingredient.of(Blocks.IRON_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.IRON_GRATE,4)
                        .unlockedBy(getHasName(Blocks.IRON_BLOCK), has(Blocks.IRON_BLOCK))
                        .group("iron")
                        .save(output, "iron_gate_from_stonecutting");
                SingleItemRecipeBuilder.stonecutting(Ingredient.of(Blocks.IRON_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.IRON_GATE_TRAPDOOR,8)
                        .unlockedBy(getHasName(Blocks.IRON_BLOCK), has(Blocks.IRON_BLOCK))
                        .group("iron")
                        .save(output, "iron_gate_trapdoor_from_raw_stonecutting");
                SingleItemRecipeBuilder.stonecutting(Ingredient.of(ModBlocks.IRON_GRATE), RecipeCategory.BUILDING_BLOCKS, ModBlocks.IRON_GATE_TRAPDOOR,2)
                        .unlockedBy(getHasName(Blocks.IRON_BLOCK), has(Blocks.IRON_BLOCK))
                        .group("iron")
                        .save(output, "iron_gate_trapdoor_from_stonecutting");

                }
            };
        }
}
