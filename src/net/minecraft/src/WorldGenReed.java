package net.minecraft.src;

import java.util.Random;

public class WorldGenReed extends WorldGenerator {
	public boolean generate(World world, Random random, int x, int y, int z) {
		for(int attempt = 0; attempt < 20; ++attempt) {
			int rx = x + random.nextInt(4) - random.nextInt(4);
            int rz = z + random.nextInt(4) - random.nextInt(4);
			if(world.getBlockId(rx, y, rz) == 0 && (world.getBlockMaterial(rx - 1, y - 1, rz) == Material.water || world.getBlockMaterial(rx + 1, y - 1, rz) == Material.water || world.getBlockMaterial(rx, y - 1, rz - 1) == Material.water || world.getBlockMaterial(rx, y - 1, rz + 1) == Material.water)) {
				int height = 2 + random.nextInt(random.nextInt(3) + 1);

				for(int h = 0; h < height; ++h) {
					if(Block.reed.canBlockStay(world, rx, y + h, rz)) {
						int blockID = h == 0 ? Block.reedRoots.blockID : Block.reed.blockID;
						world.setBlock(rx, y + h, rz, blockID);
					}
				}
			}
		}

		return true;
	}
}
