package net.minecraft.src;

class SpawnerClient extends SpawnerAnimals {
	final PlayerControllerSP playerController;

	SpawnerClient(PlayerControllerSP controller, int var2, Class var3, Class[] entities) {
		super(var2, var3, entities);
		this.playerController = controller;
	}

	protected ChunkPosition getRandomSpawningPointInChunk(World world, int cx, int cy) {
		int var4 = cx + world.rand.nextInt(16);
		int var5 = world.rand.nextInt(world.rand.nextInt(120) + 8);
		int var6 = cy + world.rand.nextInt(16);
		return new ChunkPosition(var4, var5, var6);
	}
}
