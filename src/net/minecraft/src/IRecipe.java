package net.minecraft.src;

public interface IRecipe {
    boolean matchesGrid(int[] grid);
    ItemStack craftResult(int[] grid);
    int recipeSize();
    int tagCount();
    void onCrafted(InventoryCrafting grid);
    ItemStack[] getExtraOutputs();
}