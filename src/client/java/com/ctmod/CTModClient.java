package com.ctmod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.minecraft.client.particle.EndRodParticle;
import net.minecraft.client.particle.Particle;

public class CTModClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {


		//партиклы в клиенте
		ParticleFactoryRegistry.getInstance().register(CTMod.SPARKLE_PARTICLE, EndRodParticle.Factory::new);
	}
}