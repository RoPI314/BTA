package net.minecraft.src;

import java.util.Comparator;

public class RecipeSorter implements Comparator {
	final CraftingManager craftingManager;

	RecipeSorter(CraftingManager var1) {
		this.craftingManager = var1;
	}

	public int compare(Object var1, Object var2) {
		int var3 = ((IRecipe)var1).getRecipeSize();
		int var4 = ((IRecipe)var2).getRecipeSize();
		return var4 < var3 ? -1 : (var4 > var3 ? 1 : 0);
	}
}