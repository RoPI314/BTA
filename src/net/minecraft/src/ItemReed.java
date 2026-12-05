package net.minecraft.src;

public class ItemReed extends ItemBlockPlacer {
	public ItemReed(int var1, Block var2) {
		super(var1, var2);
	}

	public boolean onItemUse(ItemStack itemStack, EntityPlayer player, World world, int x, int y, int z, int side) {
		return false;
	}
}