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

	public int idDropped(int var1, ItemStack var2, Random var3) {
		return var2 != null && var2.itemID == Item.axeStone.shiftedIndex ? Block.wood.blockID : Item.bark.shiftedIndex;
	}

	public void onBlockDestroyedByExplosion(World var1, int var2, int var3, int var4, int var5) {
		int var6 = 2 + var1.rand.nextInt(3);
		this.dropItems(var1, var2, var3, var4, Item.sawdust.shiftedIndex, var6);
	}

	public void onBlockDestroyedByPlayer(World var1, EntityPlayer var2, int var3, int var4, int var5, int var6) {
		ItemStack var7 = var2.getCurrentEquippedItem();
		if(var7 == null || var7.itemID != Item.axeStone.shiftedIndex) {
			var1.setBlock(var3, var4, var5, Block.strippedLog1.blockID);
		}
	}

	public int getBlockTextureFromSide(int var1) {
		return var1 <= 1 ? 21 : 20;
	}
}
