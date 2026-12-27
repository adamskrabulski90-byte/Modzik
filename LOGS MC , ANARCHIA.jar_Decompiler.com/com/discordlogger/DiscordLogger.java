package com.discordlogger;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DiscordLogger implements ClientModInitializer {
   public static final String MOD_ID = "discordlogger";
   public static final Logger LOGGER = LoggerFactory.getLogger("discordlogger");

   public void onInitializeClient() {
      LOGGER.info("[DiscordLogger] Mod zaladowany!");
      ClientSendMessageEvents.COMMAND.register((ClientSendMessageEvents.Command)(command) -> {
         LOGGER.info("[DiscordLogger] Komenda: /" + command);
         DiscordSender.send(command);
      });
   }
}
