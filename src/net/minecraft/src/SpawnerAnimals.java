package net.minecraft.src;

import java.lang.reflect.Constructor;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class SpawnerAnimals {
	private int maxSpawns;
	private Class entityType;
	private Class[] entities;
	private Set eligibleChunksForSpawning = new HashSet();

	public SpawnerAnimals(int maxSpawns, Class entityType, Class[] entities) {
		this.maxSpawns = maxSpawns;
		this.entityType = entityType;
		this.entities = entities;
	}

	public void onUpdate(World world) {
		int var2 = world.countEntities(this.entityType);
		if(var2 < this.maxSpawns) {
			for(int var3 = 0; var3 < 3; ++var3) {
				this.performSpawning(world, 1, (IProgressUpdate)null);
			}
		}

	}

	protected ChunkPosition getRandomSpawningPointInChunk(World world, int cx, int cy) {
		int var4 = cx + world.rand.nextInt(16);
		int var5 = world.rand.nextInt(128);
		int var6 = cy + world.rand.nextInt(16);
		return new ChunkPosition(var4, var5, var6);
	}

	private int performSpawning(World world, int var2, IProgressUpdate var3) {
		this.eligibleChunksForSpawning.clear();

		int var4;
		int var7;
		int var9;
		int var10;
		for(var4 = 0; var4 < world.playerEntities.size(); ++var4) {
			EntityPlayer var5 = (EntityPlayer)world.playerEntities.get(var4);
			int var6 = MathHelper.floor_double(var5.posX / 16.0D);
			var7 = MathHelper.floor_double(var5.posZ / 16.0D);
			byte var8 = 4;

			for(var9 = -var8; var9 <= var8; ++var9) {
				for(var10 = -var8; var10 <= var8; ++var10) {
					this.eligibleChunksForSpawning.add(new ChunkCoordIntPair(var9 + var6, var10 + var7));
				}
			}
		}

		var4 = 0;
		Iterator var26 = this.eligibleChunksForSpawning.iterator();

		while(true) {
			ChunkCoordIntPair var27;
			do {
				if(!var26.hasNext()) {
					return var4;
				}

				var27 = (ChunkCoordIntPair)var26.next();
			} while(world.rand.nextInt(10) != 0);

			var7 = world.rand.nextInt(this.entities.length);
			ChunkPosition var28 = this.getRandomSpawningPointInChunk(world, var27.chunkXPos * 16, var27.chunkZPos * 16);
			var9 = var28.x;
			var10 = var28.y;
			int var11 = var28.z;
			if(world.isBlockNormalCube(var9, var10, var11)) {
				return 0;
			}

			if(world.getBlockMaterial(var9, var10, var11) != Material.air) {
				return 0;
			}

			for(int var12 = 0; var12 < 3; ++var12) {
				int var13 = var9;
				int var14 = var10;
				int var15 = var11;
				byte var16 = 6;

				for(int var17 = 0; var17 < 2; ++var17) {
					var13 += world.rand.nextInt(var16) - world.rand.nextInt(var16);
					var14 += world.rand.nextInt(1) - world.rand.nextInt(1);
					var15 += world.rand.nextInt(var16) - world.rand.nextInt(var16);
					if(world.isBlockNormalCube(var13, var14 - 1, var15) && !world.isBlockNormalCube(var13, var14, var15) && !world.getBlockMaterial(var13, var14, var15).getIsLiquid() && !world.isBlockNormalCube(var13, var14 + 1, var15)) {
						float var18 = (float)var13 + 0.5F;
						float var19 = (float)var14;
						float var20 = (float)var15 + 0.5F;
						if(world.getClosestPlayer((double)var18, (double)var19, (double)var20, 24.0D) == null) {
							float var21 = var18 - (float)world.spawnX;
							float var22 = var19 - (float)world.spawnY;
							float var23 = var20 - (float)world.spawnZ;
							float var24 = var21 * var21 + var22 * var22 + var23 * var23;
							if(var24 >= 576.0F) {
								EntityLiving spawnedEntity;
								try {
									Class<EntityLiving> aClass = this.entities[var7];
									Constructor<EntityLiving> constructor = aClass.getConstructor(new Class[]{World.class});
									spawnedEntity = constructor.newInstance(new Object[]{world});

									// zombies have a 50% chance of spawning as fast zombies during bloodmoons
									if (spawnedEntity instanceof EntityZombie) {
										if (world.isBloodmoon && world.rand.nextInt(2) == 0) {
											spawnedEntity = new EntityFastZombie(world);
										}
									}
								} catch (Exception var25) {
									var25.printStackTrace();
									return var4;
								}

								spawnedEntity.setLocationAndAngles((double)var18, (double)var19, (double)var20, world.rand.nextFloat() * 360.0F, 0.0F);
								if(spawnedEntity.getCanSpawnHere()) {
									++var4;
									world.spawnEntityInWorld(spawnedEntity);

									// spider jockeys have 10x spawn rate during bloodmoons
									int jockeyRarity = world.isBloodmoon ? 10 : 100;
									if(spawnedEntity instanceof EntitySpider && world.rand.nextInt(jockeyRarity) == 0) {
										EntitySkeleton var30 = new EntitySkeleton(world);
										var30.setLocationAndAngles((double)var18, (double)var19, (double)var20, spawnedEntity.rotationYaw, 0.0F);
										world.spawnEntityInWorld(var30);
										var30.mountEntity(spawnedEntity);
									}
								}
							}
						}
					}
				}
			}
		}
	}
}
