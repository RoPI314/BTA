package net.minecraft.src;

import java.util.Comparator;

public class RenderSorter implements Comparator {
	private EntityPlayer baseEntity;

	public RenderSorter(EntityPlayer var1) {
		this.baseEntity = var1;
	}

	public int doCompare(WorldRenderer a, WorldRenderer b) {
		if(a == b) {
			return 0;
		}

		if(a.isInFrustum != b.isInFrustum) {
			return a.isInFrustum ? 1 : -1;
		}

		int byDistance = Double.compare(b.distanceToEntitySquared(this.baseEntity), a.distanceToEntitySquared(this.baseEntity));
		if(byDistance != 0) {
			return byDistance;
		}

		return Integer.compare(b.chunkIndex, a.chunkIndex);
	}

	public int compare(Object a, Object b) {
		return this.doCompare((WorldRenderer)a, (WorldRenderer)b);
	}
}
