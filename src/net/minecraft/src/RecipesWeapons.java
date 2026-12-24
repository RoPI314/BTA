package net.minecraft.src;

public class RecipesWeapons {
	private String[][] recipePatterns = new String[][]{{"X", "X", "#"}};
	private Object[][] recipeItems = new Object[][]{{Block.planks, Block.cobblestone, Item.ingotIron, Item.diamond, Item.ingotGold}, {Item.swordWood, Item.swordStone, Item.swordSteel, Item.swordDiamond, Item.swordGold}};

	public void addRecipes(CraftingManager craftingManager) {
		// Wooden Club
		craftingManager.addRecipe(new ItemStack(Item.club, 1), new Object[]{"A", "A", Character.valueOf('A'), Item.stick});

		// Bone Club
		craftingManager.addRecipe(new ItemStack(Item.boneClub, 1), new Object[]{"A", "A", Character.valueOf('A'), Item.bone});

		// Swords
		for(int index = 0; index < this.recipeItems[0].length; ++index) {
			Object var3 = this.recipeItems[0][index];

			for(int var4 = 0; var4 < this.recipeItems.length - 1; ++var4) {
				Item var5 = (Item)this.recipeItems[var4 + 1][index];
				craftingManager.addRecipe(new ItemStack(var5), new Object[]{this.recipePatterns[var4], Character.valueOf('#'), Item.stick, Character.valueOf('X'), var3});
			}
		}

		// Bow & Arrows
		craftingManager.addRecipe(new ItemStack(Item.bow, 1), new Object[]{" #X", "# X", " #X", Character.valueOf('X'), Item.silk, Character.valueOf('#'), Item.stick});
		craftingManager.addRecipe(
				new ItemStack(Item.arrow, 2),
                "AB", "CD",
				Character.valueOf('A'), Item.stick,
				Character.valueOf('B'), Item.flint,
				Character.valueOf('C'), Item.feather,
				Character.valueOf('D'), Item.silk
		);
	}
}
