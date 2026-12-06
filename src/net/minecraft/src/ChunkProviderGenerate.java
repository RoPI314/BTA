package net.minecraft.src;

import java.util.Random;

public class ChunkProviderGenerate implements IChunkProvider {
	private Random rand;
	private NoiseGeneratorOctaves noiseGen1;
	private NoiseGeneratorOctaves noiseGen2;
	private NoiseGeneratorOctaves noiseGen3;
	private NoiseGeneratorOctaves noiseGen4;
	private NoiseGeneratorOctaves noiseGen5;
	public NoiseGeneratorOctaves noiseGen6;
	public NoiseGeneratorOctaves noiseGen7;
	public NoiseGeneratorOctaves mobSpawnerNoise;
	private World worldObj;
	private double[] noiseArray;
	private double[] sandNoise = new double[256];
	private double[] gravelNoise = new double[256];
	private double[] stoneNoise = new double[256];
	private MapGenBase caveGenerator = new MapGenCaves();
	double[] noise3;
	double[] noise1;
	double[] noise2;
	double[] noise6;
	double[] noise7;
	int[][] unused = new int[32][32];

	// Y levels where each layer starts (everything below is the deeper type)
	private static final int DEEPSLATE_LEVEL = 50;
	private static final int BLACKSTONE_LEVEL = 27;
	// the layer boundary is shifted by -JITTER - +JITTER blocks per block, like bedrock
	private static final int LAYER_JITTER = 3;


	public ChunkProviderGenerate(World world, long seed) {
		this.worldObj = world;
		this.rand = new Random(seed);
		this.noiseGen1 = new NoiseGeneratorOctaves(this.rand, 16);
		this.noiseGen2 = new NoiseGeneratorOctaves(this.rand, 16);
		this.noiseGen3 = new NoiseGeneratorOctaves(this.rand, 8);
		this.noiseGen4 = new NoiseGeneratorOctaves(this.rand, 4);
		this.noiseGen5 = new NoiseGeneratorOctaves(this.rand, 4);
		this.noiseGen6 = new NoiseGeneratorOctaves(this.rand, 10);
		this.noiseGen7 = new NoiseGeneratorOctaves(this.rand, 16);
		this.mobSpawnerNoise = new NoiseGeneratorOctaves(this.rand, 8);
	}

	public void generateTerrain(int chunkX, int chunkZ, byte[] blocks) {
		byte horizontalCells = 4;
		byte seaLevel = 64;
		int noiseSizeX = horizontalCells + 1;
		byte noiseSizeY = 17;
		int noiseSizeZ = horizontalCells + 1;
		this.noiseArray = this.initializeNoiseField(this.noiseArray, chunkX * horizontalCells, 0, chunkZ * horizontalCells, noiseSizeX, noiseSizeY, noiseSizeZ);

		for(int cellX = 0; cellX < horizontalCells; ++cellX) {
			for(int cellZ = 0; cellZ < horizontalCells; ++cellZ) {
				for(int cellY = 0; cellY < 16; ++cellY) {
					double yStep = 0.125D;
					double corner00 = this.noiseArray[((cellX + 0) * noiseSizeZ + cellZ + 0) * noiseSizeY + cellY + 0];
					double corner01 = this.noiseArray[((cellX + 0) * noiseSizeZ + cellZ + 1) * noiseSizeY + cellY + 0];
					double corner10 = this.noiseArray[((cellX + 1) * noiseSizeZ + cellZ + 0) * noiseSizeY + cellY + 0];
					double corner11 = this.noiseArray[((cellX + 1) * noiseSizeZ + cellZ + 1) * noiseSizeY + cellY + 0];
					double step00 = (this.noiseArray[((cellX + 0) * noiseSizeZ + cellZ + 0) * noiseSizeY + cellY + 1] - corner00) * yStep;
					double step01 = (this.noiseArray[((cellX + 0) * noiseSizeZ + cellZ + 1) * noiseSizeY + cellY + 1] - corner01) * yStep;
					double step10 = (this.noiseArray[((cellX + 1) * noiseSizeZ + cellZ + 0) * noiseSizeY + cellY + 1] - corner10) * yStep;
					double step11 = (this.noiseArray[((cellX + 1) * noiseSizeZ + cellZ + 1) * noiseSizeY + cellY + 1] - corner11) * yStep;

					for(int subY = 0; subY < 8; ++subY) {
						double xStep = 0.25D;
						double lineZ0 = corner00;
						double lineZ1 = corner01;
						double lineZ0Step = (corner10 - corner00) * xStep;
						double lineZ1Step = (corner11 - corner01) * xStep;

						for(int subX = 0; subX < 4; ++subX) {
							int index = subX + cellX * 4 << 11 | 0 + cellZ * 4 << 7 | cellY * 8 + subY;
							short columnHeight = 128;
							double zStep = 0.25D;
							double density = lineZ0;
							double densityStep = (lineZ1 - lineZ0) * zStep;

							for(int subZ = 0; subZ < 4; ++subZ) {
								int blockId = 0;
								if(cellY * 8 + subY < seaLevel) {
									if(this.worldObj.snowCovered && cellY * 8 + subY >= seaLevel - 1) {
										blockId = Block.ice.blockID;
									} else {
										blockId = Block.waterStill.blockID;
									}
								}

								if(density > 0.0D) {
									int height = cellY * 8 + subY;
									blockId = Block.stone.blockID;
								}

								blocks[index] = (byte)blockId;
								index += columnHeight;
								density += densityStep;
							}

							lineZ0 += lineZ0Step;
							lineZ1 += lineZ1Step;
						}

						corner00 += step00;
						corner01 += step01;
						corner10 += step10;
						corner11 += step11;
					}
				}
			}
		}

	}

	public void replaceStoneLayers(byte[] blocks) {
		for(int x = 0; x < 16; ++x) {
			for(int z = 0; z < 16; ++z) {
				for(int y = 0; y < 128; ++y) {
					int index = (x * 16 + z) * 128 + y;
					if((blocks[index] & 255) != Block.stone.blockID) {
						continue;
					}

					int shiftedY = y + this.rand.nextInt(LAYER_JITTER * 2 + 1) - LAYER_JITTER;
					if(shiftedY < BLACKSTONE_LEVEL) {
						blocks[index] = (byte)Block.blackstone.blockID;
					} else if(shiftedY < DEEPSLATE_LEVEL) {
						blocks[index] = (byte)Block.deepslate.blockID;
					}
				}
			}
		}
	}

	public void replaceSurfaceBlocks(int chunkX, int chunkZ, byte[] blocks) {
		byte seaLevel = 64;
		double noiseScale = 1.0D / 32.0D;
		this.sandNoise = this.noiseGen4.generateNoiseOctaves(this.sandNoise, (double)(chunkX * 16), (double)(chunkZ * 16), 0.0D, 16, 16, 1, noiseScale, noiseScale, 1.0D);
		this.gravelNoise = this.noiseGen4.generateNoiseOctaves(this.gravelNoise, (double)(chunkZ * 16), 109.0134D, (double)(chunkX * 16), 16, 1, 16, noiseScale, 1.0D, noiseScale);
		this.stoneNoise = this.noiseGen5.generateNoiseOctaves(this.stoneNoise, (double)(chunkX * 16), (double)(chunkZ * 16), 0.0D, 16, 16, 1, noiseScale * 2.0D, noiseScale * 2.0D, noiseScale * 2.0D);

		for(int x = 0; x < 16; ++x) {
			for(int z = 0; z < 16; ++z) {
				boolean hasSand = this.sandNoise[x + z * 16] + this.rand.nextDouble() * 0.2D > 0.0D;
				boolean hasGravel = this.gravelNoise[x + z * 16] + this.rand.nextDouble() * 0.2D > 3.0D;
				int fillerDepth = (int)(this.stoneNoise[x + z * 16] / 3.0D + 3.0D + this.rand.nextDouble() * 0.25D);
				int depthLeft = -1;
				byte topBlock = (byte)Block.grass.blockID;
				byte fillerBlock = (byte)Block.dirt.blockID;

				for(int y = 127; y >= 0; --y) {
					int index = (x * 16 + z) * 128 + y;
					if(y <= 0 + this.rand.nextInt(6) - 1) {
						blocks[index] = (byte)Block.bedrock.blockID;
					} else {
						byte currentBlock = blocks[index];
						if(currentBlock == 0) {
							depthLeft = -1;
						} else if(currentBlock == Block.stone.blockID) {
							if(depthLeft == -1) {
								if(fillerDepth <= 0) {
									topBlock = 0;
									fillerBlock = (byte)Block.stone.blockID;
								} else if(y >= seaLevel - 4 && y <= seaLevel + 1) {
									topBlock = (byte)Block.grass.blockID;
									fillerBlock = (byte)Block.dirt.blockID;
									if(hasGravel) {
										topBlock = 0;
									}

									if(hasGravel) {
										fillerBlock = (byte)Block.gravel.blockID;
									}

									if(hasSand) {
										topBlock = (byte)Block.sand.blockID;
									}

									if(hasSand) {
										fillerBlock = (byte)Block.sand.blockID;
									}
								}

								if(y < seaLevel && topBlock == 0) {
									topBlock = (byte)Block.waterStill.blockID;
								}

								depthLeft = fillerDepth;
								if(y >= seaLevel - 1) {
									blocks[index] = topBlock;
								} else {
									blocks[index] = fillerBlock;
								}
							} else if(depthLeft > 0) {
								--depthLeft;
								blocks[index] = fillerBlock;
							}
						}
					}
				}
			}
		}

	}

	public Chunk provideChunk(int cx, int cz) {
		this.rand.setSeed((long)cx * 341873128712L + (long)cz * 132897987541L);
		byte[] blocks = new byte[-Short.MIN_VALUE];
		Chunk chunk = new Chunk(this.worldObj, blocks, cx, cz);
		this.generateTerrain(cx, cz, blocks);
		this.replaceSurfaceBlocks(cx, cz, blocks);
		this.caveGenerator.generate(this, this.worldObj, cx, cz, blocks);
		this.replaceStoneLayers(blocks);
		chunk.generateSkylightMap();
		return chunk;
	}

	private double[] initializeNoiseField(double[] noiseField, int startX, int startY, int startZ, int sizeX, int sizeY, int sizeZ) {
		if(noiseField == null) {
			noiseField = new double[sizeX * sizeY * sizeZ];
		}

		double scaleXZ = 684.412D;
		double scaleY = 684.412D;
		this.noise6 = this.noiseGen6.generateNoiseOctaves(this.noise6, (double)startX, (double)startY, (double)startZ, sizeX, 1, sizeZ, 1.0D, 0.0D, 1.0D);
		this.noise7 = this.noiseGen7.generateNoiseOctaves(this.noise7, (double)startX, (double)startY, (double)startZ, sizeX, 1, sizeZ, 100.0D, 0.0D, 100.0D);
		this.noise3 = this.noiseGen3.generateNoiseOctaves(this.noise3, (double)startX, (double)startY, (double)startZ, sizeX, sizeY, sizeZ, scaleXZ / 80.0D, scaleY / 160.0D, scaleXZ / 80.0D);
		this.noise1 = this.noiseGen1.generateNoiseOctaves(this.noise1, (double)startX, (double)startY, (double)startZ, sizeX, sizeY, sizeZ, scaleXZ, scaleY, scaleXZ);
		this.noise2 = this.noiseGen2.generateNoiseOctaves(this.noise2, (double)startX, (double)startY, (double)startZ, sizeX, sizeY, sizeZ, scaleXZ, scaleY, scaleXZ);
		int index = 0;
		int columnIndex = 0;

		for(int ix = 0; ix < sizeX; ++ix) {
			for(int iz = 0; iz < sizeZ; ++iz) {
				double roughness = (this.noise6[columnIndex] + 256.0D) / 512.0D;
				if(roughness > 1.0D) {
					roughness = 1.0D;
				}

				double floorLevel = 0.0D;
				double heightOffset = this.noise7[columnIndex] / 8000.0D;
				if(heightOffset < 0.0D) {
					heightOffset = -heightOffset;
				}

				heightOffset = heightOffset * 3.0D - 3.0D;
				if(heightOffset < 0.0D) {
					heightOffset /= 2.0D;
					if(heightOffset < -1.0D) {
						heightOffset = -1.0D;
					}

					heightOffset /= 1.4D;
					heightOffset /= 2.0D;
					roughness = 0.0D;
				} else {
					if(heightOffset > 1.0D) {
						heightOffset = 1.0D;
					}

					heightOffset /= 6.0D;
				}

				roughness += 0.5D;
				heightOffset = heightOffset * (double)sizeY / 16.0D;
				double centerY = (double)sizeY / 2.0D + heightOffset * 4.0D;
				++columnIndex;

				for(int iy = 0; iy < sizeY; ++iy) {
					double density = 0.0D;
					double heightBias = ((double)iy - centerY) * 12.0D / roughness;
					if(heightBias < 0.0D) {
						heightBias *= 4.0D;
					}

					double lowNoise = this.noise1[index] / 512.0D;
					double highNoise = this.noise2[index] / 512.0D;
					double blend = (this.noise3[index] / 10.0D + 1.0D) / 2.0D;
					if(blend < 0.0D) {
						density = lowNoise;
					} else if(blend > 1.0D) {
						density = highNoise;
					} else {
						density = lowNoise + (highNoise - lowNoise) * blend;
					}

					density -= heightBias;
					double fade;
					if(iy > sizeY - 4) {
						fade = (double)((float)(iy - (sizeY - 4)) / 3.0F);
						density = density * (1.0D - fade) + -10.0D * fade;
					}

					if((double)iy < floorLevel) {
						fade = (floorLevel - (double)iy) / 4.0D;
						if(fade < 0.0D) {
							fade = 0.0D;
						}

						if(fade > 1.0D) {
							fade = 1.0D;
						}

						density = density * (1.0D - fade) + -10.0D * fade;
					}

					noiseField[index] = density;
					++index;
				}
			}
		}

		return noiseField;
	}

	public boolean chunkExists(int chunkX, int chunkZ) {
		return true;
	}

	public void populate(IChunkProvider chunkProvider, int chunkX, int chunkZ) {
		BlockSand.fallInstantly = true;
		int originX = chunkX * 16;
		int originZ = chunkZ * 16;
		this.rand.setSeed(this.worldObj.randomSeed);
		long seedMultX = this.rand.nextLong() / 2L * 2L + 1L;
		long seedMultZ = this.rand.nextLong() / 2L * 2L + 1L;
		this.rand.setSeed((long)chunkX * seedMultX + (long)chunkZ * seedMultZ ^ this.worldObj.randomSeed);
		double noiseScale = 0.25D;

		for(int i = 0; i < 8; ++i) {
			int x = originX + this.rand.nextInt(16) + 8;
			int y = this.rand.nextInt(128);
			int z = originZ + this.rand.nextInt(16) + 8;
			(new WorldGenDungeons()).generate(this.worldObj, this.rand, x, y, z);
		}

		for(int i = 0; i < 10; ++i) {
			int x = originX + this.rand.nextInt(16);
			int y = this.rand.nextInt(128);
			int z = originZ + this.rand.nextInt(16);
			(new WorldGenClayOre(32)).generate(this.worldObj, this.rand, x, y, z);
		}

		for(int i = 0; i < 20; ++i) {
			int x = originX + this.rand.nextInt(16);
			int y = this.rand.nextInt(128);
			int z = originZ + this.rand.nextInt(16);
			(new WorldGenMinable(Block.dirt.blockID, 32)).generate(this.worldObj, this.rand, x, y, z);
		}

		for(int i = 0; i < 10; ++i) {
			int x = originX + this.rand.nextInt(16);
			int y = this.rand.nextInt(128);
			int z = originZ + this.rand.nextInt(16);
			(new WorldGenMinable(Block.gravel.blockID, 32)).generate(this.worldObj, this.rand, x, y, z);
		}

		for(int i = 0; i < 20; ++i) {
			int x = originX + this.rand.nextInt(16);
			int y = this.rand.nextInt(128);
			int z = originZ + this.rand.nextInt(16);
			(new WorldGenStrataOre(new int[]{Block.oreCoal.blockID, Block.oreCoalDeepslate.blockID, Block.oreCoalBlackstone.blockID}, 16)).generate(this.worldObj, this.rand, x, y, z);
		}

		for(int i = 0; i < 20; ++i) {
			int x = originX + this.rand.nextInt(16);
			int y = this.rand.nextInt(64);
			int z = originZ + this.rand.nextInt(16);
			(new WorldGenStrataOre(new int[]{Block.oreIron.blockID, Block.oreIronDeepslate.blockID, Block.oreIronBlackstone.blockID}, 8)).generate(this.worldObj, this.rand, x, y, z);
		}

		for(int i = 0; i < 2; ++i) {
			int x = originX + this.rand.nextInt(16);
			int y = this.rand.nextInt(32);
			int z = originZ + this.rand.nextInt(16);
			(new WorldGenStrataOre(new int[]{Block.oreGold.blockID, Block.oreGoldDeepslate.blockID, Block.oreGoldBlackstone.blockID}, 8)).generate(this.worldObj, this.rand, x, y, z);
		}

		for(int i = 0; i < 8; ++i) {
			int x = originX + this.rand.nextInt(16);
			int y = this.rand.nextInt(16);
			int z = originZ + this.rand.nextInt(16);
			(new WorldGenStrataOre(new int[]{Block.oreRedstone.blockID, Block.oreRedstoneDeepslate.blockID, Block.oreRedstoneBlackstone.blockID}, 7)).generate(this.worldObj, this.rand, x, y, z);
		}

		for(int i = 0; i < 1; ++i) {
			int x = originX + this.rand.nextInt(16);
			int y = this.rand.nextInt(16);
			int z = originZ + this.rand.nextInt(16);
			(new WorldGenStrataOre(new int[]{Block.oreDiamond.blockID, Block.oreDiamondDeepslate.blockID, Block.oreDiamondBlackstone.blockID}, 7)).generate(this.worldObj, this.rand, x, y, z);
		}

		noiseScale = 0.5D;
		int treeCount = (int)((this.mobSpawnerNoise.generateNoiseOctaves((double)originX * noiseScale, (double)originZ * noiseScale) / 8.0D + this.rand.nextDouble() * 4.0D + 4.0D) / 3.0D);
		if(treeCount < 0) {
			treeCount = 0;
		}

		if(this.rand.nextInt(10) == 0) {
			++treeCount;
		}

		Object treeGenerator = new WorldGenTrees();
		if(this.rand.nextInt(10) == 0) {
			treeGenerator = new WorldGenBigTree();
		}

		for(int i = 0; i < treeCount; ++i) {
			int x = originX + this.rand.nextInt(16) + 8;
			int z = originZ + this.rand.nextInt(16) + 8;
			((WorldGenerator)treeGenerator).setScale(1.0D, 1.0D, 1.0D);
			((WorldGenerator)treeGenerator).generate(this.worldObj, this.rand, x, this.worldObj.getHeightValue(x, z), z);
		}

		for(int i = 0; i < 2; ++i) {
			int x = originX + this.rand.nextInt(16) + 8;
			int y = this.rand.nextInt(128);
			int z = originZ + this.rand.nextInt(16) + 8;
			(new WorldGenFlowers(Block.plantYellow.blockID)).generate(this.worldObj, this.rand, x, y, z);
		}

		if(this.rand.nextInt(2) == 0) {
			int x = originX + this.rand.nextInt(16) + 8;
			int y = this.rand.nextInt(128);
			int z = originZ + this.rand.nextInt(16) + 8;
			(new WorldGenFlowers(Block.plantRed.blockID)).generate(this.worldObj, this.rand, x, y, z);
		}

		if(this.rand.nextInt(4) == 0) {
			int x = originX + this.rand.nextInt(16) + 8;
			int y = this.rand.nextInt(128);
			int z = originZ + this.rand.nextInt(16) + 8;
			(new WorldGenFlowers(Block.mushroomBrown.blockID)).generate(this.worldObj, this.rand, x, y, z);
		}

		if(this.rand.nextInt(8) == 0) {
			int x = originX + this.rand.nextInt(16) + 8;
			int y = this.rand.nextInt(128);
			int z = originZ + this.rand.nextInt(16) + 8;
			(new WorldGenFlowers(Block.mushroomRed.blockID)).generate(this.worldObj, this.rand, x, y, z);
		}

		for(int i = 0; i < 10; ++i) {
			int x = originX + this.rand.nextInt(16) + 8;
			int y = this.rand.nextInt(128);
			int z = originZ + this.rand.nextInt(16) + 8;
			(new WorldGenReed()).generate(this.worldObj, this.rand, x, y, z);
		}

		for(int i = 0; i < 1; ++i) {
			int x = originX + this.rand.nextInt(16) + 8;
			int y = this.rand.nextInt(128);
			int z = originZ + this.rand.nextInt(16) + 8;
			(new WorldGenCactus()).generate(this.worldObj, this.rand, x, y, z);
		}

		for(int i = 0; i < 50; ++i) {
			int x = originX + this.rand.nextInt(16) + 8;
			int y = this.rand.nextInt(this.rand.nextInt(120) + 8);
			int z = originZ + this.rand.nextInt(16) + 8;
			(new WorldGenLiquids(Block.waterMoving.blockID)).generate(this.worldObj, this.rand, x, y, z);
		}

		for(int i = 0; i < 20; ++i) {
			int x = originX + this.rand.nextInt(16) + 8;
			int y = this.rand.nextInt(this.rand.nextInt(this.rand.nextInt(112) + 8) + 8);
			int z = originZ + this.rand.nextInt(16) + 8;
			(new WorldGenLiquids(Block.lavaMoving.blockID)).generate(this.worldObj, this.rand, x, y, z);
		}

		for(int x = originX + 8 + 0; x < originX + 8 + 16; ++x) {
			for(int z = originZ + 8 + 0; z < originZ + 8 + 16; ++z) {
				int y = this.worldObj.getTopSolidOrLiquidBlock(x, z);
				if(this.worldObj.snowCovered && y > 0 && y < 128 && this.worldObj.getBlockId(x, y, z) == 0 && this.worldObj.getBlockMaterial(x, y - 1, z).getIsSolid() && this.worldObj.getBlockMaterial(x, y - 1, z) != Material.ice) {
					this.worldObj.setBlockWithNotify(x, y, z, Block.snow.blockID);
				}
			}
		}

		BlockSand.fallInstantly = false;
	}

	public boolean saveChunks(boolean saveAll, IProgressUpdate progress) {
		return true;
	}

	public boolean unload100OldestChunks() {
		return false;
	}

	public boolean canSave() {
		return true;
	}
}