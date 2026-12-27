package net.minecraft.src;

import java.util.List;

public class EntityPlayer extends EntityLiving {
	public InventoryPlayer inventory = new InventoryPlayer(this);
	public byte unusedMiningCooldown = 0;
	public int score = 0;
	public float prevCameraYaw;
	public float cameraYaw;
	public boolean isSwinging = false;
	public int swingProgressInt = 0;
	public String username;
	public String deathMessage;
	private int damageRemainder = 0;
	private int gloomTick = 0;

	public EntityPlayer(World var1) {
		super(var1);
		this.yOffset = 1.62F;
		this.setLocationAndAngles((double)var1.spawnX + 0.5D, (double)(var1.spawnY + 1), (double)var1.spawnZ + 0.5D, 0.0F, 0.0F);
		this.health = 20;
		this.entityType = "humanoid";
		this.unusedRotation = 180.0F;
		this.fireResistance = 20;
		this.texture = "/char.png";
	}

	private void handleGloom() {
		++this.gloomTick;
		if(this.gloomTick == 20) {
			this.gloomTick = 0;
			this.attackEntityFrom((Entity)null, 2, "%s succumbed to the darkness");
			if (this.dead && !this.worldObj.multiplayerWorld) this.worldObj.playSoundEffect(this.posX, this.posY, this.posZ, "ambient.cave.cave", 0.7F, 0.8F + this.rand.nextFloat() * 0.2F);
		}
	}

	private void handleMovementModifiers() {
		float var1 = 1.0F;
		if(this.health <= 10) {
			var1 -= 0.8F;
			var1 += (float)this.health / 10.0F * 0.6F;
		}

		var1 *= this.isInFoliage() ? 0.7F : 1.0F;
		this.moveSpeed = var1;
		this.jumpFactor = this.health > 4 ? 1.0F : 0.0F;
	}

	public void updateRidden() {
		super.updateRidden();
		this.prevCameraYaw = this.cameraYaw;
		this.cameraYaw = 0.0F;
	}

	public void preparePlayerToSpawn() {
		this.yOffset = 1.62F;
		this.setSize(0.6F, 1.8F);
		super.preparePlayerToSpawn();
		this.health = 20;
		this.deathTime = 0;
		this.deathMessage = null;
	}

	protected void updateEntityActionState() {
		if(this.isSwinging) {
			++this.swingProgressInt;
			if(this.swingProgressInt == 8) {
				this.swingProgressInt = 0;
				this.isSwinging = false;
			}
		} else {
			this.swingProgressInt = 0;
		}

		this.swingProgress = (float)this.swingProgressInt / 8.0F;
	}

	public void onLivingUpdate() {
		if(this.worldObj.difficultySetting == 0 && this.health < 20 && this.ticksExisted % 20 * 4 == 0) {
			this.heal(1);
		}

		this.inventory.decrementAnimations();
		this.prevCameraYaw = this.cameraYaw;
		super.onLivingUpdate();
		float var1 = MathHelper.sqrt_double(this.motionX * this.motionX + this.motionZ * this.motionZ);
		float var2 = (float)Math.atan(-this.motionY * (double)0.2F) * 15.0F;
		if(var1 > 0.1F) {
			var1 = 0.1F;
		}

		if(!this.onGround || this.health <= 0) {
			var1 = 0.0F;
		}

		if(this.onGround || this.health <= 0) {
			var2 = 0.0F;
		}

		this.cameraYaw += (var1 - this.cameraYaw) * 0.4F;
		this.cameraPitch += (var2 - this.cameraPitch) * 0.8F;
		int var4;
		if(this.health > 0) {
			List var3 = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(1.0D, 0.0D, 1.0D));
			if(var3 != null) {
				for(var4 = 0; var4 < var3.size(); ++var4) {
					this.collideWithPlayer((Entity)var3.get(var4));
				}
			}
		}

		int bx = MathHelper.floor_double(this.posX);
		int by = MathHelper.floor_double(this.boundingBox.minY + 0.1D);
		int bz = MathHelper.floor_double(this.posZ);

		int lightValue = this.worldObj.getBlockLightValue(bx, by, bz);
		if(lightValue == 0 && !this.worldObj.isBlockNormalCube(bx, by, bz)) {
			this.handleGloom();
		} else {
			this.gloomTick = 0;
		}

		this.handleMovementModifiers();
	}

	private void collideWithPlayer(Entity var1) {
		var1.onCollideWithPlayer(this);
	}

	public int getScore() {
		return this.score;
	}

	public void onDeath(Entity var1) {
		this.setSize(0.2F, 0.2F);
		this.setPosition(this.posX, this.posY, this.posZ);
		this.motionY = (double)0.1F;
		if(this.username.equals("Notch")) {
			this.dropPlayerItemWithRandomChoice(new ItemStack(Item.appleRed, 1), true);
		}

		// teehee
		if(this.username.equals("RoPIIsBest")) {
			this.dropPlayerItemWithRandomChoice(new ItemStack(Block.sponge, 1), true);
		}
		if(this.username.equals("cherritrg")) {
			this.dropPlayerItemWithRandomChoice(new ItemStack(Item.goldDust, 1), true);
		}

		this.inventory.dropAllItems();
		if(var1 != null) {
			this.motionX = (double)(-MathHelper.cos((this.attackedAtYaw + this.rotationYaw) * (float)Math.PI / 180.0F) * 0.1F);
			this.motionZ = (double)(-MathHelper.sin((this.attackedAtYaw + this.rotationYaw) * (float)Math.PI / 180.0F) * 0.1F);
		} else {
			this.motionX = this.motionZ = 0.0D;
		}

		this.yOffset = 0.1F;
	}

	public void addToPlayerScore(Entity var1, int var2) {
		this.score += var2;
	}

	public void dropPlayerItem(ItemStack var1) {
		this.dropPlayerItemWithRandomChoice(var1, false);
	}

	public void dropPlayerItemWithRandomChoice(ItemStack var1, boolean var2) {
		if(var1 != null) {
			EntityItem var3 = new EntityItem(this.worldObj, this.posX, this.posY - (double)0.3F + (double)this.getEyeHeight(), this.posZ, var1);
			var3.delayBeforeCanPickup = 40;
			float var4 = 0.1F;
			float var5;
			if(var2) {
				var5 = this.rand.nextFloat() * 0.5F;
				float var6 = this.rand.nextFloat() * (float)Math.PI * 2.0F;
				var3.motionX = (double)(-MathHelper.sin(var6) * var5);
				var3.motionZ = (double)(MathHelper.cos(var6) * var5);
				var3.motionY = (double)0.2F;
			} else {
				var4 = 0.3F;
				var3.motionX = (double)(-MathHelper.sin(this.rotationYaw / 180.0F * (float)Math.PI) * MathHelper.cos(this.rotationPitch / 180.0F * (float)Math.PI) * var4);
				var3.motionZ = (double)(MathHelper.cos(this.rotationYaw / 180.0F * (float)Math.PI) * MathHelper.cos(this.rotationPitch / 180.0F * (float)Math.PI) * var4);
				var3.motionY = (double)(-MathHelper.sin(this.rotationPitch / 180.0F * (float)Math.PI) * var4 + 0.1F);
				var4 = 0.02F;
				var5 = this.rand.nextFloat() * (float)Math.PI * 2.0F;
				var4 *= this.rand.nextFloat();
				var3.motionX += Math.cos((double)var5) * (double)var4;
				var3.motionY += (double)((this.rand.nextFloat() - this.rand.nextFloat()) * 0.1F);
				var3.motionZ += Math.sin((double)var5) * (double)var4;
			}

			this.joinEntityItemWithWorld(var3);
		}

	}

	protected void joinEntityItemWithWorld(EntityItem var1) {
		this.worldObj.spawnEntityInWorld(var1);
	}

	public float getCurrentPlayerStrVsBlock(Block var1) {
		float var2 = this.inventory.getStrVsBlock(var1);
		if(this.isInsideOfMaterial(Material.water)) {
			var2 /= 5.0F;
		}

		if(!this.onGround) {
			var2 /= 5.0F;
		}

		return var2;
	}

	public boolean canHarvestBlock(Block var1) {
		return this.inventory.canHarvestBlock(var1);
	}

	public void readEntityFromNBT(NBTTagCompound NBT) {
		super.readEntityFromNBT(NBT);
		this.deathMessage = NBT.hasKey("DeathMessage") ? NBT.getString("DeathMessage") : "Placeholder death message!";

		NBTTagList var2 = NBT.getTagList("Inventory");
		this.inventory.readFromNBT(var2);
	}

	public void writeEntityToNBT(NBTTagCompound NBT) {
		super.writeEntityToNBT(NBT);
		NBT.setString("DeathMessage", this.deathMessage != null ? this.deathMessage : "Placeholder death message!");
		NBT.setTag("Inventory", this.inventory.writeToNBT(new NBTTagList()));
	}

	public void displayGUIChest(IInventory var1) {
	}

	public void displayWorkbenchGUI() {
	}

	public void onItemPickup(Entity var1, int var2) {
	}

	protected float getEyeHeight() {
		return 0.12F;
	}

	public boolean attackEntityFrom(Entity attacker, int damage, String deathMessage) {
		// /kill ignores armor and invulnerability frames
		if(damage >= 1000000) {
			return super.attackEntityFrom(attacker, damage, deathMessage);
		}

		this.entityAge = 0;
		if(this.health <= 0) {
			return false;
		} else if((float)this.heartsLife > (float)this.heartsHalvesLife / 2.0F) {
			return false;
		} else {
			if(attacker instanceof EntityMob || attacker instanceof EntityArrow) {
				if(this.worldObj.difficultySetting == 0) {
					damage = 0;
				}

				if(this.worldObj.difficultySetting == 1) {
					damage = damage / 3 + 1;
				}

				if(this.worldObj.difficultySetting == 3) {
					damage = damage * 3 / 2;
				}
			}

			int var3 = 25 - this.inventory.getTotalArmorValue();
			int var4 = damage * var3 + this.damageRemainder;
			this.inventory.damageArmor(damage);
			damage = var4 / 25;
			this.damageRemainder = var4 % 25;
			return damage == 0 ? false : super.attackEntityFrom(attacker, damage, deathMessage);
		}
	}

	public void displayGUIFurnace(TileEntityFurnace var1) {
	}

	public void displayGUIBrickOven(TileEntityBrickOven var1) {
	}

	public void displayGUIEditSign(TileEntitySign var1) {
	}

	public void interactWithEntity(Entity var1) {
	}

	public ItemStack getCurrentEquippedItem() {
		return this.inventory.getCurrentItem();
	}

	public void destroyCurrentEquippedItem() {
		this.inventory.setInventorySlotContents(this.inventory.currentItem, (ItemStack)null);
	}

	public double getYOffset() {
		return (double)(this.yOffset - 0.5F);
	}

	public String getDeathMessage() {
		return this.deathMessage != null ? this.deathMessage : "Placeholder death message!";
	}

	public String getFormattedDeathMessage() {
		String var1 = this.getDeathMessage();
		return String.format(var1, new Object[]{this.username});
	}

	public String getAttackMessage() {
		return "%s was slain by " + this.username;
	}

	public void setDeathMessage(String var1) {
		this.deathMessage = var1;
	}

	public short getHealthStatus() {
		if (this.health <= 0)  return 6;
		if (this.health <= 2)  return 5;
		if (this.health <= 4)  return 4;
		if (this.health <= 6)  return 3;
		if (this.health <= 8)  return 2;
		if (this.health <= 10) return 1;
		return 0;
	}

	public String getHealthStatusString() {
		switch (this.getHealthStatus()) {
			case 1: return "Hurt";
			case 2: return "Injured";
			case 3: return "Wounded";
			case 4: return "Crippled";
			case 5: return "Dying";
			default: return "";
		}
	}

	public void swingItem() {
		this.swingProgressInt = -1;
		this.isSwinging = true;
	}
}
