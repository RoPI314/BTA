package net.minecraft.src;

import java.util.Random;

public class BlockFlowing extends BlockFluid {
	int numAdjacentSources = 0;
	boolean[] isOptimalFlowDirection = new boolean[4];
	int[] flowCost = new int[4];

	protected BlockFlowing(int var1, Material var2) {
		super(var1, var2);
	}

	private void updateFlow(World var1, int var2, int var3, int var4) {
		int var5 = var1.getBlockMetadata(var2, var3, var4);
		var1.setBlockAndMetadata(var2, var3, var4, this.blockID + 1, var5);
		var1.markBlocksDirty(var2, var3, var4, var2, var3, var4);
		var1.markBlockNeedsUpdate(var2, var3, var4);
	}

	public void updateTick(World world, int x, int y, int z, Random random) {
		int var6 = this.getFlowDecay(world, x, y, z);
		boolean var7 = true;
		int var8;
		if(var6 > 0) {
			byte var9 = -100;
			this.numAdjacentSources = 0;
			int var10 = this.getSmallestFlowDecay(world, x - 1, y, z, var9);
			var10 = this.getSmallestFlowDecay(world, x + 1, y, z, var10);
			var10 = this.getSmallestFlowDecay(world, x, y, z - 1, var10);
			var10 = this.getSmallestFlowDecay(world, x, y, z + 1, var10);
			var8 = var10 + this.fluidType;
			if(var8 >= 8 || var10 < 0) {
				var8 = -1;
			}

			if(this.getFlowDecay(world, x, y + 1, z) >= 0) {
				int var11 = this.getFlowDecay(world, x, y + 1, z);
				if(var11 >= 8) {
					var8 = var11;
				} else {
					var8 = var11 + 8;
				}
			}

			if(this.numAdjacentSources >= 2 && this.material == Material.water) {
				if(world.isBlockNormalCube(x, y - 1, z)) {
					var8 = 0;
				} else if(world.getBlockMaterial(x, y - 1, z) == this.material && world.getBlockMetadata(x, y, z) == 0) {
					var8 = 0;
				}
			}

			if(this.material == Material.lava && var6 < 8 && var8 < 8 && var8 > var6 && random.nextInt(4) != 0) {
				var8 = var6;
				var7 = false;
			}

			if(var8 != var6) {
				var6 = var8;
				if(var8 < 0) {
					world.setBlockWithNotify(x, y, z, 0);
				} else {
					world.setBlockMetadataWithNotify(x, y, z, var8);
					world.scheduleBlockUpdate(x, y, z, this.blockID);
					world.notifyBlocksOfNeighborChange(x, y, z, this.blockID);
				}
			} else if(var7) {
				this.updateFlow(world, x, y, z);
			}
		} else {
			this.updateFlow(world, x, y, z);
		}

		if(this.liquidCanDisplaceBlock(world, x, y - 1, z)) {
			if(var6 >= 8) {
				world.setBlockAndMetadataWithNotify(x, y - 1, z, this.blockID, var6);
			} else {
				world.setBlockAndMetadataWithNotify(x, y - 1, z, this.blockID, var6 + 8);
			}
		} else if(var6 >= 0 && (var6 == 0 || this.blockBlocksFlow(world, x, y - 1, z))) {
			boolean[] var12 = this.getOptimalFlowDirections(world, x, y, z);
			var8 = var6 + this.fluidType;
			if(var6 >= 8) {
				var8 = 1;
			}

			if(var8 >= 8) {
				return;
			}

			if(var12[0]) {
				this.flowIntoBlock(world, x - 1, y, z, var8);
			}

			if(var12[1]) {
				this.flowIntoBlock(world, x + 1, y, z, var8);
			}

			if(var12[2]) {
				this.flowIntoBlock(world, x, y, z - 1, var8);
			}

			if(var12[3]) {
				this.flowIntoBlock(world, x, y, z + 1, var8);
			}
		}

	}

	private void flowIntoBlock(World var1, int var2, int var3, int var4, int var5) {
		if(this.liquidCanDisplaceBlock(var1, var2, var3, var4)) {
			int var6 = var1.getBlockId(var2, var3, var4);
			if(var6 > 0) {
				if(this.material == Material.lava) {
					this.triggerLavaMixEffects(var1, var2, var3, var4);
				} else {
					Block.blocksList[var6].dropBlockAsItem(var1, (ItemStack)null, var2, var3, var4, var1.getBlockMetadata(var2, var3, var4));
				}
			}

			var1.setBlockAndMetadataWithNotify(var2, var3, var4, this.blockID, var5);
		}

	}

	private int calculateFlowCost(World var1, int var2, int var3, int var4, int var5, int var6) {
		int var7 = 1000;

		for(int var8 = 0; var8 < 4; ++var8) {
			if((var8 != 0 || var6 != 1) && (var8 != 1 || var6 != 0) && (var8 != 2 || var6 != 3) && (var8 != 3 || var6 != 2)) {
				int var9 = var2;
				int var10 = var4;
				if(var8 == 0) {
					var9 = var2 - 1;
				}

				if(var8 == 1) {
					++var9;
				}

				if(var8 == 2) {
					var10 = var4 - 1;
				}

				if(var8 == 3) {
					++var10;
				}

				if(!this.blockBlocksFlow(var1, var9, var3, var10) && (var1.getBlockMaterial(var9, var3, var10) != this.material || var1.getBlockMetadata(var9, var3, var10) != 0)) {
					if(!this.blockBlocksFlow(var1, var9, var3 - 1, var10)) {
						return var5;
					}

					if(var5 < 4) {
						int var11 = this.calculateFlowCost(var1, var9, var3, var10, var5 + 1, var8);
						if(var11 < var7) {
							var7 = var11;
						}
					}
				}
			}
		}

		return var7;
	}

	private boolean[] getOptimalFlowDirections(World var1, int var2, int var3, int var4) {
		int var5;
		int var6;
		for(var5 = 0; var5 < 4; ++var5) {
			this.flowCost[var5] = 1000;
			var6 = var2;
			int var7 = var4;
			if(var5 == 0) {
				var6 = var2 - 1;
			}

			if(var5 == 1) {
				++var6;
			}

			if(var5 == 2) {
				var7 = var4 - 1;
			}

			if(var5 == 3) {
				++var7;
			}

			if(!this.blockBlocksFlow(var1, var6, var3, var7) && (var1.getBlockMaterial(var6, var3, var7) != this.material || var1.getBlockMetadata(var6, var3, var7) != 0)) {
				if(!this.blockBlocksFlow(var1, var6, var3 - 1, var7)) {
					this.flowCost[var5] = 0;
				} else {
					this.flowCost[var5] = this.calculateFlowCost(var1, var6, var3, var7, 1, var5);
				}
			}
		}

		var5 = this.flowCost[0];

		for(var6 = 1; var6 < 4; ++var6) {
			if(this.flowCost[var6] < var5) {
				var5 = this.flowCost[var6];
			}
		}

		for(var6 = 0; var6 < 4; ++var6) {
			this.isOptimalFlowDirection[var6] = this.flowCost[var6] == var5;
		}

		return this.isOptimalFlowDirection;
	}

	private boolean blockBlocksFlow(World var1, int var2, int var3, int var4) {
		int var5 = var1.getBlockId(var2, var3, var4);
		if(var5 != Block.doorWood.blockID && var5 != Block.doorSteel.blockID && var5 != Block.signStanding.blockID && var5 != Block.ladder.blockID && var5 != Block.reed.blockID) {
			if(var5 == 0) {
				return false;
			} else {
				Material var6 = Block.blocksList[var5].material;
				return var6.isSolid();
			}
		} else {
			return true;
		}
	}

	protected int getSmallestFlowDecay(World var1, int var2, int var3, int var4, int var5) {
		int var6 = this.getFlowDecay(var1, var2, var3, var4);
		if(var6 < 0) {
			return var5;
		} else {
			if(var6 == 0) {
				++this.numAdjacentSources;
			}

			if(var6 >= 8) {
				var6 = 0;
			}

			return var5 >= 0 && var6 >= var5 ? var5 : var6;
		}
	}

	private boolean liquidCanDisplaceBlock(World var1, int var2, int var3, int var4) {
		Material var5 = var1.getBlockMaterial(var2, var3, var4);
		return var5 == this.material ? false : (var5 == Material.lava ? false : !this.blockBlocksFlow(var1, var2, var3, var4));
	}

	public void onBlockAdded(World world, int x, int y, int z) {
		super.onBlockAdded(world, x, y, z);
		if(world.getBlockId(x, y, z) == this.blockID) {
			world.scheduleBlockUpdate(x, y, z, this.blockID);
		}

	}
}
