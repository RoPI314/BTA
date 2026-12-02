package net.minecraft.src;

import java.util.Random;

public class BlockClayBrick extends Block {
	private boolean dried;
	public int dryingTime = 15;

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
		if(random.nextInt(9) <= 0) {
			int var6 = world.getBlockMetadata(x, y, z);
			if(var6 < 15) {
				++var6;
				world.setBlockMetadataWithNotify(x, y, z, var6);
				this.checkDried(world, x, y, z);
			}

			world.spawnParticle("steam", (double)x + 0.5D, (double)y + this.maxY, (double)z + 0.5D, 0.0D, 0.0D, 0.0D);
		}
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
		int var5 = world.getBlockId(x, y - 1, z);
		Block var6 = Block.blocksList[var5];
		return var6 instanceof BlockDirt || var6 instanceof BlockGrass || var6 instanceof BlockSand || var6 instanceof BlockClay || var6 instanceof BlockStone || var6 instanceof BlockOre || var6 instanceof BlockOreBlock || var6 instanceof BlockBookshelf || var6 instanceof BlockStump || var6 instanceof BlockGlass || var6 == Block.cobblestone || var6 == Block.cobblestoneMossy || var6 == Block.wood || var6 == Block.planks || var6 == Block.cloth;
	}

	public void onNeighborBlockChange(World var1, int var2, int var3, int var4, int var5) {
		this.checkBlockCoordValid(var1, var2, var3, var4);
		this.checkDried(var1, var2, var3, var4);
	}

	public void onEntityWalking(World var1, int var2, int var3, int var4, Entity var5) {
		this.breakBrick(var1, var2, var3, var4);
	}

	public void onBlockAdded(World var1, int var2, int var3, int var4) {
		this.checkBlockCoordValid(var1, var2, var3, var4);
		this.checkDried(var1, var2, var3, var4);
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

	public int idDropped(int var1, ItemStack var2, Random var3) {
		return this.dried ? Item.brick.shiftedIndex : Item.clay.shiftedIndex;
	}

	public boolean renderAsNormalBlock() {
		return false;
	}
}
