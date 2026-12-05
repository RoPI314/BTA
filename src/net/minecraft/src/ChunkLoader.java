package net.minecraft.src;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Iterator;

public class ChunkLoader implements IChunkLoader {
	private File saveDir;
	private boolean createIfNecessary;

	public ChunkLoader(File var1, boolean var2) {
		this.saveDir = var1;
		this.createIfNecessary = var2;
	}

	private File chunkFileForXZ(int var1, int var2) {
		String var3 = "c." + Integer.toString(var1, 36) + "." + Integer.toString(var2, 36) + ".dat";
		String var4 = Integer.toString(var1 & 63, 36);
		String var5 = Integer.toString(var2 & 63, 36);
		File var6 = new File(this.saveDir, var4);
		if(!var6.exists()) {
			if(!this.createIfNecessary) {
				return null;
			}

			var6.mkdir();
		}

		var6 = new File(var6, var5);
		if(!var6.exists()) {
			if(!this.createIfNecessary) {
				return null;
			}

			var6.mkdir();
		}

		var6 = new File(var6, var3);
		return !var6.exists() && !this.createIfNecessary ? null : var6;
	}

	private static void setMeta(NibbleArray array, int index, int meta) {
		int slot = index >> 1;
		if((index & 1) == 0) {
			array.data[slot] = (byte)(array.data[slot] & 240 | meta & 15);
		} else {
			array.data[slot] = (byte)(array.data[slot] & 15 | (meta & 15) << 4);
		}
	}

	private static void convertLegacyBlocks(Chunk chunk) {
		int weakStoneID = Block.weakStone.blockID;
		int strippedLogID = Block.strippedLog.blockID;
		int stumpID = Block.stump.blockID;

		for(int x = 0; x < 16; ++x) {
			for(int z = 0; z < 16; ++z) {
				for(int y = 0; y < 128; ++y) {
					int index = x << 11 | z << 7 | y;
					int id = chunk.blocks[index] & 255;
					int newID = -1;
					int meta = 0;

					if(id >= 88 && id <= 92) {
						newID = strippedLogID;      // strippedLog1..5
						meta = id - 88;
					} else if(id >= 93 && id <= 100) {
						newID = weakStoneID;        // weakStone1..8
						meta = id - 93;
					} else if(id == 101 || id == 102) {
						newID = stumpID;            // stump, stump2
						meta = id - 101;
					}

					if(newID >= 0 && newID != id) {
						chunk.blocks[index] = (byte)newID;
						setMeta(chunk.data, index, meta);
					}
				}
			}
		}
	}

	public Chunk loadChunk(World var1, int var2, int var3) {
		File var4 = this.chunkFileForXZ(var2, var3);
		if(var4 != null && var4.exists()) {
			try {
				FileInputStream var5 = new FileInputStream(var4);
				NBTTagCompound var6 = CompressedStreamTools.readCompressed(var5);
				if(!var6.hasKey("Level")) {
					System.out.println("Chunk file at " + var2 + "," + var3 + " is missing level data, skipping");
					return null;
				}

				if(!var6.getCompoundTag("Level").hasKey("Blocks")) {
					System.out.println("Chunk file at " + var2 + "," + var3 + " is missing block data, skipping");
					return null;
				}

				Chunk var7 = loadChunkIntoWorldFromCompound(var1, var6.getCompoundTag("Level"));
				if(!var7.isAtLocation(var2, var3)) {
					System.out.println("Chunk file at " + var2 + "," + var3 + " is in the wrong location; relocating. (Expected " + var2 + ", " + var3 + ", got " + var7.xPosition + ", " + var7.zPosition + ")");
					var6.setInteger("xPos", var2);
					var6.setInteger("zPos", var3);
					var7 = loadChunkIntoWorldFromCompound(var1, var6.getCompoundTag("Level"));
				}

				return var7;
			} catch (Exception var8) {
				var8.printStackTrace();
			}
		}

		return null;
	}

	public void saveChunk(World var1, Chunk var2) {
		var1.checkSessionLock();
		File var3 = this.chunkFileForXZ(var2.xPosition, var2.zPosition);
		if(var3.exists()) {
			var1.sizeOnDisk -= var3.length();
		}

		try {
			File var4 = new File(this.saveDir, "tmp_chunk.dat");
			FileOutputStream var5 = new FileOutputStream(var4);
			NBTTagCompound var6 = new NBTTagCompound();
			NBTTagCompound var7 = new NBTTagCompound();
			var6.setTag("Level", var7);
			this.storeChunkInCompound(var2, var1, var7);
			CompressedStreamTools.writeCompressed(var6, var5);
			var5.close();
			if(var3.exists()) {
				var3.delete();
			}

			var4.renameTo(var3);
			var1.sizeOnDisk += var3.length();
		} catch (Exception var8) {
			var8.printStackTrace();
		}

	}

	public void storeChunkInCompound(Chunk var1, World var2, NBTTagCompound var3) {
		var2.checkSessionLock();
		var3.setInteger("xPos", var1.xPosition);
		var3.setInteger("zPos", var1.zPosition);
		var3.setLong("LastUpdate", var2.worldTime);
		var3.setByteArray("Blocks", var1.blocks);
		var3.setByteArray("Data", var1.data.data);
		var3.setByteArray("SkyLight", var1.skylightMap.data);
		var3.setByteArray("BlockLight", var1.blocklightMap.data);
		var3.setByteArray("HeightMap", var1.heightMap);
		var3.setBoolean("TerrainPopulated", var1.isTerrainPopulated);
		var1.hasEntities = false;
		NBTTagList var4 = new NBTTagList();

		Iterator var6;
		NBTTagCompound var8;
		for(int var5 = 0; var5 < var1.entities.length; ++var5) {
			var6 = var1.entities[var5].iterator();

			while(var6.hasNext()) {
				Entity var7 = (Entity)var6.next();
				var1.hasEntities = true;
				var8 = new NBTTagCompound();
				if(var7.addEntityID(var8)) {
					var4.setTag(var8);
				}
			}
		}

		var3.setTag("Entities", var4);
		NBTTagList var9 = new NBTTagList();
		var6 = var1.chunkTileEntityMap.values().iterator();

		while(var6.hasNext()) {
			TileEntity var10 = (TileEntity)var6.next();
			var8 = new NBTTagCompound();
			var10.writeToNBT(var8);
			var9.setTag(var8);
		}

		var3.setTag("TileEntities", var9);
	}

	public static Chunk loadChunkIntoWorldFromCompound(World world, NBTTagCompound compound) {
		int var2 = compound.getInteger("xPos");
		int var3 = compound.getInteger("zPos");
		Chunk chunk = new Chunk(world, var2, var3);
		chunk.blocks = compound.getByteArray("Blocks");
		chunk.data = new NibbleArray(compound.getByteArray("Data"));
		// convertLegacyBlocks(chunk);
		chunk.skylightMap = new NibbleArray(compound.getByteArray("SkyLight"));
		chunk.blocklightMap = new NibbleArray(compound.getByteArray("BlockLight"));
		chunk.heightMap = compound.getByteArray("HeightMap");
		chunk.isTerrainPopulated = compound.getBoolean("TerrainPopulated");
		if(!chunk.data.isValid()) {
			chunk.data = new NibbleArray(chunk.blocks.length);
		}

		if(chunk.heightMap == null || !chunk.skylightMap.isValid()) {
			chunk.heightMap = new byte[256];
			chunk.skylightMap = new NibbleArray(chunk.blocks.length);
			chunk.generateSkylightMap();
		}

		if(!chunk.blocklightMap.isValid()) {
			chunk.blocklightMap = new NibbleArray(chunk.blocks.length);
			chunk.doNothing();
		}

		NBTTagList var5 = compound.getTagList("Entities");
		if(var5 != null) {
			for(int var6 = 0; var6 < var5.tagCount(); ++var6) {
				NBTTagCompound var7 = (NBTTagCompound)var5.tagAt(var6);
				Entity var8 = EntityList.createEntityFromNBT(var7, world);
				chunk.hasEntities = true;
				if(var8 != null) {
					chunk.addEntity(var8);
				}
			}
		}

		NBTTagList var10 = compound.getTagList("TileEntities");
		if(var10 != null) {
			for(int var11 = 0; var11 < var10.tagCount(); ++var11) {
				NBTTagCompound var12 = (NBTTagCompound)var10.tagAt(var11);
				TileEntity var9 = TileEntity.createAndLoadEntity(var12);
				if(var9 != null) {
					chunk.addTileEntity(var9);
				}
			}
		}

		return chunk;
	}

	public void chunkTick() {
	}

	public void saveExtraData() {
	}

	public void saveExtraChunkData(World var1, Chunk var2) {
	}
}
