package net.minecraft.src;

public class RecipesChisels {
	public void addRecipes(CraftingManager craftingManager) {
		// Pointy Stick
		craftingManager.addRecipe(new ItemStack(Item.pointyStick, 1), "#", Character.valueOf('#'), Item.stick);

		// Sharp Stone
		craftingManager.addRecipe(new ItemStack(Item.sharpStone, 1), "#", Character.valueOf('#'), Item.looseStone);

		// Iron Chisel
		craftingManager.addRecipe(new ItemStack(Item.ironChisel, 1), "##", "##", Character.valueOf('#'), Item.ironNugget);
	}
}
