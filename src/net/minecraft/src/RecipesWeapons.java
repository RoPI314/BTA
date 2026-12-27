package net.minecraft.src;

public class RecipesWeapons {
	public void addRecipes(CraftingManager craftingManager) {
		// Wooden Club
		craftingManager.addRecipe(new ItemStack(Item.club, 1), new Object[]{"A", "A", Character.valueOf('A'), "stick"});

		// Bone Club
		craftingManager.addRecipe(new ItemStack(Item.boneClub, 1), new Object[]{"A", "A", Character.valueOf('A'), "bone"});

		// Swords //
		// Iron Sword
		craftingManager.addRecipe(
				new ItemStack(Item.swordSteel, 1),
				" A ", " A ", " C ",
				Character.valueOf('A'), "ingot_iron",
				Character.valueOf('C'), "stick");

		// Diamond Sword
		craftingManager.addRecipe(
				new ItemStack(Item.swordDiamond, 1),
				" A ", " A ", " C ",
				Character.valueOf('A'), "ingot_diamond",
				Character.valueOf('C'), "stick");

		// Bow & Arrows
		craftingManager.addRecipe(
				new ItemStack(Item.bow, 1),
                " #X", "# X", " #X",
                Character.valueOf('X'), "#minecraft:string",
                Character.valueOf('#'), "stick"
		);

		craftingManager.addRecipe(
				new ItemStack(Item.arrow, 2),
                "AB", "CD",
				Character.valueOf('A'), "stick",
				Character.valueOf('B'), "flint",
				Character.valueOf('C'), "feather",
				Character.valueOf('D'), "#minecraft:string"
		);
	}
}
