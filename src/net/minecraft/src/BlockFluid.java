package net.minecraft.src;

import java.util.Random;

public abstract class BlockFluid extends Block {
	protected int fluidType = 1;

	protected BlockFluid(int var1, Material var2) {
		super(var1, (var2 == Material.lava ? 14 : 12) * 16 + 13, var2);
		float var3 = 0.0F;
		float var4 = 0.0F;
		if(var2 == Material.lava) {
			this.fluidType = 2;
		}

		this.setBlockBounds(0.0F + var4, 0.0F + var3, 0.0F + var4, 1.0F + var4, 1.0F + var3, 1.0F + var4);
		this.setTickOnLoad(true);
	}

	public static float getFluidHeightPercent(int var0) {
		if(var0 >= 8) {
			var0 = 0;
		}

		float var1 = (float)(var0 + 1) / 9.0F;
		return var1;
	}

	public int getBlockTextureFromSide(int side) {
		return side != 0 && side != 1 ? this.blockIndexInTexture + 1 : this.blockIndexInTexture;
	}

	protected int getFlowDecay(World var1, int var2, int var3, int var4) {
		return var1.getBlockMaterial(var2, var3, var4) != this.material ? -1 : var1.getBlockMetadata(var2, var3, var4);
	}

	protected int getEffectiveFlowDecay(IBlockAccess var1, int var2, int var3, int var4) {
		if(var1.getBlockMaterial(var2, var3, var4) != this.material) {
			return -1;
		} else {
			int var5 = var1.getBlockMetadata(var2, var3, var4);
			if(var5 >= 8) {
				var5 = 0;
			}

			return var5;
		}
	}

	public boolean renderAsNormalBlock() {
		return false;
	}

	public boolean isOpaqueCube() {
		return false;
	}

	public boolean canCollideCheck(int var1, boolean var2) {
		return var2 && var1 == 0;
	}

	public boolean shouldSideBeRendered(IBlockAccess blockAccess, int x, int y, int z, int side) {
		Material var6 = blockAccess.getBlockMaterial(x, y, z);
		return var6 == this.material ? false : (var6 == Material.ice ? false : (side == 1 ? true : super.shouldSideBeRendered(blockAccess, x, y, z, side)));
	}

	public AxisAlignedBB getCollisionBoundingBoxFromPool(World world, int x, int y, int z) {
		return null;
	}

	public int getRenderType() {
		return 4;
	}

	public int idDropped(int metadata, ItemStack itemStack, Random randomg) {
		return 0;
	}

	public int quantityDropped(Random random) {
		return 0;
	}

	private Vec3D getFlowVector(IBlockAccess var1, int var2, int var3, int var4) {
		Vec3D var5 = Vec3D.createVector(0.0D, 0.0D, 0.0D);
		int var6 = this.getEffectiveFlowDecay(var1, var2, var3, var4);

		for(int var7 = 0; var7 < 4; ++var7) {
			int var8 = var2;
			int var9 = var4;
			if(var7 == 0) {
				var8 = var2 - 1;
			}

			if(var7 == 1) {
				var9 = var4 - 1;
			}

			if(var7 == 2) {
				++var8;
			}

			if(var7 == 3) {
				++var9;
			}

			int var10 = this.getEffectiveFlowDecay(var1, var8, var3, var9);
			int var11;
			if(var10 < 0) {
				if(!var1.getBlockMaterial(var8, var3, var9).getIsSolid()) {
					var10 = this.getEffectiveFlowDecay(var1, var8, var3 - 1, var9);
					if(var10 >= 0) {
						var11 = var10 - (var6 - 8);
						var5 = var5.addVector((double)((var8 - var2) * var11), (double)((var3 - var3) * var11), (double)((var9 - var4) * var11));
					}
				}
			} else if(var10 >= 0) {
				var11 = var10 - var6;
				var5 = var5.addVector((double)((var8 - var2) * var11), (double)((var3 - var3) * var11), (double)((var9 - var4) * var11));
			}
		}

		if(var1.getBlockMetadata(var2, var3, var4) >= 8) {
			boolean var12 = false;
			if(var12 || this.shouldSideBeRendered(var1, var2, var3, var4 - 1, 2)) {
				var12 = true;
			}

			if(var12 || this.shouldSideBeRendered(var1, var2, var3, var4 + 1, 3)) {
				var12 = true;
			}

			if(var12 || this.shouldSideBeRendered(var1, var2 - 1, var3, var4, 4)) {
				var12 = true;
			}

			if(var12 || this.shouldSideBeRendered(var1, var2 + 1, var3, var4, 5)) {
				var12 = true;
			}

			if(var12 || this.shouldSideBeRendered(var1, var2, var3 + 1, var4 - 1, 2)) {
				var12 = true;
			}

			if(var12 || this.shouldSideBeRendered(var1, var2, var3 + 1, var4 + 1, 3)) {
				var12 = true;
			}

			if(var12 || this.shouldSideBeRendered(var1, var2 - 1, var3 + 1, var4, 4)) {
				var12 = true;
			}

			if(var12 || this.shouldSideBeRendered(var1, var2 + 1, var3 + 1, var4, 5)) {
				var12 = true;
			}

			if(var12) {
				var5 = var5.normalize().addVector(0.0D, -6.0D, 0.0D);
			}
		}

		var5 = var5.normalize();
		return var5;
	}

	public void velocityToAddToEntity(World var1, int var2, int var3, int var4, Entity var5, Vec3D var6) {
		Vec3D var7 = this.getFlowVector(var1, var2, var3, var4);
		var6.xCoord += var7.xCoord;
		var6.yCoord += var7.yCoord;
		var6.zCoord += var7.zCoord;
	}

	public int tickRate() {
		return this.material == Material.water ? 5 : (this.material == Material.lava ? 30 : 0);
	}

	public float getBlockBrightness(IBlockAccess blockAccess, int x, int y, int z) {
		float var5 = blockAccess.getBrightness(x, y, z);
		float var6 = blockAccess.getBrightness(x, y + 1, z);
		return var5 > var6 ? var5 : var6;
	}

	public void updateTick(World world, int x, int y, int z, Random random) {
		super.updateTick(world, x, y, z, random);
	}

	public int getRenderBlockPass() {
		return this.material == Material.water ? 1 : 0;
	}

	public void randomDisplayTick(World world, int x, int y, int z, Random random) {
		if(this.material == Material.water && random.nextInt(64) == 0) {
			int var6 = world.getBlockMetadata(x, y, z);
			if(var6 > 0 && var6 < 8) {
				world.playSoundEffect((double)((float) x + 0.5F), (double)((float) y + 0.5F), (double)((float) z + 0.5F), "liquid.water", random.nextFloat() * 0.25F + 12.0F / 16.0F, random.nextFloat() * 1.0F + 0.5F);
			}
		}

		if(this.material == Material.lava && world.getBlockMaterial(x, y + 1, z) == Material.air && !world.isBlockNormalCube(x, y + 1, z) && random.nextInt(100) == 0) {
			double var12 = (double)((float) x + random.nextFloat());
			double var8 = (double) y + this.maxY;
			double var10 = (double)((float) z + random.nextFloat());
			world.spawnParticle("lava", var12, var8, var10, 0.0D, 0.0D, 0.0D);
		}

	}

	public static double getFlowDirection(IBlockAccess var0, int var1, int var2, int var3, Material var4) {
		Vec3D var5 = null;
		if(var4 == Material.water) {
			var5 = ((BlockFluid)Block.waterMoving).getFlowVector(var0, var1, var2, var3);
		}

		if(var4 == Material.lava) {
			var5 = ((BlockFluid)Block.lavaMoving).getFlowVector(var0, var1, var2, var3);
		}

		return var5.xCoord == 0.0D && var5.zCoord == 0.0D ? -1000.0D : Math.atan2(var5.zCoord, var5.xCoord) - Math.PI * 0.5D;
	}

	public void onBlockAdded(World world, int x, int y, int z) {
		this.checkForHarden(world, x, y, z);
	}

	public void onNeighborBlockChange(World world, int x, int y, int z, int blockID) {
		this.checkForHarden(world, x, y, z);
	}

	private void checkForHarden(World var1, int var2, int var3, int var4) {
		if(var1.getBlockId(var2, var3, var4) == this.blockID && this.material == Material.lava) {
			boolean var5 = false;
			if(var5 || var1.getBlockMaterial(var2, var3, var4 - 1) == Material.water) {
				var5 = true;
			}

			if(var5 || var1.getBlockMaterial(var2, var3, var4 + 1) == Material.water) {
				var5 = true;
			}

			if(var5 || var1.getBlockMaterial(var2 - 1, var3, var4) == Material.water) {
				var5 = true;
			}

			if(var5 || var1.getBlockMaterial(var2 + 1, var3, var4) == Material.water) {
				var5 = true;
			}

			if(var5 || var1.getBlockMaterial(var2, var3 + 1, var4) == Material.water) {
				var5 = true;
			}

			if(var5) {
				int var6 = var1.getBlockMetadata(var2, var3, var4);
				if(var6 == 0) {
					var1.setBlockWithNotify(var2, var3, var4, Block.obsidian.blockID);
				} else if(var6 <= 4) {
					var1.setBlockWithNotify(var2, var3, var4, Block.cobblestone.blockID);
				}

				this.triggerLavaMixEffects(var1, var2, var3, var4);
			}
		}

	}

	protected void triggerLavaMixEffects(World var1, int var2, int var3, int var4) {
		var1.playSoundEffect((double)((float)var2 + 0.5F), (double)((float)var3 + 0.5F), (double)((float)var4 + 0.5F), "random.fizz", 0.5F, 2.6F + (var1.rand.nextFloat() - var1.rand.nextFloat()) * 0.8F);

		for(int var5 = 0; var5 < 8; ++var5) {
			var1.spawnParticle("largesmoke", (double)var2 + Math.random(), (double)var3 + 1.2D, (double)var4 + Math.random(), 0.0D, 0.0D, 0.0D);
		}

	}
}
