package net.minecraft.src;

public class TileEntityBrickOven extends TileEntity implements IInventory {
	protected ItemStack[] ovenItemStacks = new ItemStack[3];
	protected int ovenBurnTime = 0;
	protected int currentItemBurnTime = 0;
	protected int ovenCookTime = 0;

	public int getSizeInventory() {
		return this.ovenItemStacks.length;
	}

	public ItemStack getStackInSlot(int var1) {
		return this.ovenItemStacks[var1];
	}

	public ItemStack decrStackSize(int var1, int var2) {
		if(this.ovenItemStacks[var1] != null) {
			ItemStack var3;
			if(this.ovenItemStacks[var1].stackSize <= var2) {
				var3 = this.ovenItemStacks[var1];
				this.ovenItemStacks[var1] = null;
				return var3;
			} else {
				var3 = this.ovenItemStacks[var1].splitStack(var2);
				if(this.ovenItemStacks[var1].stackSize == 0) {
					this.ovenItemStacks[var1] = null;
				}

				return var3;
			}
		} else {
			return null;
		}
	}

	public void setInventorySlotContents(int var1, ItemStack var2) {
		this.ovenItemStacks[var1] = var2;
		if(var2 != null && var2.stackSize > this.getInventoryStackLimit()) {
			var2.stackSize = this.getInventoryStackLimit();
		}

	}

	public String getInvName() {
		return "Brick Oven";
	}

	public void readFromNBT(NBTTagCompound var1) {
		super.readFromNBT(var1);
		NBTTagList var2 = var1.getTagList("Items");
		this.ovenItemStacks = new ItemStack[this.getSizeInventory()];

		for(int var3 = 0; var3 < var2.tagCount(); ++var3) {
			NBTTagCompound var4 = (NBTTagCompound)var2.tagAt(var3);
			byte var5 = var4.getByte("Slot");
			if(var5 >= 0 && var5 < this.ovenItemStacks.length) {
				this.ovenItemStacks[var5] = new ItemStack(var4);
			}
		}

		this.ovenBurnTime = var1.getShort("BurnTime");
		this.ovenCookTime = var1.getShort("CookTime");
		this.currentItemBurnTime = this.getItemBurnTime(this.ovenItemStacks[1]);
	}

	public void writeToNBT(NBTTagCompound var1) {
		super.writeToNBT(var1);
		var1.setShort("BurnTime", (short)this.ovenBurnTime);
		var1.setShort("CookTime", (short)this.ovenCookTime);
		NBTTagList var2 = new NBTTagList();

		for(int var3 = 0; var3 < this.ovenItemStacks.length; ++var3) {
			if(this.ovenItemStacks[var3] != null) {
				NBTTagCompound var4 = new NBTTagCompound();
				var4.setByte("Slot", (byte)var3);
				this.ovenItemStacks[var3].writeToNBT(var4);
				var2.setTag(var4);
			}
		}

		var1.setTag("Items", var2);
	}

	public int getInventoryStackLimit() {
		return 1;
	}

	public int getCookProgressScaled(int var1) {
		int var2 = this.canSmelt() ? this.getItemCookTime(this.ovenItemStacks[0].getItem().shiftedIndex) : 1200;
		return this.ovenCookTime * var1 / var2;
	}

	public int getBurnTimeRemainingScaled(int var1) {
		if(this.currentItemBurnTime == 0) {
			this.currentItemBurnTime = this.canSmelt() ? this.getItemCookTime(this.ovenItemStacks[0].getItem().shiftedIndex) : 1200;
		}

		return this.ovenBurnTime * var1 / this.currentItemBurnTime;
	}

	public boolean isBurning() {
		return this.ovenBurnTime > 0;
	}

	public void updateEntity() {
		boolean var1 = this.ovenBurnTime > 0;
		boolean var2 = false;
		if(this.ovenBurnTime > 0) {
			--this.ovenBurnTime;
		}

		if(!this.worldObj.multiplayerWorld) {
			if(this.ovenBurnTime == 0 && this.canSmelt()) {
				this.currentItemBurnTime = this.ovenBurnTime = this.getItemBurnTime(this.ovenItemStacks[1]);
				if(this.ovenBurnTime > 0) {
					var2 = true;
					if(this.ovenItemStacks[1] != null) {
						--this.ovenItemStacks[1].stackSize;
						if(this.ovenItemStacks[1].stackSize == 0) {
							this.ovenItemStacks[1] = null;
						}
					}
				}
			}

			if(this.isBurning() && this.canSmelt()) {
				++this.ovenCookTime;
				if(this.ovenCookTime == this.getItemCookTime(this.ovenItemStacks[0].getItem().shiftedIndex)) {
					this.ovenCookTime = 0;
					this.smeltItem();
					var2 = true;
				}
			} else {
				this.ovenCookTime = 0;
			}

			if(var1 != this.ovenBurnTime > 0) {
				var2 = true;
				BlockBrickOven.updateFurnaceBlockState(this.ovenBurnTime > 0, this.worldObj, this.xCoord, this.yCoord, this.zCoord);
			}
		}

		if(var2) {
			this.onInventoryChanged();
		}

	}

	private boolean canSmelt() {
		if(this.ovenItemStacks[0] == null) {
			return false;
		} else {
			int var1 = this.getCookedItem(this.ovenItemStacks[0].getItem().shiftedIndex);
			return var1 >= 0 && (this.ovenItemStacks[2] == null || this.ovenItemStacks[2].itemID == var1 && (this.ovenItemStacks[2].stackSize < this.getInventoryStackLimit() && this.ovenItemStacks[2].stackSize < this.ovenItemStacks[2].getMaxStackSize() || this.ovenItemStacks[2].stackSize < Item.itemsList[var1].getItemStackLimit()));
		}
	}

	public void smeltItem() {
		if(this.canSmelt()) {
			int var1 = this.getCookedItem(this.ovenItemStacks[0].getItem().shiftedIndex);
			if(this.ovenItemStacks[2] == null) {
				this.ovenItemStacks[2] = new ItemStack(var1, 1);
			} else if(this.ovenItemStacks[2].itemID == var1) {
				++this.ovenItemStacks[2].stackSize;
			}

			--this.ovenItemStacks[0].stackSize;
			if(this.ovenItemStacks[0].stackSize <= 0) {
				this.ovenItemStacks[0] = null;
			}
		}

	}

	private int getCookedItem(int var1) {
		return var1 == Item.ironChunk.shiftedIndex ? Item.ironNugget.shiftedIndex : (var1 == Item.porkRaw.shiftedIndex ? Item.porkCooked.shiftedIndex : -1);
	}

	private int getItemCookTime(int var1) {
		byte var2 = 20;
		return var1 == Item.porkCooked.shiftedIndex ? var2 * 80 : (var1 == Item.ironChunk.shiftedIndex ? var2 * 640 : var2 * 60);
	}

	private int getItemBurnTime(ItemStack var1) {
		if(var1 != null) {
			int var2 = var1.getItem().shiftedIndex;
			short var3 = 200;
			if(var2 == Item.bark.shiftedIndex || var2 == Item.sawdust.shiftedIndex) {
				return var3;
			}

			if(var2 == Item.stick.shiftedIndex) {
				return var3 * 2;
			}

			if(var2 == Block.planks.blockID) {
				return var3 * 16;
			}

			if(var2 == Item.coalDust.shiftedIndex) {
				return var3 * 32;
			}

			if(var2 == Block.wood.blockID || var2 == Item.coal.shiftedIndex) {
				return var3 * 64;
			}
		}

		return 0;
	}
}
