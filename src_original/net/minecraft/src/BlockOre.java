package net.minecraft.src;

import java.util.Random;

public class BlockOre extends Block {
	public BlockOre(int var1, int var2) {
		super(var1, var2, Material.rock);
	}

	public void onBlockDestroyedByPlayer(World var1, EntityPlayer var2, int var3, int var4, int var5, int var6) {
		this.harvestBlock(var1, var2.getCurrentEquippedItem(), var3, var4, var5, var6);
	}

	public void onBlockDestroyedByExplosion(World var1, int var2, int var3, int var4, int var5) {
		int var6 = 2 + var1.rand.nextInt(3);
		this.dropItems(var1, var2, var3, var4, Item.looseStone.shiftedIndex, var6);
		this.dropItems(var1, var2, var3, var4, this.idDropped(var5, (ItemStack)null, var1.rand), 1);
	}

	public int idDropped(int var1, ItemStack var2, Random var3) {
		boolean var4 = this.blockID == Block.oreCoal.blockID;
		boolean var5 = this.blockID == Block.oreIron.blockID;
		boolean var6 = this.blockID == Block.oreDiamond.blockID;
		return var4 ? Item.coalDust.shiftedIndex : (var5 ? Item.ironDust.shiftedIndex : (var6 ? Item.diamond.shiftedIndex : this.blockID));
	}

	public int quantityDropped(Random var1) {
		return 0;
	}
}
