package dev.uwuclient.el;

import dev.uwuclient.eb.y;
import dev.uwuclient.loader.api.winter.B1;
import dev.uwuclient.o.d;
import dev.uwuclient.stream.S2354;
import net.minecraft.class_310;
import net.minecraft.class_4234;
import net.minecraft.class_1140.class_11518;

public final class s {
   private static final float FADE_IN = 0.9F;
   private static final float FADE_OUT = 0.7F;
   private static q stream;
   private static e sound;
   private static float fade;
   private static int waitTicks;
   private static int musicTicks;
   private static long tunedAt;
   private static final float[] SAMPLES = new float[1024];

   private s() {
   }

   private static c module() {
      return y.CHRISTMAS_RADIO;
   }

   public static void tick(class_310 var0) {
      c var1 = module();
      boolean var2 = B1.m0(var1);
      boolean var3 = false;
      if (var2 && var1.yieldToMusic.enabled()) {
         dev.uwuclient.e.q var4 = dev.uwuclient.e.q.get();
         var4.keepAlive(false);
         var4.frame();
         boolean var5 = var4.live().track() != null && var4.live().playing();
         musicTicks = var5 ? Math.min(musicTicks + 1, 40) : Math.max(musicTicks - 1, 0);
         var3 = musicTicks >= 20;
      } else {
         musicTicks = 0;
      }

      boolean var12 = var2 && S2354.get().muting();
      boolean var13 = var2 && !var3 && !var12;
      n var6 = var1.current();
      if (var13 && (stream == null || stream.station != var6)) {
         if (stream != null) {
            stopSound(var0);
            stream.close();
         }

         stream = new q(var6);
         stream.start();
         tunedAt = System.nanoTime();
         waitTicks = 0;
         fade = 0.0F;
      }

      if (!var13) {
         fade = Math.max(0.0F, fade - 0.071428575F);
      } else if (sound != null) {
         fade = Math.min(1.0F, fade + 0.05555556F);
      }

      if (var13 || !(fade <= 0.0F) && sound != null) {
         q var7 = stream;
         if (var7 != null) {
            if (sound != null && (!var0.method_1483().method_4877(sound) || sound.format != var7.format())) {
               stopSound(var0);
            }

            if (sound == null && var13 && --waitTicks <= 0 && var7.state() == q.p.LIVE) {
               float var8 = var7.buffered();
               boolean var9 = System.nanoTime() - tunedAt > 7000000000L;
               if (var8 >= 3.5F || var8 >= 1.0F && var9) {
                  class_4234 var10 = var7.open();
                  if (var10 != null) {
                     e var11 = new e(var10, var7.format(), 0.0F);
                     if (var0.method_1483().method_4873(var11) == class_11518.field_60956) {
                        waitTicks = 40;
                     } else {
                        sound = var11;
                     }
                  }
               }
            }

            if (sound != null) {
               float var14 = fade * fade * (3.0F - 2.0F * fade);
               sound.volume = var1.volume.floatValue() * var14;
            }
         }
      } else {
         fade = 0.0F;
         stopSound(var0);
         if (stream != null) {
            stream.close();
            stream = null;
         }
      }
   }

   private static void stopSound(class_310 var0) {
      e var1 = sound;
      sound = null;
      if (var1 != null) {
         var1.stop();
         var0.method_1483().method_4870(var1);
      }
   }

   public static boolean playing() {
      return sound != null && fade > 0.0F;
   }

   public static void onKey(int var0) {
      c var1 = module();
      if (B1.m0(var1)) {
         int var2 = var1.nextKey.matches(var0) ? 1 : (var1.previousKey.matches(var0) ? -1 : 0);
         if (var2 != 0) {
            var1.step(var2);
            if (!var1.cardShown()) {
               d.push(var1.name(), var1.current().name(), "radio", true);
            }
         }
      }
   }

   static s.m status() {
      q var0 = stream;
      if (!B1.m0(module())) {
         return s.m.OFF;
      } else if (S2354.get().muting()) {
         return s.m.MUTED;
      } else if (var0 == null) {
         return musicTicks >= 20 ? s.m.WAITING : s.m.TUNING;
      } else {
         return switch (var0.state()) {
            case FAILED -> s.m.UNAVAILABLE;
            case RECONNECTING -> s.m.RECONNECTING;
            case CONNECTING -> s.m.TUNING;
            case LIVE -> sound != null ? s.m.PLAYING : (musicTicks >= 20 ? s.m.WAITING : s.m.TUNING);
         };
      }
   }

   static String title() {
      q var0 = stream;
      return var0 == null ? "" : var0.title();
   }

   static boolean bands(v var0, float[] var1, float var2) {
      q var3 = stream;
      if (var3 != null && sound != null && var3.heard(SAMPLES)) {
         var0.bands(SAMPLES, var3.rate(), var1, var2);
         float var4 = fade * fade * (3.0F - 2.0F * fade);

         for (int var5 = 0; var5 < var1.length; var5++) {
            var1[var5] *= var4;
         }

         return true;
      } else {
         return false;
      }
   }

   static float fade() {
      return fade;
   }

   static enum m {
      OFF,
      TUNING,
      PLAYING,
      WAITING,
      MUTED,
      RECONNECTING,
      UNAVAILABLE;
   }
}
