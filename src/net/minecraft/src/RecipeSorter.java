package net.minecraft.src;

import java.util.Comparator;

public class RecipeSorter implements Comparator {
	final CraftingManager craftingManager;

	RecipeSorter(CraftingManager var1) {
		this.craftingManager = var1;
	}

	public int compare(Object var1, Object var2) {
		int var3 = ((IRecipe)var1).recipeSize();
		int var4 = ((IRecipe)var2).recipeSize();
		if(var3 != var4) return var4 < var3 ? -1 : 1;

		// same size: exact recipes are checked before tag recipes
		return ((IRecipe)var1).tagCount() - ((IRecipe)var2).tagCount();
	}
}