package net.minecraft.src;

import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

public class ShapelessRecipe implements IRecipe {
    private int[] ingredients;
    private List extraOutputs = new ArrayList();
    private ItemStack resultStack;
    private HashMap damageMap = new HashMap();
    public final int resultId;

    public ShapelessRecipe(int[] ingredients, ItemStack result) {
        this.ingredients = ingredients;
        this.resultStack = result;
        this.resultId = result.itemID;
    }

    public boolean matches(int[] grid) {
        List remaining = new ArrayList();
        for(int i = 0; i < this.ingredients.length; ++i) {
            remaining.add(Integer.valueOf(this.ingredients[i]));
        }

        for(int i = 0; i < grid.length; ++i) {
            if(grid[i] == -1) {
                continue;
            }

            // each grid item must use up one remaining ingredient
            if(!remaining.remove(Integer.valueOf(grid[i]))) {
                return false;
            }
        }

        return remaining.isEmpty();
    }

    public ItemStack getCraftingResult(int[] grid) {
        return new ItemStack(this.resultStack.itemID, this.resultStack.stackSize);
    }

    public ShapelessRecipe setDamagedOnCraft(Item tool, int amount) {
        this.damageMap.put(Integer.valueOf(tool.shiftedIndex), Integer.valueOf(amount));
        return this;
    }

    public ShapelessRecipe addExtraOutput(ItemStack stack) {
        this.extraOutputs.add(stack);
        return this;
    }

    public ItemStack[] getExtraOutputs() {
        if(this.extraOutputs.isEmpty()) {
            return null;
        }

        // fresh copies every time, since adding to the inventory modifies the stack
        ItemStack[] copies = new ItemStack[this.extraOutputs.size()];
        for(int i = 0; i < copies.length; ++i) {
            ItemStack s = (ItemStack)this.extraOutputs.get(i);
            copies[i] = new ItemStack(s.itemID, s.stackSize);
        }
        return copies;
    }

    public void onCrafted(InventoryCrafting grid) {
        for(int i = 0; i < grid.getSizeInventory(); ++i) {
            ItemStack stack = grid.getStackInSlot(i);
            if(stack == null) {
                continue;
            }

            Integer damage = (Integer)this.damageMap.get(Integer.valueOf(stack.itemID));
            if(damage != null) {
                stack.damageItem(damage.intValue());
                if(stack.stackSize <= 0) {
                    grid.setInventorySlotContents(i, null);
                }
            } else {
                grid.decrStackSize(i, 1);
            }
        }
    }

    public int getRecipeSize() {
        return this.ingredients.length;
    }
}