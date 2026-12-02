package net.minecraft.src;

public class ItemKnitting extends ItemTool {
	int knitting;
	int maxKnitting;

	public ItemKnitting(int var1, int var2) {
		super(var1, 2, 0.0F);
		this.maxStackSize = 1;
		this.maxDamage = var2;
		this.maxKnitting = var2;
		this.knitting = 0;
	}

	public void onItemStackInit(ItemStack var1) {
		var1.itemDmg = this.maxKnitting;
	}

	public ItemStack onItemRightClick(ItemStack var1, World var2, EntityPlayer var3) {
		var1.itemDmg = this.maxDamage - this.knitting;
		++this.knitting;
		return this.knitting > this.maxKnitting ? this.onItemKnitted() : var1;
	}

	protected ItemStack onItemKnitted() {
		return new ItemStack(0);
	}
}
