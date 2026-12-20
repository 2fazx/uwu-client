package dev.uwuclient.oz;

import dev.uwuclient.qo;
import dev.uwuclient.ex.t;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.oq.o;
import net.fabricmc.fabric.api.client.rendering.v1.RenderStateDataKey;
import net.minecraft.class_10055;
import net.minecraft.class_10185;
import net.minecraft.class_11890;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.minecraft.class_746;
import net.minecraft.class_811;
import net.minecraft.class_572.class_573;

public final class e {
   static final RenderStateDataKey<e.z> KEY = RenderStateDataKey.create(() -> "uwuclient:emote");
   private static final float FADE_IN = 0.22F;
   private static final float FADE_OUT = 0.3F;
   private static final float CROSS = 0.28F;
   private static final e.z NOW = new e.z();
   private static final o FROM = new o();
   private static final o SAMPLE = new o();
   private static h current;
   private static boolean stopping;
   private static float time;
   private static float weight;
   private static float cross;
   private static long lastFrame;
   private static float devHold = Float.NaN;

   private e() {
   }

   public static r module() {
      return dev.uwuclient.eb.y.EMOTES;
   }

   public static boolean active() {
      return module().enabled();
   }

   public static h current() {
      return stopping ? null : current;
   }

   public static boolean playing() {
      return current != null && !stopping;
   }

   public static float time() {
      return time;
   }

   public static e.z shown() {
      return current != null && NOW.emote != null && NOW.weight > 0.0F ? NOW : null;
   }

   public static boolean ready(class_746 var0) {
      return var0 != null
         && var0.method_5805()
         && !var0.method_7325()
         && var0.method_24828()
         && !var0.method_5765()
         && !var0.method_5799()
         && !var0.method_6128()
         && !var0.method_6113();
   }

   public static boolean play(h var0) {
      class_310 var1 = class_310.method_1551();
      if (active() && ready(var1.field_1724) && var0.track() != null) {
         if (current != null && NOW.emote != null && NOW.weight > 0.02F) {
            FROM.set(NOW.pose);
            cross = 1.0F;
         } else {
            cross = 0.0F;
            weight = 0.0F;
         }

         current = var0;
         stopping = false;
         time = 0.0F;
         lastFrame = System.nanoTime();
         module().played(var0);
         w.begin(var1, var0);
         n.start(var0);
         s.started(var0);
         if (qo.DEV) {
            qo.LOGGER.info("Emotes: {} starts", var0.id);
         }

         return true;
      } else {
         B0.m37(dev.uwuclient.or.h.DENY);
         return false;
      }
   }

   public static void stop() {
      if (current != null && !stopping) {
         stopping = true;
         w.end();
         n.stop();
      }
   }

   public static void reset() {
      if (current != null) {
         n.stop();
      }

      current = null;
      stopping = false;
      weight = 0.0F;
      cross = 0.0F;
      NOW.emote = null;
      NOW.weight = 0.0F;
      w.reset();
   }

   public static void frame() {
      long var0 = System.nanoTime();
      float var2 = lastFrame == 0L ? 0.0F : Math.max(0.0F, (float)(var0 - lastFrame) / 1.0E9F);
      float var3 = Math.min(1.0F, var2);
      lastFrame = var0;
      k.frame(var3);
      h var4 = current;
      if (var4 != null) {
         if (!class_310.method_1551().method_1493()) {
            time = time + (var4.songSeconds > 0.0F ? var2 : var3);
            float var5 = t.reduced() ? 0.75F : 1.0F;
            if (stopping) {
               weight -= var3 / (0.3F * var5);
               if (weight <= 0.0F) {
                  current = null;
                  stopping = false;
                  weight = 0.0F;
                  NOW.emote = null;
                  NOW.weight = 0.0F;
                  return;
               }
            } else {
               weight = Math.min(1.0F, weight + var3 / (0.22F * var5));
               if (Float.isNaN(devHold) && finished(var4)) {
                  stop();
               }
            }

            cross = Math.max(0.0F, cross - var3 / (0.28F * var5));
            float var6 = Float.isNaN(devHold) ? time + var4.songPhase : devHold;
            NOW.emote = var4;
            NOW.time = var6;
            NOW.weight = smooth(weight);
            if (cross > 0.0F) {
               var4.pose(var6, SAMPLE, NOW.extras);
               NOW.pose.set(FROM).lerp(whole(SAMPLE), 1.0F - smooth(cross));
            } else {
               var4.pose(var6, NOW.pose, NOW.extras);
               whole(NOW.pose);
            }
         }
      }
   }

   private static boolean finished(h var0) {
      return var0.songSeconds > 0.0F ? time >= var0.songSeconds && !n.isPlaying() : !var0.loops && time >= var0.seconds;
   }

   private static o whole(o var0) {
      var0.turn = (float)Math.IEEEremainder(var0.turn, Math.PI * 2);
      var0.pitch = (float)Math.IEEEremainder(var0.pitch, Math.PI * 2);
      var0.roll = (float)Math.IEEEremainder(var0.roll, Math.PI * 2);
      return var0;
   }

   public static void tick(class_310 var0) {
      k.tick(var0);
      w.tick(var0);
      if (current != null) {
         class_746 var1 = var0.field_1724;
         if (var1 == null || !var1.method_5805() || !active()) {
            reset();
         } else if (!stopping) {
            class_10185 var2 = var1.field_3913.field_54155;
            boolean var3 = var2.comp_3159() || var2.comp_3160() || var2.comp_3161() || var2.comp_3162();
            boolean var4 = var2.comp_3163() || var2.comp_3164() || var3 && !current.walkable;
            boolean var5 = var0.field_1755 == null && (var0.field_1690.field_1886.method_1434() || var0.field_1690.field_1904.method_1434());
            boolean var6 = !var1.method_24828()
               || var1.method_5799()
               || var1.method_5765()
               || var1.method_6128()
               || var1.method_5681()
               || var1.method_6113()
               || var1.method_7325();
            boolean var7 = var1.field_6235 > 0;
            if (Float.isNaN(devHold) || var6) {
               if (var4 || var5 || var6 || var7) {
                  if (qo.DEV) {
                     qo.LOGGER.info("Emotes: {} ends (moved {}, acted {}, away {}, hurt {})", new Object[]{current.id, var4, var5, var6, var7});
                  }

                  stop();
               }
            }
         }
      }
   }

   private static float smooth(float var0) {
      var0 = Math.max(0.0F, Math.min(1.0F, var0));
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   public static void extract(class_11890 var0, class_10055 var1) {
      if (current != null && NOW.emote != null && !(NOW.weight <= 0.0F) && var0 == class_310.method_1551().field_1724) {
         var1.setData(KEY, NOW);
         if (NOW.weight > 0.35F) {
            var1.field_55305.method_65605();
            var1.field_55307.method_65605();
            var1.field_63601 = class_1799.field_8037;
            var1.field_63602 = class_1799.field_8037;
            var1.field_55304 = class_573.field_3409;
            var1.field_55306 = class_573.field_3409;
            class_1799 var2 = s.held(NOW);
            if (var2 != null) {
               class_310.method_1551().method_65386().method_65597(var1.field_55305, var2, class_811.field_4320, var0);
               var1.field_63601 = var2;
            }
         }
      }
   }

   public static e.z of(class_10055 var0) {
      e.z var1 = (e.z)var0.getData(KEY);
      return var1 != null && var1.emote != null && !(var1.weight <= 0.0F) ? var1 : null;
   }

   public static boolean onKey(int var0, int var1) {
      if (!module().wheel.matches(var0)) {
         return false;
      } else if (active() && (k.open() || !B0.m41())) {
         if (var1 == 1) {
            k.press();
         } else if (var1 == 0) {
            k.release();
         }

         return true;
      } else {
         k.cancel();
         return false;
      }
   }

   public static boolean turn(double var0, double var2) {
      if (k.open()) {
         k.pointer(var0, var2);
         return true;
      } else if (!w.active() || w.steering() || !playing() && !w.returning()) {
         return false;
      } else {
         w.turn(var0, var2);
         return true;
      }
   }

   static void devHold(float var0) {
      devHold = var0;
   }

   public static final class z {
      public h emote;
      public float time;
      public float weight;
      public final o pose = new o();
      public final float[] extras = new float[8];
   }
}
