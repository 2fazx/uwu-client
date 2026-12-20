package dev.uwuclient.oy;

import java.util.ArrayList;
import java.util.List;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Join;
import net.minecraft.class_310;

public final class r {
   private static final List<r.w> PHASES = new ArrayList<>(4);
   private static boolean installed;
   private static boolean betweenTicks;

   private r() {
   }

   public static void register(r.w var0) {
      install();
      PHASES.add(var0);
   }

   public static boolean betweenTicks() {
      return betweenTicks;
   }

   private static void install() {
      if (!installed) {
         installed = true;
         ClientTickEvents.END_CLIENT_TICK.register(r::endTick);
         ClientPlayConnectionEvents.JOIN.register((Join)(var0, var1, var2) -> var2.execute(r::resetConnection));
         ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(var0, var1) -> var1.execute(r::resetConnection));
      }
   }

   private static void endTick(class_310 var0) {
      betweenTicks = true;

      try {
         for (int var1 = 0; var1 < PHASES.size(); var1++) {
            PHASES.get(var1).endTick(var0);
         }
      } finally {
         betweenTicks = false;
      }
   }

   private static void resetConnection() {
      z.releaseAll();

      for (int var0 = 0; var0 < PHASES.size(); var0++) {
         PHASES.get(var0).resetConnection();
      }
   }

   public interface w {
      default void endTick(class_310 var1) {
      }

      default void resetConnection() {
      }
   }
}
