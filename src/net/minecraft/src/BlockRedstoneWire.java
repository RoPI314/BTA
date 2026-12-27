package net.minecraft.src;

import java.util.Random;

public class BlockRedstoneWire extends Block {
	private boolean wiresProvidePower = true;

	public BlockRedstoneWire(int var1, int var2) {
		super(var1, var2, Material.circuits);
		this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F / 16.0F, 1.0F);
	}

	public int getBlockTextureFromSideAndMetadata(int side, int metadata) {
		return this.blockIndexInTexture + (metadata > 0 ? 16 : 0);
	}

	public AxisAlignedBB getCollisionBoundingBoxFromPool(World world, int x, int y, int z) {
		return null;
	}

	public boolean isOpaqueCube() {
		return false;
	}

	public boolean renderAsNormalBlock() {
		return false;
	}

	public int getRenderType() {
		return 5;
	}

	public boolean canPlaceBlockAt(World var1, int var2, int var3, int var4) {
		return var1.isBlockNormalCube(var2, var3 - 1, var4);
	}

	private void updateAndPropagateCurrentStrength(World var1, int var2, int var3, int var4) {
		int var5 = var1.getBlockMetadata(var2, var3, var4);
		int var6 = 0;
		this.wiresProvidePower = false;
		boolean var7 = var1.isBlockIndirectlyGettingPowered(var2, var3, var4);
		this.wiresProvidePower = true;
		int var8;
		int var9;
		int var10;
		if(var7) {
			var6 = 15;
		} else {
			for(var8 = 0; var8 < 4; ++var8) {
				var9 = var2;
				var10 = var4;
				if(var8 == 0) {
					var9 = var2 - 1;
				}

				if(var8 == 1) {
					++var9;
				}

				if(var8 == 2) {
					var10 = var4 - 1;
				}

				if(var8 == 3) {
					++var10;
				}

				var6 = this.getMaxCurrentStrength(var1, var9, var3, var10, var6);
				if(var1.isBlockNormalCube(var9, var3, var10) && !var1.isBlockNormalCube(var2, var3 + 1, var4)) {
					var6 = this.getMaxCurrentStrength(var1, var9, var3 + 1, var10, var6);
				} else if(!var1.isBlockNormalCube(var9, var3, var10)) {
					var6 = this.getMaxCurrentStrength(var1, var9, var3 - 1, var10, var6);
				}
			}

			if(var6 > 0) {
				--var6;
			} else {
				var6 = 0;
			}
		}

		if(var5 != var6) {
			var1.setBlockMetadataWithNotify(var2, var3, var4, var6);
			var1.markBlocksDirty(var2, var3, var4, var2, var3, var4);
			if(var6 > 0) {
				--var6;
			}

			for(var8 = 0; var8 < 4; ++var8) {
				var9 = var2;
				var10 = var4;
				int var11 = var3 - 1;
				if(var8 == 0) {
					var9 = var2 - 1;
				}

				if(var8 == 1) {
					++var9;
				}

				if(var8 == 2) {
					var10 = var4 - 1;
				}

				if(var8 == 3) {
					++var10;
				}

				if(var1.isBlockNormalCube(var9, var3, var10)) {
					var11 += 2;
				}

				int var12 = this.getMaxCurrentStrength(var1, var9, var3, var10, -1);
				if(var12 >= 0 && var12 != var6) {
					this.updateAndPropagateCurrentStrength(var1, var9, var3, var10);
				}

				var12 = this.getMaxCurrentStrength(var1, var9, var11, var10, -1);
				if(var12 >= 0 && var12 != var6) {
					this.updateAndPropagateCurrentStrength(var1, var9, var11, var10);
				}
			}

			if(var5 == 0 || var6 == 0) {
				var1.notifyBlocksOfNeighborChange(var2, var3, var4, this.blockID);
				var1.notifyBlocksOfNeighborChange(var2 - 1, var3, var4, this.blockID);
				var1.notifyBlocksOfNeighborChange(var2 + 1, var3, var4, this.blockID);
				var1.notifyBlocksOfNeighborChange(var2, var3, var4 - 1, this.blockID);
				var1.notifyBlocksOfNeighborChange(var2, var3, var4 + 1, this.blockID);
				var1.notifyBlocksOfNeighborChange(var2, var3 - 1, var4, this.blockID);
				var1.notifyBlocksOfNeighborChange(var2, var3 + 1, var4, this.blockID);
			}
		}

	}

	private void notifyWireNeighborsOfNeighborChange(World var1, int var2, int var3, int var4) {
		if(var1.getBlockId(var2, var3, var4) == this.blockID) {
			var1.notifyBlocksOfNeighborChange(var2, var3, var4, this.blockID);
			var1.notifyBlocksOfNeighborChange(var2 - 1, var3, var4, this.blockID);
			var1.notifyBlocksOfNeighborChange(var2 + 1, var3, var4, this.blockID);
			var1.notifyBlocksOfNeighborChange(var2, var3, var4 - 1, this.blockID);
			var1.notifyBlocksOfNeighborChange(var2, var3, var4 + 1, this.blockID);
			var1.notifyBlocksOfNeighborChange(var2, var3 - 1, var4, this.blockID);
			var1.notifyBlocksOfNeighborChange(var2, var3 + 1, var4, this.blockID);
		}

	}

	public void onBlockAdded(World world, int x, int y, int z) {
		super.onBlockAdded(world, x, y, z);
		this.updateAndPropagateCurrentStrength(world, x, y, z);
		world.notifyBlocksOfNeighborChange(x, y + 1, z, this.blockID);
		world.notifyBlocksOfNeighborChange(x, y - 1, z, this.blockID);
		this.notifyWireNeighborsOfNeighborChange(world, x - 1, y, z);
		this.notifyWireNeighborsOfNeighborChange(world, x + 1, y, z);
		this.notifyWireNeighborsOfNeighborChange(world, x, y, z - 1);
		this.notifyWireNeighborsOfNeighborChange(world, x, y, z + 1);
		if(world.isBlockNormalCube(x - 1, y, z)) {
			this.notifyWireNeighborsOfNeighborChange(world, x - 1, y + 1, z);
		} else {
			this.notifyWireNeighborsOfNeighborChange(world, x - 1, y - 1, z);
		}

		if(world.isBlockNormalCube(x + 1, y, z)) {
			this.notifyWireNeighborsOfNeighborChange(world, x + 1, y + 1, z);
		} else {
			this.notifyWireNeighborsOfNeighborChange(world, x + 1, y - 1, z);
		}

		if(world.isBlockNormalCube(x, y, z - 1)) {
			this.notifyWireNeighborsOfNeighborChange(world, x, y + 1, z - 1);
		} else {
			this.notifyWireNeighborsOfNeighborChange(world, x, y - 1, z - 1);
		}

		if(world.isBlockNormalCube(x, y, z + 1)) {
			this.notifyWireNeighborsOfNeighborChange(world, x, y + 1, z + 1);
		} else {
			this.notifyWireNeighborsOfNeighborChange(world, x, y - 1, z + 1);
		}

	}

	public void onBlockRemoval(World world, int x, int y, int z) {
		super.onBlockRemoval(world, x, y, z);
		world.notifyBlocksOfNeighborChange(x, y + 1, z, this.blockID);
		world.notifyBlocksOfNeighborChange(x, y - 1, z, this.blockID);
		this.updateAndPropagateCurrentStrength(world, x, y, z);
		this.notifyWireNeighborsOfNeighborChange(world, x - 1, y, z);
		this.notifyWireNeighborsOfNeighborChange(world, x + 1, y, z);
		this.notifyWireNeighborsOfNeighborChange(world, x, y, z - 1);
		this.notifyWireNeighborsOfNeighborChange(world, x, y, z + 1);
		if(world.isBlockNormalCube(x - 1, y, z)) {
			this.notifyWireNeighborsOfNeighborChange(world, x - 1, y + 1, z);
		} else {
			this.notifyWireNeighborsOfNeighborChange(world, x - 1, y - 1, z);
		}

		if(world.isBlockNormalCube(x + 1, y, z)) {
			this.notifyWireNeighborsOfNeighborChange(world, x + 1, y + 1, z);
		} else {
			this.notifyWireNeighborsOfNeighborChange(world, x + 1, y - 1, z);
		}

		if(world.isBlockNormalCube(x, y, z - 1)) {
			this.notifyWireNeighborsOfNeighborChange(world, x, y + 1, z - 1);
		} else {
			this.notifyWireNeighborsOfNeighborChange(world, x, y - 1, z - 1);
		}

		if(world.isBlockNormalCube(x, y, z + 1)) {
			this.notifyWireNeighborsOfNeighborChange(world, x, y + 1, z + 1);
		} else {
			this.notifyWireNeighborsOfNeighborChange(world, x, y - 1, z + 1);
		}

	}

	private int getMaxCurrentStrength(World var1, int var2, int var3, int var4, int var5) {
		if(var1.getBlockId(var2, var3, var4) != this.blockID) {
			return var5;
		} else {
			int var6 = var1.getBlockMetadata(var2, var3, var4);
			return var6 > var5 ? var6 : var5;
		}
	}

	public void onNeighborBlockChange(World world, int x, int y, int z, int blockID) {
		int var6 = world.getBlockMetadata(x, y, z);
		boolean var7 = this.canPlaceBlockAt(world, x, y, z);
		if(!var7) {
			this.dropBlockAsItem(world, (ItemStack)null, x, y, z, var6);
			world.setBlockWithNotify(x, y, z, 0);
		} else {
			this.updateAndPropagateCurrentStrength(world, x, y, z);
		}

		super.onNeighborBlockChange(world, x, y, z, blockID);
	}

	public int idDropped(int metadata, ItemStack itemStack, Random randomg) {
		return Item.redstone.shiftedIndex;
	}

	public boolean isIndirectlyPoweringTo(World var1, int var2, int var3, int var4, int var5) {
		return !this.wiresProvidePower ? false : this.isPoweringTo(var1, var2, var3, var4, var5);
	}

	public boolean isPoweringTo(IBlockAccess var1, int var2, int var3, int var4, int var5) {
		if(!this.wiresProvidePower) {
			return false;
		} else if(var1.getBlockMetadata(var2, var3, var4) == 0) {
			return false;
		} else if(var5 == 1) {
			return true;
		} else {
			boolean var6 = isPowerProviderOrWire(var1, var2 - 1, var3, var4) || !var1.isBlockNormalCube(var2 - 1, var3, var4) && isPowerProviderOrWire(var1, var2 - 1, var3 - 1, var4);
			boolean var7 = isPowerProviderOrWire(var1, var2 + 1, var3, var4) || !var1.isBlockNormalCube(var2 + 1, var3, var4) && isPowerProviderOrWire(var1, var2 + 1, var3 - 1, var4);
			boolean var8 = isPowerProviderOrWire(var1, var2, var3, var4 - 1) || !var1.isBlockNormalCube(var2, var3, var4 - 1) && isPowerProviderOrWire(var1, var2, var3 - 1, var4 - 1);
			boolean var9 = isPowerProviderOrWire(var1, var2, var3, var4 + 1) || !var1.isBlockNormalCube(var2, var3, var4 + 1) && isPowerProviderOrWire(var1, var2, var3 - 1, var4 + 1);
			if(!var1.isBlockNormalCube(var2, var3 + 1, var4)) {
				if(var1.isBlockNormalCube(var2 - 1, var3, var4) && isPowerProviderOrWire(var1, var2 - 1, var3 + 1, var4)) {
					var6 = true;
				}

				if(var1.isBlockNormalCube(var2 + 1, var3, var4) && isPowerProviderOrWire(var1, var2 + 1, var3 + 1, var4)) {
					var7 = true;
				}

				if(var1.isBlockNormalCube(var2, var3, var4 - 1) && isPowerProviderOrWire(var1, var2, var3 + 1, var4 - 1)) {
					var8 = true;
				}

				if(var1.isBlockNormalCube(var2, var3, var4 + 1) && isPowerProviderOrWire(var1, var2, var3 + 1, var4 + 1)) {
					var9 = true;
				}
			}

			return !var8 && !var7 && !var6 && !var9 && var5 >= 2 && var5 <= 5 ? true : (var5 == 2 && var8 && !var6 && !var7 ? true : (var5 == 3 && var9 && !var6 && !var7 ? true : (var5 == 4 && var6 && !var8 && !var9 ? true : var5 == 5 && var7 && !var8 && !var9)));
		}
	}

	public boolean canProvidePower() {
		return this.wiresProvidePower;
	}

	public void randomDisplayTick(World world, int x, int y, int z, Random random) {
		if(world.getBlockMetadata(x, y, z) > 0) {
			double var6 = (double) x + 0.5D + ((double) random.nextFloat() - 0.5D) * 0.2D;
			double var8 = (double)((float) y + 1.0F / 16.0F);
			double var10 = (double) z + 0.5D + ((double) random.nextFloat() - 0.5D) * 0.2D;
			world.spawnParticle("reddust", var6, var8, var10, 0.0D, 0.0D, 0.0D);
		}

	}

	public static boolean isPowerProviderOrWire(IBlockAccess var0, int var1, int var2, int var3) {
		int var4 = var0.getBlockId(var1, var2, var3);
		return var4 == Block.redstoneWire.blockID ? true : (var4 == 0 ? false : Block.blocksList[var4].canProvidePower());
	}
}
