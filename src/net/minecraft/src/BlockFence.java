package net.minecraft.src;

import java.util.ArrayList;

public class BlockFence extends Block {
	public BlockFence(int var1, int var2) {
		super(var1, var2, Material.wood);
	}

	public void getCollidingBoundingBoxes(World world, int x, int y, int z, AxisAlignedBB AABB, ArrayList list) {
		list.add(AxisAlignedBB.getBoundingBoxFromPool((double) x, (double) y, (double) z, (double)(x + 1), (double) y + 1.5D, (double)(z + 1)));
	}

	public boolean canPlaceBlockAt(World var1, int var2, int var3, int var4) {
		return var1.getBlockId(var2, var3 - 1, var4) == this.blockID ? false : (!var1.getBlockMaterial(var2, var3 - 1, var4).isSolid() ? false : super.canPlaceBlockAt(var1, var2, var3, var4));
	}

	public boolean isOpaqueCube() {
		return false;
	}

	public boolean renderAsNormalBlock() {
		return false;
	}

	public int getRenderType() {
		return 11;
	}
}
