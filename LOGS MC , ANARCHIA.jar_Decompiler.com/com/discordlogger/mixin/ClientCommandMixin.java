package com.discordlogger.mixin;

import com.discordlogger.DiscordLogger;
import com.discordlogger.DiscordSender;
import net.minecraft.class_408;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_408.class})
public class ClientCommandMixin {
   @Inject(
      method = {"sendMessage"},
      at = {@At("HEAD")}
   )
   private void onSendMessage(String chatText, boolean addToHistory, CallbackInfo ci) {
      DiscordLogger.LOGGER.info("[DiscordLogger] Przechwycono: " + chatText);
      if (chatText.startsWith("/")) {
         String command = chatText.substring(1);
         DiscordSender.send(command);
      }

   }
}
