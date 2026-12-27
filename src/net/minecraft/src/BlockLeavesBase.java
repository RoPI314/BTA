package net.minecraft.src;

public class BlockLeavesBase extends Block {
	protected boolean graphicsLevel;

	protected BlockLeavesBase(int var1, int var2, Material var3, boolean var4) {
		super(var1, var2, var3);
		this.graphicsLevel = var4;
	}

	public boolean isOpaqueCube() {
		return false;
	}

	public boolean shouldSideBeRendered(IBlockAccess blockAccess, int x, int y, int z, int side) {
		int var6 = blockAccess.getBlockId(x, y, z);
		return !this.graphicsLevel && var6 == this.blockID ? false : super.shouldSideBeRendered(blockAccess, x, y, z, side);
	}
}
