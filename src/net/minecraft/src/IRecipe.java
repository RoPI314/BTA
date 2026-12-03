package net.minecraft.src;

public interface IRecipe {
    boolean matchesGrid(int[] grid);
    ItemStack craftResult(int[] grid);
    int recipeSize();
    void onCrafted(InventoryCrafting grid);
    ItemStack[] getExtraOutputs();
}