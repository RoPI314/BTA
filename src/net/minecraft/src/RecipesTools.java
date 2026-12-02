package net.minecraft.src;

public class RecipesTools {
	public void addRecipes(CraftingManager craftingManager) {
		// Fishing Rod
		craftingManager.addRecipe(
				new ItemStack(Item.fishingRod, 1),
				"BB", "AC",
				Character.valueOf('A'), Item.stick,
				Character.valueOf('B'), Item.silk,
				Character.valueOf('C'), Item.ironNugget);

		// Stone Shovel
		craftingManager.addRecipe(
				new ItemStack(Item.shovelStone, 1),
                " A", "BC",
                Character.valueOf('A'), Item.looseStone,
                Character.valueOf('B'), Item.silk,
                Character.valueOf('C'), Item.stick);

		// Stone Axe
		craftingManager.addRecipe(
				new ItemStack(Item.axeStone, 1),
                "AB", "AC",
                Character.valueOf('A'), Item.looseStone,
                Character.valueOf('B'), Item.silk,
                Character.valueOf('C'), Item.stick);

		// Stone Pickaxe
		craftingManager.addRecipe(
				new ItemStack(Item.pickaxeStone, 1),
                "AAA", "BC ", " C ",
                Character.valueOf('A'), Item.looseStone,
                Character.valueOf('B'), Item.silk,
                Character.valueOf('C'), Item.stick);

		// Stone Hoe
		craftingManager.addRecipe(
				new ItemStack(Item.hoeStone, 1),
                "AC ", "BC ", " C ",
                Character.valueOf('A'), Item.looseStone,
                Character.valueOf('B'), Item.silk,
                Character.valueOf('C'), Item.stick);

		// Iron Shovel
		craftingManager.addRecipe(
				new ItemStack(Item.pickaxeSteel, 1),
				" A ", " C ", " C ",
				Character.valueOf('A'), Item.ingotIron,
				Character.valueOf('C'), Item.stick);


		// Iron Axe
		craftingManager.addRecipe(
				new ItemStack(Item.pickaxeSteel, 1),
				"A  ", "AC ", " C ",
				Character.valueOf('A'), Item.ingotIron,
				Character.valueOf('C'), Item.stick);

		// Iron Pickaxe
		craftingManager.addRecipe(
				new ItemStack(Item.pickaxeSteel, 1),
                "AAA", " C ", " C ",
                Character.valueOf('A'), Item.ingotIron,
                Character.valueOf('C'), Item.stick);

		// Iron Hoe
		craftingManager.addRecipe(
				new ItemStack(Item.hoeSteel, 1),
				"Ac ", " C ", " C ",
				Character.valueOf('A'), Item.ingotIron,
				Character.valueOf('C'), Item.stick);
	}
}
