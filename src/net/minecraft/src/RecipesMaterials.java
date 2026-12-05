package net.minecraft.src;

public class RecipesMaterials {
	public void addRecipes(CraftingManager CM) {
		// Sticks
		CM.addShapelessRecipe(new ItemStack(Item.stick, 2), Item.axeStone, Block.wood)
				.setDamagedOnCraft(Item.axeStone, 1)
				.addExtraOutput(new ItemStack(Item.bark, 1))
				.addExtraOutput(new ItemStack(Item.sawdust, 4));
		CM.addShapelessRecipe(new ItemStack(Block.planks, 2), Item.axeSteel, Block.wood)
				.setDamagedOnCraft(Item.axeSteel, 1)
				.addExtraOutput(new ItemStack(Item.bark, 1))
				.addExtraOutput(new ItemStack(Item.sawdust, 2));
		CM.addShapelessRecipe(new ItemStack(Item.stick, 2), Item.axeGold, Block.wood)
				.setDamagedOnCraft(Item.axeGold, 1)
				.addExtraOutput(new ItemStack(Item.bark, 1))
				.addExtraOutput(new ItemStack(Item.sawdust, 4));
		CM.addShapelessRecipe(new ItemStack(Block.planks, 2), Item.axeDiamond, Block.wood)
				.setDamagedOnCraft(Item.axeDiamond, 1)
				.addExtraOutput(new ItemStack(Item.bark, 1))
				.addExtraOutput(new ItemStack(Item.sawdust, 4));

		// Ores
		CM.addShapelessRecipe(new ItemStack(Item.coal, 1), Item.coalDust, Item.coalDust);
		CM.addShapelessRecipe(new ItemStack(Item.ironChunk, 1), Item.ironDust, Item.ironDust);
	}
}
