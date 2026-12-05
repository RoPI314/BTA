package net.minecraft.src;

public class ItemSoup extends ItemFood {
	public ItemSoup(int var1, int var2) {
		super(var1, var2);
	}

	public ItemStack onItemRightClick(ItemStack var1, World var2, EntityPlayer player) {
		super.onItemRightClick(var1, var2, player);
		return new ItemStack(Item.bowlEmpty);
	}
}
