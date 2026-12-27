package net.minecraft.src;

import java.util.Random;

public class BlockTNT extends Block {
	public BlockTNT(int var1, int var2) {
		super(var1, var2, Material.tnt);
	}

	public int getBlockTextureFromSide(int side) {
		return side == 0 ? this.blockIndexInTexture + 2 : (side == 1 ? this.blockIndexInTexture + 1 : this.blockIndexInTexture);
	}

	public void onNeighborBlockChange(World world, int x, int y, int z, int blockID) {
		if(blockID > 0 && Block.blocksList[blockID].canProvidePower() && world.isBlockIndirectlyGettingPowered(x, y, z)) {
			this.onBlockDestroyedByPlayer(world, (EntityPlayer)null, x, y, z, 0, -1);
			world.setBlockWithNotify(x, y, z, 0);
		}

	}

	public int quantityDropped(Random random) {
		return 0;
	}

	public void onBlockDestroyedByExplosion(World world, int x, int y, int z, int metadata) {
		EntityTNTPrimed var6 = new EntityTNTPrimed(world, (float) x + 0.5F, (float) y + 0.5F, (float) z + 0.5F);
		var6.fuse = world.rand.nextInt(var6.fuse / 4) + var6.fuse / 8;
		world.spawnEntityInWorld(var6);
	}

	public void onBlockDestroyedByPlayer(World world, EntityPlayer player, int x, int y, int z, int metadata, int side) {
		EntityTNTPrimed var7 = new EntityTNTPrimed(world, (float) x + 0.5F, (float) y + 0.5F, (float) z + 0.5F);
		world.spawnEntityInWorld(var7);
		world.playSoundAtEntity(var7, "random.fuse", 1.0F, 1.0F);
	}
}
