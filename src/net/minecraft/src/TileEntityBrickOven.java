package net.minecraft.src;

public class TileEntityBrickOven extends TileEntity implements IInventory {
	protected ItemStack[] ovenItemStacks = new ItemStack[3];
	protected int ovenBurnTime = 0;
	protected int currentItemBurnTime = 0;
	protected int ovenCookTime = 0;

	protected int maxBurnTime = 200 * 71;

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
		return Localization.get("gui.brick_oven");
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

	public int getCookProgressScaled(int scale) {
		int cookTime = this.canSmelt() ? this.getItemCookTime(this.ovenItemStacks[0].getItem().shiftedIndex) : 1200;
		return this.ovenCookTime * scale / cookTime;
	}

	public int getBurnTimeRemainingScaled(int scale) {
		return this.ovenBurnTime * scale / maxBurnTime;
	}

	public boolean isBurning() {
		return this.ovenBurnTime > 0;
	}

	public boolean consumeFuel() {
		int itemBurnTime = this.getItemBurnTime(this.ovenItemStacks[1]);

		// Return prematurely if item can't be used as fuel
		if (itemBurnTime <= 0) return false;

		// Consume fuel if it doesn't surpass the max burn time
		if (this.ovenBurnTime + itemBurnTime <= maxBurnTime) {
			this.ovenBurnTime += itemBurnTime;
			if(this.ovenItemStacks[1] != null) {
				--this.ovenItemStacks[1].stackSize;
				if(this.ovenItemStacks[1].stackSize == 0) {
					this.ovenItemStacks[1] = null;
				}
			}

			return true;
		}

		return false;
	}

	public void updateEntity() {
		boolean var1 = this.ovenBurnTime > 0;
		boolean burning = false;

		if(this.ovenBurnTime > 0) {
			--this.ovenBurnTime;
		}

		if(!this.worldObj.multiplayerWorld) {
			this.consumeFuel();

			if(this.isBurning() && this.canSmelt()) {
				++this.ovenCookTime;
				if(this.ovenCookTime == this.getItemCookTime(this.ovenItemStacks[0].getItem().shiftedIndex)) {
					this.ovenCookTime = 0;
					this.smeltItem();
					burning = true;
				}
			} else {
				this.ovenCookTime = 0;
			}

			if(var1 != this.ovenBurnTime > 0) {
				burning = true;
				BlockBrickOven.updateFurnaceBlockState(this.ovenBurnTime > 0, this.worldObj, this.xCoord, this.yCoord, this.zCoord);
			}
		}

		if(burning) {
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

	public boolean isSmeltable(ItemStack stack) {
		return this.getCookedItem(stack.itemID) >= 0;
	}

	public boolean isFuel(ItemStack stack) {
		return this.getItemBurnTime(stack) > 0;
	}

	private int getCookedItem(int var1) {
		return var1 == Item.ironChunk.shiftedIndex ? Item.ironNugget.shiftedIndex : (var1 == Item.porkRaw.shiftedIndex ? Item.porkCooked.shiftedIndex : -1);
	}

	private int getItemCookTime(int itemID) {
		byte second = 20;
		if (itemID == Item.porkCooked.shiftedIndex) return second * 80;
		if (itemID == Item.ironChunk.shiftedIndex) return second * 640;
		return second * 60;
	}

	private int getItemBurnTime(ItemStack itemStack) {
		if(itemStack != null) {
			Item item = itemStack.getItem();
			int itemID = item.shiftedIndex;
			short sawdust = 200;

			if(itemID == Block.plantYellow.blockID) return 80;
			if(itemID == Block.plantRed.blockID) return 80;

			if(itemID == Item.bark.shiftedIndex || itemID == Item.sawdust.shiftedIndex) return sawdust;
			if(itemID == Item.reed.shiftedIndex) return sawdust;
			if(itemID == Block.cloth.blockID) return sawdust;

			if(itemID == Item.stick.shiftedIndex) return sawdust * 2;
			if(itemID == Item.firePlough.shiftedIndex) return sawdust * 2;
			if(itemID == Item.club.shiftedIndex) return sawdust * 2;

			if(itemID == Block.planks.blockID) return sawdust * 16;
			if(itemID == Item.coalDust.shiftedIndex) return sawdust * 32;
			if(itemID == Block.wood.blockID || itemID == Item.coal.shiftedIndex) return sawdust * 64;

			if(itemID < 256 && Block.blocksList[itemID] != null) {
				if (Block.blocksList[itemID].material == Material.wood) return sawdust * 16;
			}
		}

		return 0;
	}
}
