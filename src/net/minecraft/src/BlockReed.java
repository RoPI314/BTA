package net.minecraft.src;

import java.util.Random;

public class BlockReed extends Block {
	protected BlockReed(int var1, int var2) {
		super(var1, Material.plants);
		this.blockIndexInTexture = var2;
		float var3 = 6.0F / 16.0F;
		this.setBlockBounds(0.5F - var3, 0.0F, 0.5F - var3, 0.5F + var3, 1.0F, 0.5F + var3);
		this.setTickOnLoad(true);
	}

	public boolean isReed(World world, int x, int y, int z) {
		int blockID = world.getBlockId(x, y, z);
		return blockID == Block.reed.blockID || blockID == Block.reedRoots.blockID;
	}

	public void updateTick(World world, int x, int y, int z, Random random) {
		if(world.getBlockId(x, y + 1, z) == 0) {
			int height;
			for(height = 1; isReed(world, x, y - height, z); ++height) {
			}

			if(height < 3) {
				int metadata = world.getBlockMetadata(x, y, z);
				if(metadata == 15) {
					world.setBlockWithNotify(x, y + 1, z, Block.reed.blockID);
					world.setBlockMetadataWithNotify(x, y, z, 0);
				} else {
					world.setBlockMetadataWithNotify(x, y, z, metadata + 1);
				}
			}
		}

	}

	public boolean canPlaceBlockAt(World world, int x, int y, int z) {
		int below = world.getBlockId(x, y - 1, z);

		// can stack on a root
		if(below == Block.reedRoots.blockID) {
			if (this.blockID != Block.reedRoots.blockID) {
				return true;
			}
		}

		// can stack on top of itself
		if(below == this.blockID) {
			return true;
		}

		// otherwise it needs a suitable ground block...
		if(below != Block.grass.blockID
				&& below != Block.dirt.blockID
				&& below != Block.sand.blockID
				&& below != Block.looseDirt.blockID) {
			return false;
		}

		// ...with water directly next to it, one level down
		if(world.getBlockMaterial(x - 1, y - 1, z) == Material.water) {
			return true;
		}

		if(world.getBlockMaterial(x + 1, y - 1, z) == Material.water) {
			return true;
		}

		if(world.getBlockMaterial(x, y - 1, z - 1) == Material.water) {
			return true;
		}

		return world.getBlockMaterial(x, y - 1, z + 1) == Material.water;
	}

	public void onNeighborBlockChange(World var1, int var2, int var3, int var4, int var5) {
		this.checkBlockCoordValid(var1, var2, var3, var4);
	}

	protected final void checkBlockCoordValid(World var1, int var2, int var3, int var4) {
		if(!this.canBlockStay(var1, var2, var3, var4)) {
			this.dropBlockAsItem(var1, (ItemStack)null, var2, var3, var4, var1.getBlockMetadata(var2, var3, var4));
			var1.setBlockWithNotify(var2, var3, var4, 0);
		}

	}

	public boolean canBlockStay(World var1, int var2, int var3, int var4) {
		return this.canPlaceBlockAt(var1, var2, var3, var4);
	}

	public AxisAlignedBB getCollisionBoundingBoxFromPool(World var1, int var2, int var3, int var4) {
		return null;
	}

	public int idDropped(int var1, ItemStack var2, Random var3) {
		return Item.reed.shiftedIndex;
	}

	public boolean isOpaqueCube() {
		return false;
	}

	public boolean renderAsNormalBlock() {
		return false;
	}

	public int getRenderType() {
		return 1;
	}
}
