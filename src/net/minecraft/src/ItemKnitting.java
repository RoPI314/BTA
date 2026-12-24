package net.minecraft.src;

public class ItemKnitting extends ItemTool {
	int maxKnitting;

	public ItemKnitting(int itemID, int maxKnitting) {
		super(itemID, 1, 0.0F);
		this.addTag("bta:knitting");
		this.maxStackSize = 1;
		this.maxDamage = maxKnitting;
		this.maxKnitting = maxKnitting;
	}

	public void hitEntity(ItemStack var1, EntityLiving var2) {
	}

	public void onItemStackInit(ItemStack itemStack) {
		itemStack.itemDmg = this.maxKnitting;
	}

	public ItemStack onItemRightClick(ItemStack itemStack, World var2, EntityPlayer var3) {
		if (itemStack.itemDmg <= 1) {
			return this.onItemKnitted();
		}
		--itemStack.itemDmg;
		return itemStack;
	}

	public void onBlockDestroyed(ItemStack var1, int var2, int var3, int var4, int var5) {
	}

	public boolean onItemUse(ItemStack var1, EntityPlayer var2, World var3, int var4, int var5, int var6, int var7) {
		return true;
	}

	protected ItemStack onItemKnitted() {
		return new ItemStack(0);
	}
}