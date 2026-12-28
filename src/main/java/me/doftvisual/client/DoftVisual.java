package me.doftvisual.client;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DoftVisual implements ClientModInitializer {

    public static final Logger LOGGER =
            LoggerFactory.getLogger("DoftVisual");

    @Override
    public void onInitializeClient() {
        LOGGER.info("DoftVisual loaded successfully!");
    }
}
