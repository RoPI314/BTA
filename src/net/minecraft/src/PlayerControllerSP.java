package net.minecraft.src;

import net.minecraft.client.Minecraft;
import org.lwjgl.Sys;
import org.lwjgl.input.Keyboard;

public class PlayerControllerSP extends PlayerController {
	private int curBlockX = -1;
	private int curBlockY = -1;
	private int curBlockZ = -1;
	private float curBlockDamage = 0.0F;
	private float prevBlockDamage = 0.0F;
	private float blockDestroySoundCounter = 0.0F;
	private int blockHitWait = 0;
	private SpawnerAnimals monsterSpawner = new SpawnerClient(this, 200, IMobs.class, new Class[]{EntityZombie.class, EntitySkeleton.class, EntityCreeper.class, EntitySpider.class, EntitySlime.class});
	private SpawnerAnimals animalSpawner = new SpawnerAnimals(15, EntityAnimal.class, new Class[]{EntitySheep.class, EntityPig.class, EntityCow.class, EntityChicken.class});

	public PlayerControllerSP(Minecraft var1) {
		super(var1);
	}

	public void flipPlayer(EntityPlayer var1) {
		var1.rotationYaw = -180.0F;
	}

	public boolean sendBlockRemoved(int var1, int var2, int var3, int var4) {
		int var5 = this.mc.theWorld.getBlockId(var1, var2, var3);
		int var6 = this.mc.theWorld.getBlockMetadata(var1, var2, var3);
		boolean var7 = super.sendBlockRemoved(var1, var2, var3, var4);
		ItemStack var8 = this.mc.thePlayer.getCurrentEquippedItem();
		boolean var9 = this.mc.thePlayer.canHarvestBlock(Block.blocksList[var5]);
		if(var8 != null) {
			var8.onDestroyBlock(var5, var1, var2, var3);
			if(var8.stackSize == 0) {
				var8.onItemDestroyedByUse(this.mc.thePlayer);
				this.mc.thePlayer.destroyCurrentEquippedItem();
			}
		}

		if(var7 && var9) {
			Block.blocksList[var5].harvestBlock(this.mc.theWorld, var8, var1, var2, var3, var6, var4);
		}

		return var7;
	}

	public void clickBlock(int x, int y, int z, int var4) {
		int blockID = this.mc.theWorld.getBlockId(x, y, z);
		int metadata = this.mc.theWorld.getBlockMetadata(x, y, z);
		if(blockID > 0 && this.curBlockDamage == 0.0F) {
			Block.blocksList[blockID].onBlockClicked(this.mc.theWorld, x, y, z, this.mc.thePlayer);
		}

		if(blockID > 0 && Block.blocksList[blockID].blockStrength(this.mc.thePlayer, metadata) >= 1.0F) {
			this.sendBlockRemoved(x, y, z, var4);
		}

	}

	public void resetBlockRemoving() {
		this.curBlockDamage = 0.0F;
		this.blockHitWait = 0;
	}

	public void sendBlockRemoving(int x, int y, int z, int var4) {
		if(this.blockHitWait > 0) {
			--this.blockHitWait;
		} else if(x == this.curBlockX && y == this.curBlockY && z == this.curBlockZ) {
			int var5 = this.mc.theWorld.getBlockId(x, y, z);
			if(var5 == 0) {
				return;
			}

			Block block = Block.blocksList[var5];
			int metadata = this.mc.theWorld.getBlockMetadata(x, y, z);
			this.curBlockDamage += block.blockStrength(this.mc.thePlayer, metadata);
			if(this.blockDestroySoundCounter % 4.0F == 0.0F && block != null) {
				this.mc.sndManager.playSound(block.stepSound.getStepSound(), (float)x + 0.5F, (float)y + 0.5F, (float)z + 0.5F, (block.stepSound.getVolume() + 1.0F) / 8.0F, block.stepSound.getPitch() * 0.5F);
			}

			++this.blockDestroySoundCounter;
			if(this.curBlockDamage >= 1.0F) {
				this.sendBlockRemoved(x, y, z, var4);
				this.curBlockDamage = 0.0F;
				this.prevBlockDamage = 0.0F;
				this.blockDestroySoundCounter = 0.0F;
				this.blockHitWait = 5;
			}
		} else {
			this.curBlockDamage = 0.0F;
			this.prevBlockDamage = 0.0F;
			this.blockDestroySoundCounter = 0.0F;
			this.curBlockX = x;
			this.curBlockY = y;
			this.curBlockZ = z;
		}

	}

	public void setPartialTime(float var1) {
		if(this.curBlockDamage <= 0.0F) {
			this.mc.ingameGUI.damageGuiPartialTime = 0.0F;
			this.mc.renderGlobal.damagePartialTime = 0.0F;
		} else {
			float var2 = this.prevBlockDamage + (this.curBlockDamage - this.prevBlockDamage) * var1;
			this.mc.ingameGUI.damageGuiPartialTime = var2;
			this.mc.renderGlobal.damagePartialTime = var2;
		}

	}

	public float getBlockReachDistance() {
		return 4.0F;
	}

	public void onWorldChange(World var1) {
		super.onWorldChange(var1);
	}

	public void onUpdate() {
		this.prevBlockDamage = this.curBlockDamage;
		this.monsterSpawner.onUpdate(this.mc.theWorld);
		this.animalSpawner.onUpdate(this.mc.theWorld);
		this.mc.sndManager.playRandomMusicIfReady();
	}
}
