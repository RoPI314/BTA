package net.minecraft.src;

import java.util.Random;

public class BlockLog extends Block {
	protected BlockLog(int var1, int var2) {
		super(var1, var2, Material.wood);
		this.blockIndexInTexture = var2;
	}

	public int quantityDropped(ItemStack var1, Random var2) {
		return 1;
	}

	public int idDropped(int var1, ItemStack itemStack, Random var3) {
		boolean isAxe = itemStack != null && (itemStack.getItem() instanceof ItemAxe);

		return isAxe ? Block.wood.blockID : Item.bark.shiftedIndex;
	}

	public void onBlockDestroyedByExplosion(World var1, int var2, int var3, int var4, int var5) {
		int var6 = 2 + var1.rand.nextInt(3);
		this.dropItems(var1, var2, var3, var4, Item.sawdust.shiftedIndex, var6);
	}

	public void onBlockDestroyedByPlayer(World world, EntityPlayer player, int x, int y, int z, int metadata) {
		ItemStack itemStack = player.getCurrentEquippedItem();
		boolean isAxe = itemStack != null && (itemStack.getItem() instanceof ItemAxe);

		if(!isAxe) {
			world.setBlockAndMetadata(x, y, z, Block.strippedLog.blockID, 0);
		}
	}

	public int getBlockTextureFromSide(int var1) {
		return var1 <= 1 ? 21 : 20;
	}
}
