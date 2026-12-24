package net.minecraft.src;

public class RecipesTools {
	public void addRecipes(CraftingManager CM) {
		// Misc.
		CM.addRecipe(new ItemStack(Item.firePlough, 1), new Object[]{"##", Character.valueOf('#'), Item.stick});
		CM.addShapelessRecipe(new ItemStack(Item.sinewExtraction, 1), Item.sharpStone, Item.porkCooked, Item.porkCooked);
		CM.addRecipe(new ItemStack(Item.unlitTorch, 1), new Object[]{"X", "#", Character.valueOf('X'), Item.coal, Character.valueOf('#'), Item.stick});
		CM.addShapelessRecipe(new ItemStack(Item.striker, 1), Item.flint, Item.ironNugget);


		// Fishing Rod
		CM.addRecipe(
				new ItemStack(Item.fishingRod, 1),
				"BB", "AC",
				Character.valueOf('A'), Item.stick,
				Character.valueOf('B'), Item.silk,
				Character.valueOf('C'), Item.ironNugget);

		// Stone Shovel
		CM.addRecipe(
				new ItemStack(Item.shovelStone, 1),
                " A", "BC",
                Character.valueOf('A'), Item.looseStone,
                Character.valueOf('B'), Item.silk,
                Character.valueOf('C'), Item.stick);

		// Stone Axe
		CM.addRecipe(
				new ItemStack(Item.axeStone, 1),
                "AB", "AC",
                Character.valueOf('A'), Item.looseStone,
                Character.valueOf('B'), Item.silk,
                Character.valueOf('C'), Item.stick);

		// Stone Pickaxe
		CM.addRecipe(
				new ItemStack(Item.pickaxeStone, 1),
                "AAA", "BC ", " C ",
                Character.valueOf('A'), Item.looseStone,
                Character.valueOf('B'), Item.silk,
                Character.valueOf('C'), Item.stick);

		// Stone Hoe
		CM.addRecipe(
				new ItemStack(Item.hoeStone, 1),
                "AC ", "BC ", " C ",
                Character.valueOf('A'), Item.looseStone,
                Character.valueOf('B'), Item.silk,
                Character.valueOf('C'), Item.stick);

		// Iron Shovel
		CM.addRecipe(
				new ItemStack(Item.shovel, 1),
				" A ", " C ", " C ",
				Character.valueOf('A'), Item.ingotIron,
				Character.valueOf('C'), Item.stick);


		// Iron Axe
		CM.addRecipe(
				new ItemStack(Item.axeSteel, 1),
				"A  ", "AC ", " C ",
				Character.valueOf('A'), Item.ingotIron,
				Character.valueOf('C'), Item.stick);

		// Iron Pickaxe
		CM.addRecipe(
				new ItemStack(Item.pickaxeSteel, 1),
                "AAA", " C ", " C ",
                Character.valueOf('A'), Item.ingotIron,
                Character.valueOf('C'), Item.stick);

		// Iron Hoe
		CM.addRecipe(
				new ItemStack(Item.hoeSteel, 1),
				"Ac ", " C ", " C ",
				Character.valueOf('A'), Item.ingotIron,
				Character.valueOf('C'), Item.stick);
	}
}
