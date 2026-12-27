package net.minecraft.src;

import java.util.Random;

public class BlockDirt extends Block {
	protected BlockDirt(int var1, int var2) {
		super(var1, var2, Material.grass);
	}

	protected boolean isItemEfficient(ItemStack held) {
		return (held != null) && (held.itemID == Item.shovel.shiftedIndex
				|| held.itemID == Item.shovelDiamond.shiftedIndex);
	}

	public void attemptToLoosen(World world, int x, int y, int z) {
		int blockID = world.getBlockId(x, y, z);
		boolean canLoosen = blockID == Block.dirt.blockID || blockID == Block.grass.blockID;
		if (canLoosen) {
			world.setBlockWithNotify(x, y, z, Block.looseDirt.blockID);
		}
	}

	public void onBlockDestroyedByPlayer(World world, EntityPlayer player, int x, int y, int z, int metadata, int side) {
		ItemStack held = player.getCurrentEquippedItem();
		if (held != null && isItemEfficient(held)) return;

		attemptToLoosen(world, x+1, y, z);
		attemptToLoosen(world, x, y+1, z);
		attemptToLoosen(world, x, y, z+1);
		attemptToLoosen(world, x-1, y, z);
		attemptToLoosen(world, x, y-1, z);
		attemptToLoosen(world, x, y, z-1);
	}

	public int idDropped(int metadata, ItemStack itemStack, Random randomg) {
		return isItemEfficient(itemStack) ? Block.looseDirt.blockID : Item.dirtChunk.shiftedIndex;
	}

	@Override
	public int quantityDropped(ItemStack itemStack, Random random) {
		return isItemEfficient(itemStack) ? 1 : 6;
	}
}
