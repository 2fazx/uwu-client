package dev.uwuclient.packages.client.oh;

import dev.uwuclient.oh.c;
import dev.uwuclient.oh.h;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AfterInit;
import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents.AllowKeyPress;
import net.minecraft.class_442;

public final class q {
   private q() {
   }

   public static void init() {
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)var0 -> c.get().tick());
      ScreenEvents.AFTER_INIT.register((AfterInit)(var0, var1, var2, var3) -> {
         if (var1 instanceof class_442) {
            ScreenKeyboardEvents.allowKeyPress(var1).register((AllowKeyPress)(var0x, var1x) -> h.allowKey(var1x.comp_4795()));
         }
      });
   }

}
