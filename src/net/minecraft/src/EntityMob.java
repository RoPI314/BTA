package net.minecraft.src;

public class EntityMob extends EntityCreature implements IMobs {
	protected int attackStrength = 2;
	protected double viewRange = 16.0D;

	public EntityMob(World var1) {
		super(var1);
		this.health = 20;
	}

	public void onLivingUpdate() {
		float brightness = this.getBrightness(1.0F);
		if(brightness > 0.5F) {
			this.entityAge += 2;
		}

		// view range doubles during bloodmoons
		this.viewRange = this.shouldGetBloodmoonBuffs() ? 32.0D : 16.0D;

		super.onLivingUpdate();
	}

	public void onUpdate() {
		super.onUpdate();
		if(this.worldObj.difficultySetting == 0) {
			this.setEntityDead();
		}
	}

	protected Entity findPlayerToAttack() {
		EntityPlayer var1 = this.worldObj.getClosestPlayerToEntity(this, viewRange, true);
		return var1 != null && this.canEntityBeSeen(var1) ? var1 : null;
	}

	public boolean attackEntityFrom(Entity attacker, int damage) {
		return this.attackEntityFrom(attacker, damage, (String)null);
	}

	public boolean attackEntityFrom(Entity attacker, int damage, String deathMessage) {
		if(super.attackEntityFrom(attacker, damage, deathMessage)) {
			if(this.riddenByEntity != attacker && this.ridingEntity != attacker && attacker != this) {
				this.entityToAttack = attacker;
			}

			return true;
		} else {
			return false;
		}
	}

	// should i get the bloodmoon buffs?
	protected boolean shouldGetBloodmoonBuffs() {
		boolean isNight = !this.worldObj.isDaytime();
		return this.worldObj.isBloodmoon && isNight;
	}

	protected float damageFactor() {
		boolean shouldBuff = this.shouldGetBloodmoonBuffs(); // only buff during bloodmoons!
		return shouldBuff ? 1.5F : 1.0F; // 50% damage buff
	}

	protected void attackEntity(Entity entity, float var2) {
		if((double)var2 < 2.5D && entity.boundingBox.maxY > this.boundingBox.minY && entity.boundingBox.minY < this.boundingBox.maxY) {
			this.attackTime = 20;

			int damage = MathHelper.floor_float(this.attackStrength * this.damageFactor());
			entity.attackEntityFrom(this, damage, this.getAttackMessage());
		}

	}

	protected float getBlockPathWeight(int var1, int var2, int var3) {
		return 0.5F - this.worldObj.getBrightness(var1, var2, var3);
	}

	public void writeEntityToNBT(NBTTagCompound var1) {
		super.writeEntityToNBT(var1);
	}

	public void readEntityFromNBT(NBTTagCompound NBT) {
		super.readEntityFromNBT(NBT);
	}

	public boolean getCanSpawnHere() {
		int var1 = MathHelper.floor_double(this.posX);
		int var2 = MathHelper.floor_double(this.boundingBox.minY);
		int var3 = MathHelper.floor_double(this.posZ);
		if(this.worldObj.getSavedLightValue(EnumSkyBlock.Sky, var1, var2, var3) > this.rand.nextInt(32)) {
			return false;
		} else {
			int var4 = this.worldObj.getBlockLightValue(var1, var2, var3);
			return var4 <= this.rand.nextInt(8) && super.getCanSpawnHere();
		}
	}
}
