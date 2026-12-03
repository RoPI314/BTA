package net.minecraft.src;

import java.util.Random;

public class BlockOre extends Block {
	public BlockOre(int var1, int var2) {
		super(var1, var2, Material.rock);
	}

	public void onBlockDestroyedByPlayer(World world, EntityPlayer player, int x, int y, int z, int metadata) {
		this.harvestBlock(world, player.getCurrentEquippedItem(), x, y, z, metadata);
	}

	public void onBlockDestroyedByExplosion(World var1, int var2, int var3, int var4, int var5) {
		int var6 = 2 + var1.rand.nextInt(3);
		this.dropItems(var1, var2, var3, var4, Item.looseStone.shiftedIndex, var6);
		this.dropItems(var1, var2, var3, var4, this.idDropped(var5, (ItemStack)null, var1.rand), 1);
	}

	public int idDropped(int var1, ItemStack itemStack, Random random) {
		boolean isCoal = this.blockID == Block.oreCoal.blockID;
		boolean isIron = this.blockID == Block.oreIron.blockID;
		boolean isDiamond = this.blockID == Block.oreDiamond.blockID;

		boolean pickaxe = (itemStack != null) && (itemStack.getItem() instanceof ItemPickaxe);

		int droppedID = 0;
		if (isCoal) {
			droppedID = Item.coalDust.shiftedIndex;
			if (pickaxe) {
				droppedID = Item.coal.shiftedIndex;
			}
		} else if (isIron) {
			droppedID = Item.ironDust.shiftedIndex;
			if (pickaxe) {
				droppedID = Item.ironChunk.shiftedIndex;
			}
		} else if (isDiamond) {
			droppedID = Item.diamond.shiftedIndex;
		}

		return droppedID;
	}

	public int quantityDropped(Random var1) {
		return 0;
	}
}
