package net.minecraft.src;

public class RenderCow extends RenderLiving {
	public RenderCow(ModelBase var1, float var2) {
		super(var1, var2);
	}

	public void renderCow(EntityCow cow, double x, double y, double z, float yaw, float partialTicks) {
		ModelCow model = (ModelCow) this.mainModel;
		int cd = cow.getKickCooldown();
		model.kickProgress = cd < EntityCow.KICK_ANIM_TICKS
				? (cd + partialTicks) / EntityCow.KICK_ANIM_TICKS
				: -1F;
		super.doRenderLiving(cow, x, y, z, yaw, partialTicks);
	}

	public void doRenderLiving(EntityLiving living, double x, double y, double z, float yaw, float partialTicks) {
		this.renderCow((EntityCow) living, x, y, z, yaw, partialTicks);
	}

	public void doRender(Entity var1, double var2, double var4, double var6, float var8, float var9) {
		this.renderCow((EntityCow)var1, var2, var4, var6, var8, var9);
	}
}
