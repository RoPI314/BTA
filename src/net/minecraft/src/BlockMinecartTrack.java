package net.minecraft.src;

import java.util.Random;

public class BlockMinecartTrack extends Block {
	protected BlockMinecartTrack(int var1, int var2) {
		super(var1, var2, Material.circuits);
		this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 2.0F / 16.0F, 1.0F);
	}

	public AxisAlignedBB getCollisionBoundingBoxFromPool(World world, int x, int y, int z) {
		return null;
	}

	public boolean isOpaqueCube() {
		return false;
	}

	public MovingObjectPosition collisionRayTrace(World var1, int var2, int var3, int var4, Vec3D var5, Vec3D var6) {
		this.setBlockBoundsBasedOnState(var1, var2, var3, var4);
		return super.collisionRayTrace(var1, var2, var3, var4, var5, var6);
	}

	public void setBlockBoundsBasedOnState(IBlockAccess var1, int var2, int var3, int var4) {
		int var5 = var1.getBlockMetadata(var2, var3, var4);
		if(var5 >= 2 && var5 <= 5) {
			this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 10.0F / 16.0F, 1.0F);
		} else {
			this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 2.0F / 16.0F, 1.0F);
		}

	}

	public int getBlockTextureFromSideAndMetadata(int side, int metadata) {
		return metadata >= 6 ? this.blockIndexInTexture - 16 : this.blockIndexInTexture;
	}

	public boolean renderAsNormalBlock() {
		return false;
	}

	public int getRenderType() {
		return 9;
	}

	public int quantityDropped(Random random) {
		return 1;
	}

	public boolean canPlaceBlockAt(World var1, int var2, int var3, int var4) {
		return var1.isBlockNormalCube(var2, var3 - 1, var4);
	}

	public void onBlockAdded(World world, int x, int y, int z) {
		world.setBlockMetadataWithNotify(x, y, z, 15);
		this.refreshTrackShape(world, x, y, z);
	}

	public void onNeighborBlockChange(World world, int x, int y, int z, int blockID) {
		int var6 = world.getBlockMetadata(x, y, z);
		boolean var7 = false;
		if(!world.isBlockNormalCube(x, y - 1, z)) {
			var7 = true;
		}

		if(var6 == 2 && !world.isBlockNormalCube(x + 1, y, z)) {
			var7 = true;
		}

		if(var6 == 3 && !world.isBlockNormalCube(x - 1, y, z)) {
			var7 = true;
		}

		if(var6 == 4 && !world.isBlockNormalCube(x, y, z - 1)) {
			var7 = true;
		}

		if(var6 == 5 && !world.isBlockNormalCube(x, y, z + 1)) {
			var7 = true;
		}

		if(var7) {
			this.dropBlockAsItem(world, (ItemStack)null, x, y, z, world.getBlockMetadata(x, y, z));
			world.setBlockWithNotify(x, y, z, 0);
		} else if(blockID > 0 && Block.blocksList[blockID].canProvidePower() && MinecartTrackLogic.getNAdjacentTracks(new MinecartTrackLogic(this, world, x, y, z)) == 3) {
			this.refreshTrackShape(world, x, y, z);
		}

	}

	private void refreshTrackShape(World var1, int var2, int var3, int var4) {
		(new MinecartTrackLogic(this, var1, var2, var3, var4)).place(var1.isBlockIndirectlyGettingPowered(var2, var3, var4));
	}
}
