package net.minecraft.src;

public class BlockChiseledOre extends BlockOre {
	public BlockChiseledOre(int var1, int var2) {
		super(var1, var2);
	}

	public void onBlockDestroyedByPlayer(World world, EntityPlayer player, int x, int y, int z, int metadata, int side) {
		this.dropItems(world, x, y, z, this.idDropped(metadata, player.getCurrentEquippedItem(), world.rand), 1, side);
		world.setBlockAndMetadata(x, y, z, Block.weakStone.blockID, 3);
	}
}
