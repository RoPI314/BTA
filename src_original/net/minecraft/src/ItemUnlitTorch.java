package net.minecraft.src;

public class ItemUnlitTorch extends ItemBlock {
	protected int blockID;

	public ItemUnlitTorch(int var1) {
		super(var1);
		this.maxStackSize = 1;
	}

	protected void attemptedPlace(ItemStack var1, World var2, int var3, int var4, int var5) {
		int var6 = var2.getBlockId(var3, var4, var5);
		Block var7 = Block.blocksList[var6];
		if(var6 == Block.lavaStill.blockID || var6 == Block.lavaMoving.blockID || var7 instanceof BlockFire) {
			var1.itemID = Block.torch.blockID;
		}

	}
}
