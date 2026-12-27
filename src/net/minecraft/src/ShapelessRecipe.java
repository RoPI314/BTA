package net.minecraft.src;

import java.util.ArrayList;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;

public class ShapelessRecipe implements IRecipe {
    private Ingredient[] ingredients;
    private List extraOutputs = new ArrayList();
    private ItemStack resultStack;
    private Map<Ingredient, Integer> damageMap = new LinkedHashMap<Ingredient, Integer>();
    public final int resultId;

    public ShapelessRecipe(Ingredient[] ingredients, ItemStack result) {
        this.ingredients = ingredients;
        this.resultStack = result;
        this.resultId = result.itemID;
    }

    public boolean matchesGrid(int[] grid) {
        List<Integer> items = new ArrayList<Integer>();
        for(int i = 0; i < grid.length; ++i) {
            if(grid[i] != -1) items.add(Integer.valueOf(grid[i]));
        }

        return items.size() == this.ingredients.length && this.assign(items, 0, new boolean[items.size()]);
    }

    // Tries every pairing, since a tag and a name can both accept the same item
    private boolean assign(List<Integer> items, int item, boolean[] used) {
        if(item == items.size()) return true;

        for(int i = 0; i < this.ingredients.length; ++i) {
            if(!used[i] && this.ingredients[i].matches(items.get(item).intValue())) {
                used[i] = true;
                if(this.assign(items, item + 1, used)) return true;
                used[i] = false;
            }
        }

        return false;
    }

    public ItemStack craftResult(int[] grid) {
        return new ItemStack(this.resultStack.itemID, this.resultStack.stackSize);
    }

    public ShapelessRecipe setDamagedOnCraft(String tool, int amount) {
        this.damageMap.put(new Ingredient(tool), Integer.valueOf(amount));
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

            Integer damage = null;
            for(Map.Entry<Ingredient, Integer> entry : this.damageMap.entrySet()) {
                if(entry.getKey().matches(stack.itemID)) {
                    damage = entry.getValue();
                    break;
                }
            }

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

    public int tagCount() {
        int count = 0;
        for(Ingredient ingredient : this.ingredients) {
            if(ingredient.isTag()) ++count;
        }

        return count;
    }

    public int recipeSize() {
        return this.ingredients.length;
    }
}