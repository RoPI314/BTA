package net.minecraft.src;

import java.util.Random;

public class BlockStump extends Block {

	protected BlockStump(int var1, int textureIndex) {
		super(var1, Material.wood);
		this.blockIndexInTexture = textureIndex;
	}

	protected void chisel(World var1, int var2, int var3, int var4) {
		this.chisel(var1, var2, var3, var4, var1.getBlockMetadata(var2, var3, var4));
	}

	protected void chisel(World var1, int var2, int var3, int var4, int metadata) {
		if (metadata >= 3) {
			var1.setBlockWithNotify(var2, var3, var4, Block.workbench.blockID);
		} else {
			var1.setBlockAndMetadataWithNotify(var2, var3, var4, this.blockID, metadata + 1);
		}

	}

	public void onBlockDestroyedByPlayer(World world, EntityPlayer player, int x, int y, int z, int metadata, int side) {
		ItemStack var7 = player != null ? player.getCurrentEquippedItem() : null;
		if(var7 != null && var7.canHarvestBlock(this)) {
			this.chisel(world, x, y, z, metadata);
		}

	}

	public int quantityDropped(Random random) {
		return 0;
	}

	public int getBlockTextureFromSideAndMetadata(int side, int metadata) {
		if(side == 0) {
			return 21;
		}

		if(side == 1) {
			if(metadata == 0) {
				return 21;
			}
			return 59;
		}

		// sides 2-5
		if(metadata == 0) {
			return 106;
		}

		return this.blockIndexInTexture + metadata - 1;
	}

	public int getBlockTextureFromSide(int side) {
		return this.getBlockTextureFromSideAndMetadata(side, 0);
	}
}
