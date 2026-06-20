package ru.raidmine.standardfabric.client;

import net.fabricmc.api.ClientModInitializer;
import ru.raidmine.standardfabric.StandardFabricMod;

public final class StandardFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        StandardFabricMod.LOGGER.info("Standard Fabric client loaded.");
    }
}
