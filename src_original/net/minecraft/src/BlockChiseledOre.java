package net.minecraft.src;

public class BlockChiseledOre extends BlockOre {
	public BlockChiseledOre(int var1, int var2) {
		super(var1, var2);
	}

	public void onBlockDestroyedByPlayer(World var1, EntityPlayer var2, int var3, int var4, int var5, int var6) {
		this.dropItems(var1, var3, var4, var5, this.idDropped(var6, var2.getCurrentEquippedItem(), var1.rand), 1);
		var1.setBlock(var3, var4, var5, Block.weakStone4.blockID);
	}
}
