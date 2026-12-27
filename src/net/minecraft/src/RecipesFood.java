package net.minecraft.src;

public class RecipesFood {
	public void addRecipes(CraftingManager CM) {
		CM.addRecipe(new ItemStack(Item.bowlSoup), new Object[]{"Y", "X", "#", Character.valueOf('X'), "mushroom_brown", Character.valueOf('Y'), "mushroom_red", Character.valueOf('#'), "bowl_empty"});
		CM.addRecipe(new ItemStack(Item.bowlSoup), new Object[]{"Y", "X", "#", Character.valueOf('X'), "mushroom_red", Character.valueOf('Y'), "mushroom_brown", Character.valueOf('#'), "bowl_empty"});
		CM.addShapelessRecipe(new ItemStack(Item.curedMeat), "pork_raw", "nitre");
	}
}
