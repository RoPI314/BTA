package net.minecraft.src;

import java.util.Random;

public class WorldGenTrees extends WorldGenerator {
	public boolean generate(World var1, Random var2, int var3, int var4, int var5) {
		int var6 = var2.nextInt(3) + 4;
		boolean var7 = true;
		if(var4 >= 1 && var4 + var6 + 1 <= 128) {
			int var8;
			int var9;
			int var10;
			int var11;
			for(var8 = var4; var8 <= var4 + 1 + var6; ++var8) {
				byte var12 = 1;
				if(var8 == var4) {
					var12 = 0;
				}

				if(var8 >= var4 + 1 + var6 - 2) {
					var12 = 2;
				}

				for(var9 = var3 - var12; var9 <= var3 + var12 && var7; ++var9) {
					for(var10 = var5 - var12; var10 <= var5 + var12 && var7; ++var10) {
						if(var8 >= 0 && var8 < 128) {
							var11 = var1.getBlockId(var9, var8, var10);
							if(var11 != 0 && var11 != Block.leaves.blockID) {
								var7 = false;
							}
						} else {
							var7 = false;
						}
					}
				}
			}

			if(!var7) {
				return false;
			} else {
				var8 = var1.getBlockId(var3, var4 - 1, var5);
				if((var8 == Block.grass.blockID || var8 == Block.dirt.blockID) && var4 < 128 - var6 - 1) {
					var1.setBlock(var3, var4 - 1, var5, Block.dirt.blockID);

					int var16;
					for(var16 = var4 - 3 + var6; var16 <= var4 + var6; ++var16) {
						var9 = var16 - (var4 + var6);
						var10 = 1 - var9 / 2;

						for(var11 = var3 - var10; var11 <= var3 + var10; ++var11) {
							int var13 = var11 - var3;

							for(int var14 = var5 - var10; var14 <= var5 + var10; ++var14) {
								int var15 = var14 - var5;
								if((Math.abs(var13) != var10 || Math.abs(var15) != var10 || var2.nextInt(2) != 0 && var9 != 0) && !Block.opaqueCubeLookup[var1.getBlockId(var11, var16, var14)]) {
									var1.setBlock(var11, var16, var14, Block.leaves.blockID);
								}
							}
						}
					}

					for(var16 = 0; var16 < var6; ++var16) {
						var9 = var1.getBlockId(var3, var4 + var16, var5);
						if(var9 == 0 || var9 == Block.leaves.blockID) {
							if(var16 == 0) {
								var1.setBlock(var3, var4 + var16, var5, Block.stump.blockID);
							} else {
								var1.setBlock(var3, var4 + var16, var5, Block.wood.blockID);
							}
						}
					}

					return true;
				} else {
					return false;
				}
			}
		} else {
			return false;
		}
	}
}
