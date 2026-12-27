package net.minecraft.src;

public class CraftingRecipe implements IRecipe {
	private int width;
	private int height;
	private Ingredient[] ingredientMap;
	private ItemStack resultStack;
	public final int resultId;

	public CraftingRecipe(int var1, int var2, Ingredient[] var3, ItemStack var4) {
		this.resultId = var4.itemID;
		this.width = var1;
		this.height = var2;
		this.ingredientMap = var3;
		this.resultStack = var4;
	}

	public boolean matches(int[] var1) {
		for(int var2 = 0; var2 <= 3 - this.width; ++var2) {
			for(int var3 = 0; var3 <= 3 - this.height; ++var3) {
				if(this.checkMatch(var1, var2, var3, true)) {
					return true;
				}

				if(this.checkMatch(var1, var2, var3, false)) {
					return true;
				}
			}
		}

		return false;
	}

	public boolean matchesGrid(int[] grid) {
		return this.matches(grid);
	}

	private boolean checkMatch(int[] var1, int var2, int var3, boolean var4) {
		for(int var5 = 0; var5 < 3; ++var5) {
			for(int var6 = 0; var6 < 3; ++var6) {
				int var7 = var5 - var2;
				int var8 = var6 - var3;
				Ingredient var9 = null;
				if(var7 >= 0 && var8 >= 0 && var7 < this.width && var8 < this.height) {
					if(var4) {
						var9 = this.ingredientMap[this.width - var7 - 1 + var8 * this.width];
					} else {
						var9 = this.ingredientMap[var7 + var8 * this.width];
					}
				}

				int id = var1[var5 + var6 * 3];
				if(var9 == null ? id != -1 : !var9.matches(id)) {
					return false;
				}
			}
		}

		return true;
	}

	public ItemStack getCraftingResult(int[] var1) {
		return new ItemStack(this.resultStack.itemID, this.resultStack.stackSize);
	}

	public ItemStack craftResult(int[] grid) {
		return this.getCraftingResult(grid);
	}


	public ItemStack[] getExtraOutputs() {
		return null;
	}

	public void onCrafted(InventoryCrafting grid) {
		for(int i = 0; i < grid.getSizeInventory(); ++i) {
			if(grid.getStackInSlot(i) != null) {
				grid.decrStackSize(i, 1);
			}
		}
	}

	public int tagCount() {
		int count = 0;
		for(Ingredient ingredient : this.ingredientMap) {
			if(ingredient != null && ingredient.isTag()) ++count;
		}

		return count;
	}

	public int getRecipeSize() {
		return this.width * this.height;
	}

	public int recipeSize() {
		return this.getRecipeSize();
	}
}
