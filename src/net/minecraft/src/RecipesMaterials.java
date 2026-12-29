package net.minecraft.src;

public class RecipesMaterials {
	public void addRecipes(CraftingManager CM) {
		// Sticks
		CM.addShapelessRecipe(new ItemStack(Item.stick, 2), "axe_stone", "wood")
				.setDamagedOnCraft("axe_stone", 1)
				.addExtraOutput(new ItemStack(Item.bark, 1))
				.addExtraOutput(new ItemStack(Item.sawdust, 4));
		CM.addShapelessRecipe(new ItemStack(Block.planks, 2), "axe_steel", "wood")
				.setDamagedOnCraft("axe_steel", 1)
				.addExtraOutput(new ItemStack(Item.bark, 1))
				.addExtraOutput(new ItemStack(Item.sawdust, 2));
		CM.addShapelessRecipe(new ItemStack(Item.stick, 2), "axe_gold", "wood")
				.setDamagedOnCraft("axe_gold", 1)
				.addExtraOutput(new ItemStack(Item.bark, 1))
				.addExtraOutput(new ItemStack(Item.sawdust, 4));
		CM.addShapelessRecipe(new ItemStack(Block.planks, 2), "axe_diamond", "wood")
				.setDamagedOnCraft("axe_diamond", 1)
				.addExtraOutput(new ItemStack(Item.bark, 1))
				.addExtraOutput(new ItemStack(Item.sawdust, 4));

		// Ores
		CM.addShapelessRecipe(new ItemStack(Item.coal, 1), "coal_dust", "coal_dust");
		CM.addShapelessRecipe(new ItemStack(Item.ironChunk, 1), "iron_dust", "iron_dust");
		CM.addShapelessRecipe(new ItemStack(Item.goldChunk, 1), "gold_dust", "gold_dust");
	}
}
