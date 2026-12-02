package net.minecraft.src;

import java.util.Random;

public class BlockStump extends Block {

	protected BlockStump(int var1) {
		super(var1, Material.wood);
		this.blockIndexInTexture = 78;
	}

	protected void chisel(World var1, int var2, int var3, int var4) {
		this.chisel(var1, var2, var3, var4, var1.getBlockMetadata(var2, var3, var4));
	}

	protected void chisel(World var1, int var2, int var3, int var4, int var5) {
		if(var5 == 0) {
			var1.setBlockAndMetadataWithNotify(var2, var3, var4, this.blockID, 1);
		} else if(var5 == 1) {
			var1.setBlockWithNotify(var2, var3, var4, Block.workbench.blockID);
		}

	}

	public void onBlockDestroyedByPlayer(World world, EntityPlayer player, int x, int y, int z, int metadata) {
		ItemStack var7 = player != null ? player.getCurrentEquippedItem() : null;
		if(var7 != null && var7.canHarvestBlock(this)) {
			this.chisel(world, x, y, z, metadata);
		}

	}

	public int quantityDropped(Random var1) {
		return 0;
	}

	public int getBlockTextureFromSideAndMetadata(int var1, int var2) {
		return var1 == 0 ? 21 : (var1 == 1 ? (var2 == 0 ? 21 : 77) : (var2 == 0 ? 106 : (var1 != 2 && var1 != 4 ? this.blockIndexInTexture : this.blockIndexInTexture + 1)));
	}

	public int getBlockTextureFromSide(int var1) {
		return this.getBlockTextureFromSideAndMetadata(var1, 0);
	}
}
