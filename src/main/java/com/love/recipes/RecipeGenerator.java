package com.love.recipes;


import com.love.items.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class RecipeGenerator extends FabricRecipeProvider {
    private static final String name = "Emerald Tools Recipes";

    public RecipeGenerator(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected @NotNull RecipeProvider createRecipeProvider(HolderLookup.Provider provider, RecipeOutput recipeOutput) {
        return new RecipeProvider(provider, recipeOutput) {
            @Override
            public void buildRecipes() {
                HolderLookup.RegistryLookup<net.minecraft.world.item.Item> itemLookup =
                        provider.lookupOrThrow(Registries.ITEM);

                // Рецепт для изумрудного топора
                ShapedRecipeBuilder.shaped(itemLookup, RecipeCategory.TOOLS, ModItems.EMERALD_AXE)
                        .pattern("XX ")
                        .pattern("X# ")
                        .pattern(" # ")

                        .define('X', Items.EMERALD)
                        .define('#', Items.STICK)

                        .unlockedBy(getHasName(Items.EMERALD), has(Items.EMERALD))
                        .save(recipeOutput);

                // Рецепт для изумрудной кирки
                ShapedRecipeBuilder.shaped(itemLookup, RecipeCategory.TOOLS, ModItems.EMERALD_PICKAXE)
                        .pattern("XXX")
                        .pattern(" # ")
                        .pattern(" # ")

                        .define('X', Items.EMERALD)
                        .define('#', Items.STICK)

                        .unlockedBy(getHasName(Items.EMERALD), has(Items.EMERALD))
                        .save(recipeOutput);

                // Рецепт для изумрудной лопаты
                ShapedRecipeBuilder.shaped(itemLookup, RecipeCategory.TOOLS, ModItems.EMERALD_SHOVEL)
                        .pattern(" X ")
                        .pattern(" # ")
                        .pattern(" # ")

                        .define('X', Items.EMERALD)
                        .define('#', Items.STICK)

                        .unlockedBy(getHasName(Items.EMERALD), has(Items.EMERALD))
                        .save(recipeOutput);

                // Рецепт для изумрудной мотыги
                ShapedRecipeBuilder.shaped(itemLookup, RecipeCategory.TOOLS, ModItems.EMERALD_HOE)
                        .pattern("XX ")
                        .pattern(" # ")
                        .pattern(" # ")

                        .define('X', Items.EMERALD)
                        .define('#', Items.STICK)

                        .unlockedBy(getHasName(Items.EMERALD), has(Items.EMERALD))
                        .save(recipeOutput);

                // Рецепт для изумрудного меча
                ShapedRecipeBuilder.shaped(itemLookup, RecipeCategory.TOOLS, ModItems.EMERALD_SWORD)
                        .pattern(" X ")
                        .pattern(" X ")
                        .pattern(" # ")

                        .define('X', Items.EMERALD)
                        .define('#', Items.STICK)

                        .unlockedBy(getHasName(Items.EMERALD), has(Items.EMERALD))
                        .save(recipeOutput);
            }
        };
    }

    @Override
    public @NotNull String getName() {
        return name;
    }
}
