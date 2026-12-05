package net.minecraft.src;

import java.util.Random;

// Like WorldGenMinable, but replaces stone, deepslate and blackstone,
// placing the ore variant that matches the block it replaces.
public class WorldGenStrataOre extends WorldGenerator {
	private int[] oreIDs; // index = strength: {normal, deepslate, blackstone}
	private int numberOfBlocks;

	public WorldGenStrataOre(int[] oreIDs, int numberOfBlocks) {
		this.oreIDs = oreIDs;
		this.numberOfBlocks = numberOfBlocks;
	}

	private static int strengthOf(int blockID) {
		if(blockID == Block.stone.blockID) {
			return 0;
		}
		if(blockID == Block.deepslate.blockID) {
			return 1;
		}
		if(blockID == Block.blackstone.blockID) {
			return 2;
		}
		return -1;
	}

	public boolean generate(World world, Random random, int x, int y, int z) {
		float angle = random.nextFloat() * (float)Math.PI;
		double x1 = (double)((float)(x + 8) + MathHelper.sin(angle) * (float)this.numberOfBlocks / 8.0F);
		double x2 = (double)((float)(x + 8) - MathHelper.sin(angle) * (float)this.numberOfBlocks / 8.0F);
		double z1 = (double)((float)(z + 8) + MathHelper.cos(angle) * (float)this.numberOfBlocks / 8.0F);
		double z2 = (double)((float)(z + 8) - MathHelper.cos(angle) * (float)this.numberOfBlocks / 8.0F);
		double y1 = (double)(y + random.nextInt(3) + 2);
		double y2 = (double)(y + random.nextInt(3) + 2);

		for(int i = 0; i <= this.numberOfBlocks; ++i) {
			double cx = x1 + (x2 - x1) * (double)i / (double)this.numberOfBlocks;
			double cy = y1 + (y2 - y1) * (double)i / (double)this.numberOfBlocks;
			double cz = z1 + (z2 - z1) * (double)i / (double)this.numberOfBlocks;
			double spread = random.nextDouble() * (double)this.numberOfBlocks / 16.0D;
			double size = (double)(MathHelper.sin((float)i * (float)Math.PI / (float)this.numberOfBlocks) + 1.0F) * spread + 1.0D;
			int minX = MathHelper.floor_double(cx - size / 2.0D);
			int minY = MathHelper.floor_double(cy - size / 2.0D);
			int minZ = MathHelper.floor_double(cz - size / 2.0D);
			int maxX = MathHelper.floor_double(cx + size / 2.0D);
			int maxY = MathHelper.floor_double(cy + size / 2.0D);
			int maxZ = MathHelper.floor_double(cz + size / 2.0D);

			for(int bx = minX; bx <= maxX; ++bx) {
				double dx = ((double)bx + 0.5D - cx) / (size / 2.0D);
				if(dx * dx < 1.0D) {
					for(int by = minY; by <= maxY; ++by) {
						double dy = ((double)by + 0.5D - cy) / (size / 2.0D);
						if(dx * dx + dy * dy < 1.0D) {
							for(int bz = minZ; bz <= maxZ; ++bz) {
								double dz = ((double)bz + 0.5D - cz) / (size / 2.0D);
								if(dx * dx + dy * dy + dz * dz < 1.0D) {
									int strength = strengthOf(world.getBlockId(bx, by, bz));
									if(strength >= 0 && strength < this.oreIDs.length) {
										world.setBlock(bx, by, bz, this.oreIDs[strength]);
									}
								}
							}
						}
					}
				}
			}
		}

		return true;
	}
}
