package net.minecraft.src;

import java.util.Random;

public class BlockStrippedLog extends Block {
	private int level;

	protected BlockStrippedLog(int var1, int var2) {
		super(var1, 104, Material.wood);
		this.level = var2;
		float var3 = 1.0F / 16.0F * (float)(var2 + 1);
		this.setBlockBounds(0.0F + var3, 0.0F, 0.0F + var3, 1.0F - var3, 1.0F, 1.0F - var3);
	}

	public void onBlockDestroyedByExplosion(World var1, int var2, int var3, int var4, int var5) {
		this.dropItems(var1, var2, var3, var4, Item.sawdust.shiftedIndex, 2);
	}

	public int quantityDropped(ItemStack var1, Random var2) {
		int var3 = this.level < 4 ? 1 : 2;
		if(var1 != null) {
			var3 = var1.itemID == Item.axeStone.shiftedIndex ? 2 : var3;
		}

		return var3;
	}

	public int idDropped(int var1, ItemStack var2, Random var3) {
		int var4 = (this.level & 1) == 0 && this.level < 4 ? Item.stick.shiftedIndex : Item.sawdust.shiftedIndex;
		if(var2 != null) {
			var4 = var2.itemID == Item.axeStone.shiftedIndex ? Item.sawdust.shiftedIndex : var4;
		}

		return var4;
	}

	public void onBlockDestroyedByPlayer(World var1, EntityPlayer var2, int var3, int var4, int var5, int var6) {
		ItemStack var7 = var2.getCurrentEquippedItem();
		if(var7 == null || var7.itemID != Item.axeStone.shiftedIndex) {
			if(this.level == 0) {
				var1.setBlock(var3, var4, var5, Block.strippedLog2.blockID);
			} else if(this.level == 1) {
				var1.setBlock(var3, var4, var5, Block.strippedLog3.blockID);
			} else if(this.level == 2) {
				var1.setBlock(var3, var4, var5, Block.strippedLog4.blockID);
			} else if(this.level == 3) {
				var1.setBlock(var3, var4, var5, Block.strippedLog5.blockID);
			}

		}
	}

	public boolean isOpaqueCube() {
		return false;
	}

	public int getBlockTextureFromSide(int var1) {
		return var1 <= 1 ? 105 : 104;
	}
}
