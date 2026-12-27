package net.minecraft.src;

import java.util.Random;

public class BlockLadder extends Block {
	protected BlockLadder(int var1, int var2) {
		super(var1, var2, Material.circuits);
	}

	public AxisAlignedBB getCollisionBoundingBoxFromPool(World world, int x, int y, int z) {
		int var5 = world.getBlockMetadata(x, y, z);
		float var6 = 2.0F / 16.0F;
		if(var5 == 2) {
			this.setBlockBounds(0.0F, 0.0F, 1.0F - var6, 1.0F, 1.0F, 1.0F);
		}

		if(var5 == 3) {
			this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, var6);
		}

		if(var5 == 4) {
			this.setBlockBounds(1.0F - var6, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
		}

		if(var5 == 5) {
			this.setBlockBounds(0.0F, 0.0F, 0.0F, var6, 1.0F, 1.0F);
		}

		return super.getCollisionBoundingBoxFromPool(world, x, y, z);
	}

	public AxisAlignedBB getSelectedBoundingBoxFromPool(World world, int x, int y, int z) {
		int var5 = world.getBlockMetadata(x, y, z);
		float var6 = 2.0F / 16.0F;
		if(var5 == 2) {
			this.setBlockBounds(0.0F, 0.0F, 1.0F - var6, 1.0F, 1.0F, 1.0F);
		}

		if(var5 == 3) {
			this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, var6);
		}

		if(var5 == 4) {
			this.setBlockBounds(1.0F - var6, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
		}

		if(var5 == 5) {
			this.setBlockBounds(0.0F, 0.0F, 0.0F, var6, 1.0F, 1.0F);
		}

		return super.getSelectedBoundingBoxFromPool(world, x, y, z);
	}

	public boolean isOpaqueCube() {
		return false;
	}

	public boolean renderAsNormalBlock() {
		return false;
	}

	public int getRenderType() {
		return 8;
	}

	public boolean canPlaceBlockAt(World var1, int var2, int var3, int var4) {
		return var1.isBlockNormalCube(var2 - 1, var3, var4) ? true : (var1.isBlockNormalCube(var2 + 1, var3, var4) ? true : (var1.isBlockNormalCube(var2, var3, var4 - 1) ? true : var1.isBlockNormalCube(var2, var3, var4 + 1)));
	}

	public void onBlockPlaced(World var1, int var2, int var3, int var4, int var5) {
		int var6 = var1.getBlockMetadata(var2, var3, var4);
		if((var6 == 0 || var5 == 2) && var1.isBlockNormalCube(var2, var3, var4 + 1)) {
			var6 = 2;
		}

		if((var6 == 0 || var5 == 3) && var1.isBlockNormalCube(var2, var3, var4 - 1)) {
			var6 = 3;
		}

		if((var6 == 0 || var5 == 4) && var1.isBlockNormalCube(var2 + 1, var3, var4)) {
			var6 = 4;
		}

		if((var6 == 0 || var5 == 5) && var1.isBlockNormalCube(var2 - 1, var3, var4)) {
			var6 = 5;
		}

		var1.setBlockMetadataWithNotify(var2, var3, var4, var6);
	}

	public void onNeighborBlockChange(World world, int x, int y, int z, int blockID) {
		int var6 = world.getBlockMetadata(x, y, z);
		boolean var7 = false;
		if(var6 == 2 && world.isBlockNormalCube(x, y, z + 1)) {
			var7 = true;
		}

		if(var6 == 3 && world.isBlockNormalCube(x, y, z - 1)) {
			var7 = true;
		}

		if(var6 == 4 && world.isBlockNormalCube(x + 1, y, z)) {
			var7 = true;
		}

		if(var6 == 5 && world.isBlockNormalCube(x - 1, y, z)) {
			var7 = true;
		}

		if(!var7) {
			this.dropBlockAsItem(world, (ItemStack)null, x, y, z, var6);
			world.setBlockWithNotify(x, y, z, 0);
		}

		super.onNeighborBlockChange(world, x, y, z, blockID);
	}

	public int quantityDropped(Random random) {
		return 1;
	}
}
