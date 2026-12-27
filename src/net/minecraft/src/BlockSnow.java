package net.minecraft.src;

import java.util.Random;

public class BlockSnow extends Block {
	protected BlockSnow(int var1, int var2) {
		super(var1, var2, Material.snow);
		this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 2.0F / 16.0F, 1.0F);
		this.setTickOnLoad(true);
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

	public boolean canPlaceBlockAt(World var1, int var2, int var3, int var4) {
		int var5 = var1.getBlockId(var2, var3 - 1, var4);
		return var5 != 0 && Block.blocksList[var5].isOpaqueCube() ? var1.getBlockMaterial(var2, var3 - 1, var4).getIsSolid() : false;
	}

	public void onNeighborBlockChange(World world, int x, int y, int z, int blockID) {
		this.canSnowStay(world, x, y, z);
	}

	private boolean canSnowStay(World var1, int var2, int var3, int var4) {
		if(!this.canPlaceBlockAt(var1, var2, var3, var4)) {
			var1.setBlockWithNotify(var2, var3, var4, 0);
			return false;
		} else {
			return true;
		}
	}

	public void harvestBlock(World world, ItemStack itemStack, int x, int y, int z, int var6, int side) {
		this.dropItem(world, x, y, z, Item.snowball.shiftedIndex, side);
		world.setBlockWithNotify(x, y, z, 0);
	}

	public int idDropped(int metadata, ItemStack itemStack, Random randomg) {
		return Item.snowball.shiftedIndex;
	}

	public int quantityDropped(Random random) {
		return 1;
	}

	public void updateTick(World world, int x, int y, int z, Random random) {
		if(world.getSavedLightValue(EnumSkyBlock.Block, x, y, z) > 11) {
			this.dropBlockAsItem(world, (ItemStack)null, x, y, z, world.getBlockMetadata(x, y, z));
			world.setBlockWithNotify(x, y, z, 0);
		}

	}

	public boolean shouldSideBeRendered(IBlockAccess blockAccess, int x, int y, int z, int side) {
		Material var6 = blockAccess.getBlockMaterial(x, y, z);
		return side == 1 ? true : (var6 == this.material ? false : super.shouldSideBeRendered(blockAccess, x, y, z, side));
	}
}
