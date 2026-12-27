package net.minecraft.src;

import java.util.Random;

public class BlockLog extends Block {
	protected BlockLog(int var1, int var2) {
		super(var1, var2, Material.wood);
		this.blockIndexInTexture = var2;
	}

	@Override
	public int quantityDropped(ItemStack itemStack, Random random) {
		return 1;
	}

	@Override
	public int idDropped(int metadata, ItemStack itemStack, Random randomg) {
		boolean isAxe = itemStack != null && (itemStack.getItem() instanceof ItemAxe);

		return isAxe ? Block.wood.blockID : Item.bark.shiftedIndex;
	}

	@Override
	public void dropBlockFromExplosion(World world, int x, int y, int z, int metadata) {
	}

	@Override
	public int idDroppedByExplosion(int metadata, Random random) {
		return Item.sawdust.shiftedIndex;
	}

	@Override
	public int quantityDroppedByExplosion(int metadata, Random random) {
		return 2 + random.nextInt(3);
	}

	public void onBlockDestroyedByPlayer(World world, EntityPlayer player, int x, int y, int z, int metadata, int side) {
		ItemStack itemStack = player.getCurrentEquippedItem();
		boolean isAxe = itemStack != null && (itemStack.getItem() instanceof ItemAxe);

		if(!isAxe) {
			world.setBlockAndMetadata(x, y, z, Block.strippedLog.blockID, 0);
		}
	}

	public int getBlockTextureFromSide(int side) {
		return side <= 1 ? 21 : 20;
	}
}
