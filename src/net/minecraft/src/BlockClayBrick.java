package net.minecraft.src;

import java.util.Random;

public class BlockClayBrick extends Block {
	private boolean dried;
	public int dryingTime = 15; // max 15!

	protected BlockClayBrick(int var1, int var2, boolean dried) {
		super(var1, var2, Material.clay);
		this.dried = dried;
		float var4 = 6.0F / 16.0F;
		float var5 = 0.25F;
		float var6 = 12.0F / 16.0F;
		this.setBlockBounds((float)(0.5D - (double)(var4 / 2.0F)), 0.0F, (float)(0.5D - (double)(var6 / 2.0F)), (float)(0.5D + (double)(var4 / 2.0F)), var5, (float)(0.5D + (double)(var6 / 2.0F)));
		this.setTickOnLoad(true);
	}

	private void checkDried(World world, int x, int y, int z) {
		int var5 = world.getBlockMetadata(x, y, z);
		if(var5 >= this.dryingTime) {
			world.setBlockAndMetadataWithNotify(x, y, z, Block.driedBrick.blockID, 0);
			world.scheduleBlockUpdate(x, y, z, this.blockID);
		} else {
			world.setBlockMetadataWithNotify(x, y, z, var5);
		}

	}

	private void handleDrying(World world, int x, int y, int z, Random random) {
		if(random.nextInt(10) == 0) {
			int var6 = world.getBlockMetadata(x, y, z);
			if(var6 < 15) {
				++var6;
				world.setBlockMetadataWithNotify(x, y, z, var6);
				world.markBlockNeedsUpdate(x, y, z); // redraw the crack overlay
				this.checkDried(world, x, y, z);
			}

			world.spawnParticle("steam", (double)x + 0.5D, (double)y + this.maxY, (double)z + 0.5D, 0.0D, 0.0D, 0.0D);
		}
	}

	public int getOverlayTexture(IBlockAccess blockAccess, int x, int y, int z) {
		int metadata = blockAccess.getBlockMetadata(x, y, z);
		if(this.dried || metadata <= 0) {
			return -1;
		}

		return 240 + Math.min(9, metadata * 10 / this.dryingTime);
	}

	public int getBlockTextureFromSide(int side) {
		return this.dried ? 107 : 72;
	}

	public void updateTick(World world, int x, int y, int z, Random random) {
		this.checkBlockCoordValid(world, x, y, z);
		this.checkDried(world, x, y, z);
		if(!this.dried) {
			int var6 = world.getBlockLightValue(x, y, z);
			if(var6 < 6) {
				return;
			}

			this.handleDrying(world, x, y, z, random);
		}

	}

	public boolean canPlaceBlockAt(World world, int x, int y, int z) {
		int below = world.getBlockId(x, y - 1, z);
		Block block = Block.blocksList[below];
		boolean ok = block != null && block.isOpaqueCube();
		return ok;
	}

	public void onNeighborBlockChange(World world, int x, int y, int z, int blockID) {
		this.checkBlockCoordValid(world, x, y, z);
		this.checkDried(world, x, y, z);
	}

	public void onEntityWalking(World var1, int var2, int var3, int var4, Entity var5) {
		this.breakBrick(var1, var2, var3, var4);
	}

	public void onBlockAdded(World world, int x, int y, int z) {
		this.checkBlockCoordValid(world, x, y, z);
		this.checkDried(world, x, y, z);
	}

	protected final void breakBrick(World var1, int var2, int var3, int var4) {
		this.dropBlockAsItem(var1, (ItemStack)null, var2, var3, var4, var1.getBlockMetadata(var2, var3, var4));
		var1.playSoundEffect((double)var2 + 0.5D, (double)var3, (double)var4 + 0.5D, this.stepSound.getStepSound(), (this.stepSound.getVolume() + 1.0F) / 2.0F, this.stepSound.getPitch() * 0.8F);
		var1.setBlockWithNotify(var2, var3, var4, 0);
	}

	protected final void checkBlockCoordValid(World var1, int var2, int var3, int var4) {
		if(!this.canBlockStay(var1, var2, var3, var4)) {
			this.breakBrick(var1, var2, var3, var4);
		}

	}

	public boolean canBlockStay(World var1, int var2, int var3, int var4) {
		return this.canPlaceBlockAt(var1, var2, var3, var4);
	}

	public boolean isOpaqueCube() {
		return false;
	}

	public int idDropped(int metadata, ItemStack itemStack, Random randomg) {
		return this.dried ? Item.brick.shiftedIndex : Item.clay.shiftedIndex;
	}

	public boolean renderAsNormalBlock() {
		return false;
	}

	public int getRenderType() { return 100; }
}
