package net.minecraft.src;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class Explosion {
	private static String deathMessage = "%s blew up";

	public void doExplosion(World var1, Entity var2, double var3, double var5, double var7, float var9) {
		var1.playSoundEffect(var3, var5, var7, "random.explode", 4.0F, (1.0F + (var1.rand.nextFloat() - var1.rand.nextFloat()) * 0.2F) * 0.7F);
		HashSet var10 = new HashSet();
		float var11 = var9;
		byte var12 = 16;

		int var13;
		int var14;
		int var15;
		double var16;
		double var18;
		double var20;
		int var33;
		int var34;
		for(var13 = 0; var13 < var12; ++var13) {
			for(var14 = 0; var14 < var12; ++var14) {
				for(var15 = 0; var15 < var12; ++var15) {
					if(var13 == 0 || var13 == var12 - 1 || var14 == 0 || var14 == var12 - 1 || var15 == 0 || var15 == var12 - 1) {
						double var22 = (double)((float)var13 / ((float)var12 - 1.0F) * 2.0F - 1.0F);
						double var24 = (double)((float)var14 / ((float)var12 - 1.0F) * 2.0F - 1.0F);
						double var26 = (double)((float)var15 / ((float)var12 - 1.0F) * 2.0F - 1.0F);
						double var28 = Math.sqrt(var22 * var22 + var24 * var24 + var26 * var26);
						var22 /= var28;
						var24 /= var28;
						var26 /= var28;
						float var30 = var9 * (0.7F + var1.rand.nextFloat() * 0.6F);
						var16 = var3;
						var18 = var5;
						var20 = var7;

						for(float var31 = 0.3F; var30 > 0.0F; var30 -= var31 * (12.0F / 16.0F)) {
							int var32 = MathHelper.floor_double(var16);
							var33 = MathHelper.floor_double(var18);
							var34 = MathHelper.floor_double(var20);
							int var35 = var1.getBlockId(var32, var33, var34);
							if(var35 > 0) {
								var30 -= (Block.blocksList[var35].getExplosionResistance(var2) + 0.3F) * var31;
							}

							if(var30 > 0.0F) {
								var10.add(new ChunkPosition(var32, var33, var34));
							}

							var16 += var22 * (double)var31;
							var18 += var24 * (double)var31;
							var20 += var26 * (double)var31;
						}
					}
				}
			}
		}

		var9 *= 2.0F;
		var13 = MathHelper.floor_double(var3 - (double)var9 - 1.0D);
		var14 = MathHelper.floor_double(var3 + (double)var9 + 1.0D);
		var15 = MathHelper.floor_double(var5 - (double)var9 - 1.0D);
		int var49 = MathHelper.floor_double(var5 + (double)var9 + 1.0D);
		int var23 = MathHelper.floor_double(var7 - (double)var9 - 1.0D);
		int var50 = MathHelper.floor_double(var7 + (double)var9 + 1.0D);
		List var25 = var1.getEntitiesWithinAABBExcludingEntity(var2, AxisAlignedBB.getBoundingBoxFromPool((double)var13, (double)var15, (double)var23, (double)var14, (double)var49, (double)var50));
		Vec3D var51 = Vec3D.createVector(var3, var5, var7);

		double var27;
		double var29;
		double var52;
		for(var33 = 0; var33 < var25.size(); ++var33) {
			Entity var54 = (Entity)var25.get(var33);
			double var55 = var54.getDistance(var3, var5, var7) / (double)var9;
			if(var55 <= 1.0D) {
				var16 = var54.posX - var3;
				var18 = var54.posY - var5;
				var20 = var54.posZ - var7;
				var27 = (double)MathHelper.sqrt_double(var16 * var16 + var18 * var18 + var20 * var20);
				var16 /= var27;
				var18 /= var27;
				var20 /= var27;
				var29 = (double)var1.getBlockDensity(var51, var54.boundingBox);
				var52 = (1.0D - var55) * var29;
				var54.attackEntityFrom(var2, (int)((var52 * var52 + var52) / 2.0D * 8.0D * (double)var9 + 1.0D), deathMessage);
				var54.motionX += var16 * var52;
				var54.motionY += var18 * var52;
				var54.motionZ += var20 * var52;
			}
		}

		var9 = var11;
		ArrayList var53 = new ArrayList();
		var53.addAll(var10);

		for(var34 = var53.size() - 1; var34 >= 0; --var34) {
			ChunkPosition var56 = (ChunkPosition)var53.get(var34);
			int var36 = var56.x;
			int var37 = var56.y;
			int var38 = var56.z;
			int var39 = var1.getBlockId(var36, var37, var38);

			int var40;
			for(var40 = 0; var40 < 1; ++var40) {
				var20 = (double)((float)var36 + var1.rand.nextFloat());
				var27 = (double)((float)var37 + var1.rand.nextFloat());
				var29 = (double)((float)var38 + var1.rand.nextFloat());
				var52 = var20 - var3;
				double var41 = var27 - var5;
				double var43 = var29 - var7;
				double var45 = (double)MathHelper.sqrt_double(var52 * var52 + var41 * var41 + var43 * var43);
				var52 /= var45;
				var41 /= var45;
				var43 /= var45;
				double var47 = 0.5D / (var45 / (double)var9 + 0.1D);
				var47 *= (double)(var1.rand.nextFloat() * var1.rand.nextFloat() + 0.3F);
				var52 *= var47;
				var41 *= var47;
				var43 *= var47;
				var1.spawnParticle("explode", (var20 + var3 * 1.0D) / 2.0D, (var27 + var5 * 1.0D) / 2.0D, (var29 + var7 * 1.0D) / 2.0D, var52, var41, var43);
				var1.spawnParticle("smoke", var20, var27, var29, var52, var41, var43);
			}

			if(var39 > 0) {
				var40 = var1.getBlockMetadata(var36, var37, var38);
				Block.blocksList[var39].dropBlockFromExplosion(var1, var36, var37, var38, var40);
				var1.setBlockWithNotify(var36, var37, var38, 0);
				Block.blocksList[var39].onBlockDestroyedByExplosion(var1, var36, var37, var38, var40);
			}
		}

	}
}
