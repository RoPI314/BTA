package net.minecraft.src;

import java.util.ArrayList;
import java.util.List;

public class CraftingInventoryCB {
	protected List list = new ArrayList();

	public void onCraftGuiClosed(EntityPlayer var1) {
		InventoryPlayer var2 = var1.inventory;
		if(var2.draggedItemStack != null) {
			var1.dropPlayerItem(var2.draggedItemStack);
		}

	}

	protected void giveExtraOutputs(IRecipe recipe, EntityPlayer player) {
		ItemStack[] extras = recipe.getExtraOutputs();
		if(extras == null) {
			return;
		}

		for(int i = 0; i < extras.length; ++i) {
			ItemStack stack = extras[i];
			// same path as picking an item up off the ground
			if(!player.inventory.addItemStackToInventory(stack) && stack.stackSize > 0) {
				player.dropPlayerItem(stack);
			}
		}
	}

	public void onResultTaken(EntityPlayer player) {
	}

	public void onCraftMatrixChanged(IInventory var1) {
	}
}
