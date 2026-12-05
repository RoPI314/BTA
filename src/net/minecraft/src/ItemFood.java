package net.minecraft.src;

public class ItemFood extends Item {
	private int healAmount;

	public ItemFood(int var1, int var2) {
		super(var1);
		this.healAmount = var2;
		this.maxStackSize = 1;
	}

	public ItemStack onItemRightClick(ItemStack var1, World var2, EntityPlayer player) {
		if (player.health < player.heartsHalvesLife) {
			--var1.stackSize;
			player.heal(this.healAmount);
		}
		return var1;
	}
}
