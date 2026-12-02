package net.minecraft.src;

public class EntityFallingStep extends EntityFallingSand {
	public int fullBlockID = -1;

	public EntityFallingStep(World var1, float var2, float var3, float var4, int var5, int var6) {
		super(var1, var2, var3, var4, var5, var6);
		this.fullBlockID = var6;
	}

	public void onUpdate() {
		if(this.blockID == 0) {
			System.out.println("FUCK");
			this.setEntityDead();
		} else {
			this.prevPosX = this.posX;
			this.prevPosY = this.posY;
			this.prevPosZ = this.posZ;
			++this.fallTime;
			this.motionY -= (double)0.04F;
			this.moveEntity(this.motionX, this.motionY, this.motionZ);
			this.motionX *= (double)0.98F;
			this.motionY *= (double)0.98F;
			this.motionZ *= (double)0.98F;
			int var1 = MathHelper.floor_double(this.posX);
			int var2 = MathHelper.floor_double(this.posY);
			int var3 = MathHelper.floor_double(this.posZ);
			boolean var4 = false;
			if(this.worldObj.getBlockId(var1, var2, var3) == this.blockID) {
				this.worldObj.setBlockWithNotify(var1, var2, var3, 0);
				var4 = true;
			}

			Block var5 = Block.blocksList[this.blockID];
			if(this.onGround) {
				this.motionX *= (double)0.7F;
				this.motionZ *= (double)0.7F;
				this.motionY *= -0.5D;
				this.worldObj.playSoundAtEntity(this, var5.stepSound.getBreakSound(), (var5.stepSound.getVolume() + 1.0F) / 2.0F, var5.stepSound.getPitch() * 0.8F);
				this.setEntityDead();
				if(var4) {
					if(this.fullBlockID < 0 || !this.worldObj.setBlockWithNotify(var1, var2, var3, this.fullBlockID)) {
						this.dropItem(var5.idDropped(0, (ItemStack)null, this.worldObj.rand), var5.quantityDropped(this.worldObj.rand));
					}
				} else if(!this.worldObj.canBlockBePlacedAt(this.blockID, var1, var2, var3, true) || !this.worldObj.setBlockWithNotify(var1, var2, var3, this.blockID)) {
					this.dropItem(var5.idDropped(0, (ItemStack)null, this.worldObj.rand), var5.quantityDropped(this.worldObj.rand));
				}
			} else if(this.fallTime > 100) {
				this.dropItem(var5.idDropped(0, (ItemStack)null, this.worldObj.rand), var5.quantityDropped(this.worldObj.rand));
				this.setEntityDead();
			}
		}

	}
}
