package net.minecraft.src;

import net.minecraft.client.Minecraft;

public class EntityPlayerSP extends EntityPlayer {
	public MovementInput movementInput;
	private Minecraft mc;
	private volatile String pendingSkinUrl;


	public EntityPlayerSP(Minecraft var1, World var2, Session var3) {
		super(var2);
		this.mc = var1;

		if(var3 != null && var3.username != null && var3.username.length() > 0) {
			final String name = var3.username;
			new Thread("Skin resolver") {
				public void run() {
					String url = SkinResolver.resolveSkinUrl(name);
					if(url != null) {
						EntityPlayerSP.this.pendingSkinUrl = url;
					} else {
						System.out.println("No skin found for " + name);
					}
				}
			}.start();
		}

		this.username = var3.username;
	}

	public void updateEntityActionState() {
		super.updateEntityActionState();
		this.moveStrafing = this.movementInput.moveStrafe * this.moveSpeed;
		this.moveForward = this.movementInput.moveForward * this.moveSpeed;
		this.isJumping = this.movementInput.jump && this.health > 4;
	}

	public void onLivingUpdate() {
		String pending = this.pendingSkinUrl;
		if(pending != null) {
			this.pendingSkinUrl = null;
			this.skinUrl = pending;
			System.out.println("Loading texture " + pending);
			this.mc.renderGlobal.obtainEntitySkin(this);
		}

		this.movementInput.updatePlayerMoveState(this);
		if(this.movementInput.sneak && this.ySize < 0.2F) {
			this.ySize = 0.2F;
		}

		super.onLivingUpdate();
	}

	public void resetPlayerKeyState() {
		this.movementInput.resetKeyState();
	}

	public void handleKeyPress(int var1, boolean var2) {
		this.movementInput.checkKeyForMovementInput(var1, var2);
	}

	public void writeEntityToNBT(NBTTagCompound var1) {
		super.writeEntityToNBT(var1);
		var1.setInteger("Score", this.score);
	}

	public void readEntityFromNBT(NBTTagCompound var1) {
		super.readEntityFromNBT(var1);
		this.score = var1.getInteger("Score");
	}

	public void displayGUIChest(IInventory var1) {
		this.mc.displayGuiScreen(new GuiChest(this.inventory, var1));
	}

	public void displayGUIEditSign(TileEntitySign var1) {
		this.mc.displayGuiScreen(new GuiEditSign(var1));
	}

	public void displayWorkbenchGUI() {
		this.mc.displayGuiScreen(new GuiCrafting(this.inventory));
	}

	public void displayGUIFurnace(TileEntityFurnace var1) {
		this.mc.displayGuiScreen(new GuiFurnace(this.inventory, var1));
	}

	public void displayGUIBrickOven(TileEntityBrickOven var1) {
		this.mc.displayGuiScreen(new GuiBrickOven(this.inventory, var1));
	}

	public void attackEntity(Entity entity) {
		int var2 = this.inventory.getDamageVsEntity(entity);
		if(var2 > 0) {
			boolean var3 = entity.attackEntityFrom(this, var2, this.getAttackMessage());
			if(var3) {
				ItemStack var4 = this.getCurrentEquippedItem();
				if(var4 != null && entity instanceof EntityLiving) {
					var4.hitEntity((EntityLiving)entity);
					if(var4.stackSize <= 0) {
						var4.onItemDestroyedByUse(this);
						this.destroyCurrentEquippedItem();
					}
				}
			}
		}

	}

	public void onItemPickup(Entity var1, int var2) {
		this.mc.effectRenderer.addEffect(new EntityPickupFX(this.mc.theWorld, var1, this, -0.5F));
	}

	public int getPlayerArmorValue() {
		return this.inventory.getTotalArmorValue();
	}

	public void interactWithEntity(Entity var1) {
		if(!var1.interact(this)) {
			ItemStack var2 = this.getCurrentEquippedItem();
			if(var2 != null && var1 instanceof EntityLiving) {
				var2.useItemOnEntity((EntityLiving)var1);
				if(var2.stackSize <= 0) {
					var2.onItemDestroyedByUse(this);
					this.destroyCurrentEquippedItem();
				}
			}
		}

	}

	public void sendChatMessage(String var1) {
	}

	public void onPlayerUpdate() {
	}

	public boolean isSneaking() {
		return this.movementInput.sneak;
	}
}
