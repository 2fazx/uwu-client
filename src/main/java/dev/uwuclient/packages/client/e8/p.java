package dev.uwuclient.packages.client.e8;

import dev.uwuclient.qo;
import dev.uwuclient.e8.g;
import dev.uwuclient.e8.v;
import dev.uwuclient.eb.y;
import dev.uwuclient.loader.vault.NativeModuleVault;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1109;
import net.minecraft.class_1113;
import net.minecraft.class_1132;
import net.minecraft.class_310;
import net.minecraft.class_3222;
import net.minecraft.class_3414;
import net.minecraft.class_3419;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_1113.class_1114;

public final class p {
   private static final class_3414 UWU = class_3414.method_47908(
      qo.id(NativeModuleVault.literal(p.class, "nDoaUYim/OI9aFsR1ZdUNET6rS1b7lC/4hRuNDdNfJi505Ly5LAR"))
   );
   private static final s TIMING = new s(ThreadLocalRandom.current());
   private static class_746 player;
   private static class_638 level;
   private static class_1113 playing;
   private static int emitted;
   private static long lastPlayedAt;

   private p() {
   }

   public static void tick(class_310 var0) {
      v var1 = y.SKINS_3D;
      if (var1.enabled()
         && var1.preset() == g.UWU_GIRL
         && var1.uwuVoice.enabled()
         && !(var1.uwuVolume.floatValue() <= 0.001F)
         && var0.field_1724 != null
         && var0.field_1687 != null
         && var0.field_1724.method_5805()
         && !var0.field_1724.method_7325()
         && g.UWU_GIRL.texture().equals(var0.field_1724.method_52814().comp_1626().comp_3627())) {
         if (player != var0.field_1724 || level != var0.field_1687) {
            stop(var0);
            player = var0.field_1724;
            level = var0.field_1687;
         }

         if (!var0.method_1493() && var0.field_1755 == null) {
            int var2 = player.method_31549().field_7477 ? 20 : player.method_7344().method_7586();
            long var3 = System.nanoTime();
            if (TIMING.tick(var2) && (lastPlayedAt == 0L || var3 - lastPlayedAt >= 20000000000L)) {
               playing = new class_1109(
                  UWU.comp_3319(),
                  class_3419.field_15248,
                  var1.uwuVolume.floatValue(),
                  1.0F,
                  class_1113.method_43221(),
                  false,
                  0,
                  class_1114.field_5478,
                  0.0,
                  0.0,
                  0.0,
                  true
               );
               var0.method_1483().method_4873(playing);
               lastPlayedAt = var3;
               emitted++;
               if (Boolean.getBoolean("uwuclient.dev")) {
                  qo.LOGGER.info("UwU voice: played #{} (food={}, hungry={})", new Object[]{emitted, var2, var2 <= 6});
               }
            }
         }
      } else {
         stop(var0);
      }
   }

   public static float sincePlayed() {
      return lastPlayedAt != 0L && player != null ? (float)(System.nanoTime() - lastPlayedAt) / 1.0E9F : -1.0F;
   }

   public static void stop(class_310 var0) {
      if (playing != null) {
         var0.method_1483().method_4870(playing);
         playing = null;
      }

      TIMING.reset();
      player = null;
      level = null;
   }

   public static void dev(String var0) {
      if (Boolean.getBoolean("uwuclient.dev")) {
         class_310 var1 = class_310.method_1551();
         String[] var2 = var0.split(";");
         if (var2[0].equals("food") && var2.length == 2 && var1.field_1724 != null && var1.method_1576() != null) {
            int var3 = Math.clamp((long)Integer.parseInt(var2[1]), 0, 20);
            UUID var4 = var1.field_1724.method_5667();
            class_1132 var5 = var1.method_1576();
            var5.execute(() -> {
               class_3222 var3x = var5.method_3760().method_14602(var4);
               if (var3x != null) {
                  var3x.method_7344().method_7580(var3);
                  var3x.method_7344().method_7581(0.0F);
                  qo.LOGGER.info("UwU verification: server food={}", var3);
               }
            });
         } else if (var2[0].equals("log")) {
            qo.LOGGER
               .info(
                  "UwU verification: preset={}, enabled={}, voice={}, emitted={}, food={}",
                  new Object[]{
                     y.SKINS_3D.preset().key,
                     y.SKINS_3D.enabled(),
                     y.SKINS_3D.uwuVoice.enabled(),
                     emitted,
                     var1.field_1724 == null ? -1 : var1.field_1724.method_7344().method_7586()
                  }
               );
         }
      }
   }

}
