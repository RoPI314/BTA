package net.minecraft.src;

public interface IRecipe {
    boolean matches(int[] grid);
    ItemStack getCraftingResult(int[] grid);
    ItemStack[] getExtraOutputs();
    int getRecipeSize();
    void onCrafted(InventoryCrafting grid);
}