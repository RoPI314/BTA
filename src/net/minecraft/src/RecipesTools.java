package net.minecraft.src;

public class RecipesTools {
	public void addRecipes(CraftingManager CM) {
		// Misc.
		CM.addRecipe(new ItemStack(Item.firePlough, 1), new Object[]{"##", Character.valueOf('#'), "stick"});
		CM.addShapelessRecipe(new ItemStack(Item.sinewExtraction, 1), "sharp_stone", "#minecraft:porkchop", "#minecraft:porkchop");
		CM.addRecipe(new ItemStack(Item.unlitTorch, 1), new Object[]{"X", "#", Character.valueOf('X'), "coal", Character.valueOf('#'), "stick"});
		CM.addShapelessRecipe(new ItemStack(Item.striker, 1), "flint", "iron_nugget");

		// Fishing Rod
		CM.addRecipe(
				new ItemStack(Item.fishingRod, 1),
				"BB", "AC",
				Character.valueOf('A'), "stick",
				Character.valueOf('B'), "#minecraft:string",
				Character.valueOf('C'), "iron_nugget");

		// Stone Shovel
		CM.addRecipe(
				new ItemStack(Item.shovelStone, 1),
                " A", "BC",
                Character.valueOf('A'), "#bta:rock",
                Character.valueOf('B'), "#minecraft:string",
                Character.valueOf('C'), "stick");

		// Stone Axe
		CM.addRecipe(
				new ItemStack(Item.axeStone, 1),
                "AB", "AC",
                Character.valueOf('A'), "#bta:rock",
                Character.valueOf('B'), "#minecraft:string",
                Character.valueOf('C'), "stick");

		// Stone Pickaxe
		CM.addRecipe(
				new ItemStack(Item.pickaxeStone, 1),
                "AAA", "BC ", " C ",
                Character.valueOf('A'), "#bta:rock",
                Character.valueOf('B'), "#minecraft:string",
                Character.valueOf('C'), "stick");

		// Stone Hoe
		CM.addRecipe(
				new ItemStack(Item.hoeStone, 1),
                "AC ", "BC ", " C ",
                Character.valueOf('A'), "#bta:rock",
                Character.valueOf('B'), "#minecraft:string",
                Character.valueOf('C'), "stick");

		// Iron Shovel
		CM.addRecipe(
				new ItemStack(Item.shovel, 1),
				" A ", " C ", " C ",
				Character.valueOf('A'), "ingot_iron",
				Character.valueOf('C'), "stick");


		// Iron Axe
		CM.addRecipe(
				new ItemStack(Item.axeSteel, 1),
				"A  ", "AC ", " C ",
				Character.valueOf('A'), "ingot_iron",
				Character.valueOf('C'), "stick");

		// Iron Pickaxe
		CM.addRecipe(
				new ItemStack(Item.pickaxeSteel, 1),
                "AAA", " C ", " C ",
                Character.valueOf('A'), "ingot_iron",
                Character.valueOf('C'), "stick");

		// Iron Hoe
		CM.addRecipe(
				new ItemStack(Item.hoeSteel, 1),
				"AC ", " C ", " C ",
				Character.valueOf('A'), "ingot_iron",
				Character.valueOf('C'), "stick");

		// Diamond Shovel
		CM.addRecipe(
				new ItemStack(Item.shovelDiamond, 1),
				" A ", " C ", " C ",
				Character.valueOf('A'), "ingot_diamond",
				Character.valueOf('C'), "stick");


		// Diamond Axe
		CM.addRecipe(
				new ItemStack(Item.axeDiamond, 1),
				"A  ", "AC ", " C ",
				Character.valueOf('A'), "ingot_diamond",
				Character.valueOf('C'), "stick");

		// Diamond Pickaxe
		CM.addRecipe(
				new ItemStack(Item.pickaxeDiamond, 1),
				"AAA", " C ", " C ",
				Character.valueOf('A'), "ingot_diamond",
				Character.valueOf('C'), "stick");

		// Diamond Hoe
		CM.addRecipe(
				new ItemStack(Item.hoeDiamond, 1),
				"AC ", " C ", " C ",
				Character.valueOf('A'), "ingot_diamond",
				Character.valueOf('C'), "stick");
	}
}
