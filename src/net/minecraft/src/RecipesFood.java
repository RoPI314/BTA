package net.minecraft.src;

public class RecipesFood {
	public void addRecipes(CraftingManager CM) {
		CM.addRecipe(new ItemStack(Item.bowlSoup), new Object[]{"Y", "X", "#", Character.valueOf('X'), Block.mushroomBrown, Character.valueOf('Y'), Block.mushroomRed, Character.valueOf('#'), Item.bowlEmpty});
		CM.addRecipe(new ItemStack(Item.bowlSoup), new Object[]{"Y", "X", "#", Character.valueOf('X'), Block.mushroomRed, Character.valueOf('Y'), Block.mushroomBrown, Character.valueOf('#'), Item.bowlEmpty});
		CM.addShapelessRecipe(new ItemStack(Item.curedMeat), Item.porkRaw, Item.nitre);
	}
}
