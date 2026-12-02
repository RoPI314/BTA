package net.minecraft.src;

public class ItemKnitting extends ItemTool {
	int maxKnitting;

	public ItemKnitting(int itemID, int maxKnitting) {
		super(itemID, 2, 0.0F);
		this.maxStackSize = 1;
		this.maxDamage = maxKnitting;
		this.maxKnitting = maxKnitting;
	}

	public void onItemStackInit(ItemStack itemStack) {
		itemStack.itemDmg = this.maxKnitting;
	}

	public ItemStack onItemRightClick(ItemStack itemStack, World var2, EntityPlayer var3) {
		if (itemStack.itemDmg <= 0) {
			return this.onItemKnitted();
		}
		--itemStack.itemDmg;
		return itemStack;
	}

	protected ItemStack onItemKnitted() {
		return new ItemStack(0);
	}
}