package net.minecraft.src;

import java.util.ArrayList;
import java.util.Random;

public class BlockStairs extends Block {
	private Block modelBlock;

	protected BlockStairs(int var1, Block var2) {
		super(var1, var2.blockIndexInTexture, var2.material);
		this.modelBlock = var2;
		this.setHardness(var2.hardness);
		this.setResistance(var2.resistance / 3.0F);
		this.setStepSound(var2.stepSound);
	}

	public boolean isOpaqueCube() {
		return false;
	}

	public boolean renderAsNormalBlock() {
		return false;
	}

	public int getRenderType() {
		return 10;
	}

	public boolean shouldSideBeRendered(IBlockAccess blockAccess, int x, int y, int z, int side) {
		return super.shouldSideBeRendered(blockAccess, x, y, z, side);
	}

	public void getCollidingBoundingBoxes(World world, int x, int y, int z, AxisAlignedBB AABB, ArrayList list) {
		int var7 = world.getBlockMetadata(x, y, z);
		if(var7 == 0) {
			this.setBlockBounds(0.0F, 0.0F, 0.0F, 0.5F, 0.5F, 1.0F);
			super.getCollidingBoundingBoxes(world, x, y, z, AABB, list);
			this.setBlockBounds(0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
			super.getCollidingBoundingBoxes(world, x, y, z, AABB, list);
		} else if(var7 == 1) {
			this.setBlockBounds(0.0F, 0.0F, 0.0F, 0.5F, 1.0F, 1.0F);
			super.getCollidingBoundingBoxes(world, x, y, z, AABB, list);
			this.setBlockBounds(0.5F, 0.0F, 0.0F, 1.0F, 0.5F, 1.0F);
			super.getCollidingBoundingBoxes(world, x, y, z, AABB, list);
		} else if(var7 == 2) {
			this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 0.5F, 0.5F);
			super.getCollidingBoundingBoxes(world, x, y, z, AABB, list);
			this.setBlockBounds(0.0F, 0.0F, 0.5F, 1.0F, 1.0F, 1.0F);
			super.getCollidingBoundingBoxes(world, x, y, z, AABB, list);
		} else if(var7 == 3) {
			this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.5F);
			super.getCollidingBoundingBoxes(world, x, y, z, AABB, list);
			this.setBlockBounds(0.0F, 0.0F, 0.5F, 1.0F, 0.5F, 1.0F);
			super.getCollidingBoundingBoxes(world, x, y, z, AABB, list);
		}

		this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
	}

	public void onNeighborBlockChange(World world, int x, int y, int z, int blockID) {
		if(!world.multiplayerWorld) {
			if(world.getBlockMaterial(x, y + 1, z).isSolid()) {
				world.setBlockWithNotify(x, y, z, this.modelBlock.blockID);
			} else {
				this.updateState(world, x, y, z);
				this.updateState(world, x + 1, y - 1, z);
				this.updateState(world, x - 1, y - 1, z);
				this.updateState(world, x, y - 1, z - 1);
				this.updateState(world, x, y - 1, z + 1);
				this.updateState(world, x + 1, y + 1, z);
				this.updateState(world, x - 1, y + 1, z);
				this.updateState(world, x, y + 1, z - 1);
				this.updateState(world, x, y + 1, z + 1);
			}

			this.modelBlock.onNeighborBlockChange(world, x, y, z, blockID);
		}

	}

	private void updateState(World var1, int var2, int var3, int var4) {
		if(this.isBlockStair(var1, var2, var3, var4)) {
			byte var5 = -1;
			if(this.isBlockStair(var1, var2 + 1, var3 + 1, var4)) {
				var5 = 0;
			}

			if(this.isBlockStair(var1, var2 - 1, var3 + 1, var4)) {
				var5 = 1;
			}

			if(this.isBlockStair(var1, var2, var3 + 1, var4 + 1)) {
				var5 = 2;
			}

			if(this.isBlockStair(var1, var2, var3 + 1, var4 - 1)) {
				var5 = 3;
			}

			if(var5 < 0) {
				if(this.isBlockSolid(var1, var2 + 1, var3, var4) && !this.isBlockSolid(var1, var2 - 1, var3, var4)) {
					var5 = 0;
				}

				if(this.isBlockSolid(var1, var2 - 1, var3, var4) && !this.isBlockSolid(var1, var2 + 1, var3, var4)) {
					var5 = 1;
				}

				if(this.isBlockSolid(var1, var2, var3, var4 + 1) && !this.isBlockSolid(var1, var2, var3, var4 - 1)) {
					var5 = 2;
				}

				if(this.isBlockSolid(var1, var2, var3, var4 - 1) && !this.isBlockSolid(var1, var2, var3, var4 + 1)) {
					var5 = 3;
				}
			}

			if(var5 < 0) {
				if(this.isBlockStair(var1, var2 - 1, var3 - 1, var4)) {
					var5 = 0;
				}

				if(this.isBlockStair(var1, var2 + 1, var3 - 1, var4)) {
					var5 = 1;
				}

				if(this.isBlockStair(var1, var2, var3 - 1, var4 - 1)) {
					var5 = 2;
				}

				if(this.isBlockStair(var1, var2, var3 - 1, var4 + 1)) {
					var5 = 3;
				}
			}

			if(var5 >= 0) {
				var1.setBlockMetadataWithNotify(var2, var3, var4, var5);
			}
		}

	}

	private boolean isBlockSolid(World var1, int var2, int var3, int var4) {
		return var1.getBlockMaterial(var2, var3, var4).isSolid();
	}

	private boolean isBlockStair(World var1, int var2, int var3, int var4) {
		int var5 = var1.getBlockId(var2, var3, var4);
		return var5 == 0 ? false : Block.blocksList[var5].getRenderType() == 10;
	}

	public void randomDisplayTick(World world, int x, int y, int z, Random random) {
		this.modelBlock.randomDisplayTick(world, x, y, z, random);
	}

	public void onBlockClicked(World var1, int var2, int var3, int var4, EntityPlayer var5) {
		this.modelBlock.onBlockClicked(var1, var2, var3, var4, var5);
	}

	public void onBlockDestroyedByPlayer(World world, EntityPlayer player, int x, int y, int z, int metadata, int side) {
		this.modelBlock.onBlockDestroyedByPlayer(world, player, x, y, z, metadata, side);
	}

	public float getBlockBrightness(IBlockAccess blockAccess, int x, int y, int z) {
		return this.modelBlock.getBlockBrightness(blockAccess, x, y, z);
	}

	public float getExplosionResistance(Entity var1) {
		return this.modelBlock.getExplosionResistance(var1);
	}

	public int getRenderBlockPass() {
		return this.modelBlock.getRenderBlockPass();
	}

	public int idDropped(int metadata, ItemStack itemStack, Random randomg) {
		return this.modelBlock.idDropped(metadata, itemStack, randomg);
	}

	public int quantityDropped(Random random) {
		return this.modelBlock.quantityDropped(random);
	}

	public int getBlockTextureFromSideAndMetadata(int side, int metadata) {
		return this.modelBlock.getBlockTextureFromSideAndMetadata(side, metadata);
	}

	public int getBlockTextureFromSide(int side) {
		return this.modelBlock.getBlockTextureFromSide(side);
	}

	public int getBlockTexture(IBlockAccess blockAccess, int x, int y, int z, int side) {
		return this.modelBlock.getBlockTexture(blockAccess, x, y, z, side);
	}

	public int tickRate() {
		return this.modelBlock.tickRate();
	}

	public AxisAlignedBB getSelectedBoundingBoxFromPool(World world, int x, int y, int z) {
		return this.modelBlock.getSelectedBoundingBoxFromPool(world, x, y, z);
	}

	public void velocityToAddToEntity(World var1, int var2, int var3, int var4, Entity var5, Vec3D var6) {
		this.modelBlock.velocityToAddToEntity(var1, var2, var3, var4, var5, var6);
	}

	public boolean isCollidable() {
		return this.modelBlock.isCollidable();
	}

	public boolean canCollideCheck(int var1, boolean var2) {
		return this.modelBlock.canCollideCheck(var1, var2);
	}

	public boolean canPlaceBlockAt(World var1, int var2, int var3, int var4) {
		return this.modelBlock.canPlaceBlockAt(var1, var2, var3, var4);
	}

	public void onBlockAdded(World world, int x, int y, int z) {
		this.onNeighborBlockChange(world, x, y, z, 0);
		this.modelBlock.onBlockAdded(world, x, y, z);
	}

	public void onBlockRemoval(World world, int x, int y, int z) {
		this.modelBlock.onBlockRemoval(world, x, y, z);
	}

	public void dropBlockAsItemWithChance(World world, ItemStack itemStack, int x, int y, int z, int metadata, float chance, int side) {
		this.modelBlock.dropBlockAsItemWithChance(world, itemStack, x, y, z, metadata, chance, side);
	}

	public void dropBlockAsItem(World world, ItemStack itemStack, int x, int y, int z, int metadata, int side) {
		this.modelBlock.dropBlockAsItem(world, itemStack, x, y, z, metadata, side);
	}

	public void onEntityWalking(World var1, int var2, int var3, int var4, Entity var5) {
		this.modelBlock.onEntityWalking(var1, var2, var3, var4, var5);
	}

	public void updateTick(World world, int x, int y, int z, Random random) {
		this.modelBlock.updateTick(world, x, y, z, random);
	}

	public boolean blockActivated(World var1, int var2, int var3, int var4, EntityPlayer var5) {
		return this.modelBlock.blockActivated(var1, var2, var3, var4, var5);
	}

	public void onBlockDestroyedByExplosion(World world, int x, int y, int z, int metadata) {
		this.modelBlock.onBlockDestroyedByExplosion(world, x, y, z, world.getBlockMetadata(x, y, z));
	}
}
