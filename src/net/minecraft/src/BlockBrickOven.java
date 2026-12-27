package net.minecraft.src;

import java.util.Random;

public class BlockBrickOven extends BlockContainer {
	protected final boolean isActive;

	protected BlockBrickOven(int var1, boolean var2) {
		super(var1, Material.rock);
		this.isActive = var2;
		this.blockIndexInTexture = 108;
	}

	protected void breakOven(World var1, int var2, int var3, int var4, int side) {
		this.dropItems(var1, var2, var3, var4, Item.brick.shiftedIndex, 4 + var1.rand.nextInt(7), side);
		var1.playSoundEffect((double)var2 + 0.5D, (double)var3, (double)var4 + 0.5D, this.stepSound.getStepSound(), (this.stepSound.getVolume() + 1.0F) / 2.0F, this.stepSound.getPitch() * 0.8F);
		var1.setBlockWithNotify(var2, var3, var4, 0);
	}

	public void onBlockDestroyedByPlayer(World world, EntityPlayer player, int x, int y, int z, int metadata, int side) {
		this.breakOven(world, x, y, z, side);
	}

	public void onBlockDestroyedByExplosion(World world, int x, int y, int z, int metadata) {
		this.breakOven(world, x, y, z, -1);
	}

	protected final void checkBlockCoordValid(World var1, int var2, int var3, int var4) {
		if(!this.canBlockStay(var1, var2, var3, var4)) {
			this.breakOven(var1, var2, var3, var4, -1);
		}

	}

	public boolean canBlockStay(World var1, int var2, int var3, int var4) {
		return this.canPlaceBlockAt(var1, var2, var3, var4);
	}

	public boolean canPlaceBlockAt(World var1, int var2, int var3, int var4) {
		int var5 = var1.getBlockId(var2, var3 - 1, var4);
		Block var6 = Block.blocksList[var5];
		return var5 != 0 && !(var6 instanceof BlockFlower) && !(var6 instanceof BlockReed) && !(var6 instanceof BlockLeaves);
	}

	public void onBlockAdded(World world, int x, int y, int z) {
		super.onBlockAdded(world, x, y, z);
		this.setDefaultDirection(world, x, y, z);
		this.checkBlockCoordValid(world, x, y, z);
	}

	public void onNeighborBlockChange(World world, int x, int y, int z, int blockID) {
		this.checkBlockCoordValid(world, x, y, z);
	}

	private void setDefaultDirection(World var1, int var2, int var3, int var4) {
		int var5 = var1.getBlockId(var2, var3, var4 - 1);
		int var6 = var1.getBlockId(var2, var3, var4 + 1);
		int var7 = var1.getBlockId(var2 - 1, var3, var4);
		int var8 = var1.getBlockId(var2 + 1, var3, var4);
		byte var9 = 3;
		if(Block.opaqueCubeLookup[var5] && !Block.opaqueCubeLookup[var6]) {
			var9 = 3;
		}

		if(Block.opaqueCubeLookup[var6] && !Block.opaqueCubeLookup[var5]) {
			var9 = 2;
		}

		if(Block.opaqueCubeLookup[var7] && !Block.opaqueCubeLookup[var8]) {
			var9 = 5;
		}

		if(Block.opaqueCubeLookup[var8] && !Block.opaqueCubeLookup[var7]) {
			var9 = 4;
		}

		var1.setBlockMetadataWithNotify(var2, var3, var4, var9);
	}

	public int getBlockTexture(IBlockAccess blockAccess, int x, int y, int z, int side) {
		if(side == 1) {
			return 46;
		} else if(side == 0) {
			return Block.looseBrick.blockIndexInTexture;
		} else {
			int var6 = blockAccess.getBlockMetadata(x, y, z);
			return side != var6 ? this.blockIndexInTexture : (this.isActive ? 63 : 62);
		}
	}

	public void randomDisplayTick(World world, int x, int y, int z, Random random) {
		if(this.isActive) {
			int var6 = world.getBlockMetadata(x, y, z);
			float var7 = (float) x + 0.5F;
			float var8 = (float) y + 0.0F + random.nextFloat() * 6.0F / 16.0F;
			float var9 = (float) z + 0.5F;
			float var10 = 0.52F;
			float var11 = random.nextFloat() * 0.6F - 0.3F;
			if(var6 == 4) {
				world.spawnParticle("smoke", (double)(var7 - var10), (double)var8, (double)(var9 + var11), 0.0D, 0.0D, 0.0D);
				world.spawnParticle("flame", (double)(var7 - var10), (double)var8, (double)(var9 + var11), 0.0D, 0.0D, 0.0D);
			} else if(var6 == 5) {
				world.spawnParticle("smoke", (double)(var7 + var10), (double)var8, (double)(var9 + var11), 0.0D, 0.0D, 0.0D);
				world.spawnParticle("flame", (double)(var7 + var10), (double)var8, (double)(var9 + var11), 0.0D, 0.0D, 0.0D);
			} else if(var6 == 2) {
				world.spawnParticle("smoke", (double)(var7 + var11), (double)var8, (double)(var9 - var10), 0.0D, 0.0D, 0.0D);
				world.spawnParticle("flame", (double)(var7 + var11), (double)var8, (double)(var9 - var10), 0.0D, 0.0D, 0.0D);
			} else if(var6 == 3) {
				world.spawnParticle("smoke", (double)(var7 + var11), (double)var8, (double)(var9 + var10), 0.0D, 0.0D, 0.0D);
				world.spawnParticle("flame", (double)(var7 + var11), (double)var8, (double)(var9 + var10), 0.0D, 0.0D, 0.0D);
			}
		}

	}

	public int getBlockTextureFromSide(int side) {
		return side == 1 ? 46 : (side == 0 ? Block.looseBrick.blockIndexInTexture : (side == 3 ? 62 : this.blockIndexInTexture));
	}

	public boolean blockActivated(World var1, int var2, int var3, int var4, EntityPlayer var5) {
		TileEntityBrickOven var6 = (TileEntityBrickOven)var1.getBlockTileEntity(var2, var3, var4);
		var5.displayGUIBrickOven(var6);
		return true;
	}

	public static void updateFurnaceBlockState(boolean var0, World var1, int var2, int var3, int var4) {
		int var5 = var1.getBlockMetadata(var2, var3, var4);
		TileEntity var6 = var1.getBlockTileEntity(var2, var3, var4);
		if(var0) {
			var1.setBlockWithNotify(var2, var3, var4, Block.brickOvenActive.blockID);
		} else {
			var1.setBlockWithNotify(var2, var3, var4, Block.brickOvenIdle.blockID);
		}

		var1.setBlockMetadataWithNotify(var2, var3, var4, var5);
		var1.setBlockTileEntity(var2, var3, var4, var6);
	}

	protected TileEntity getBlockEntity() {
		return new TileEntityBrickOven();
	}

	public int idDropped(int metadata, ItemStack itemStack, Random randomg) {
		return Item.brick.shiftedIndex;
	}

	public int quantityDropped(Random random) {
		return 0;
	}
}
