package net.minecraft.src;

public class BlockOreBlock extends Block {
	public BlockOreBlock(int var1, int var2) {
		super(var1, Material.iron);
		this.blockIndexInTexture = var2;
	}

	public int getBlockTextureFromSide(int side) {
		return side == 1 ? this.blockIndexInTexture - 16 : (side == 0 ? this.blockIndexInTexture + 16 : this.blockIndexInTexture);
	}
}
