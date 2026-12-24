package net.minecraft.src;

public class ItemBlock extends Item {
	protected int blockID;

	public ItemBlock(int var1) {
		super(var1 - 256);
		this.blockID = var1;
		this.setIconIndex(Block.blocksList[var1].getBlockTextureFromSide(2));
	}

	@Override
	public String getDisplayName() {
		Block block = Block.blocksList[this.blockID];
		return block != null ? block.getDisplayName() : super.getDisplayName();
	}

	@Override
	public String getDescription() {
		Block block = Block.blocksList[this.blockID];
		return block != null ? block.getDescription() : super.getDescription();
	}

	protected void attemptedPlace(ItemStack var1, World var2, int var3, int var4, int var5) {
	}

	public boolean onItemUse(ItemStack var1, EntityPlayer var2, World var3, int x, int y, int z, int side) {
		if(var3.getBlockId(x, y, z) == Block.snow.blockID) {
			side = 0;
		} else {
			if(side == 0) {
				--y;
			}

			if(side == 1) {
				++y;
			}

			if(side == 2) {
				--z;
			}

			if(side == 3) {
				++z;
			}

			if(side == 4) {
				--x;
			}

			if(side == 5) {
				++x;
			}
		}

		if(var1.stackSize == 0) {
			return false;
		} else {
			this.attemptedPlace(var1, var3, x, y, z);
			if(var3.canBlockBePlacedAt(this.blockID, x, y, z, false)) {
				Block var8 = Block.blocksList[this.blockID];
				if(var3.setBlockAndMetadataWithNotify(x, y, z, this.blockID, this.getMetadata(var1))) {
					Block.blocksList[this.blockID].onBlockPlaced(var3, x, y, z, side);
					var3.playSoundEffect((double)((float)x + 0.5F), (double)((float)y + 0.5F), (double)((float)z + 0.5F), var8.stepSound.getStepSound(), (var8.stepSound.getVolume() + 1.0F) / 2.0F, var8.stepSound.getPitch() * 0.8F);
					--var1.stackSize;
				}
			}

			return true;
		}
	}

	public int getMetadata(ItemStack var1) {
		return 0;
	}
}
