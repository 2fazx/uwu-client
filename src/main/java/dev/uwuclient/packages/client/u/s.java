package dev.uwuclient.packages.client.u;

import dev.uwuclient.qo;
import dev.uwuclient.u.q;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1109;
import net.minecraft.class_1113;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3419;
import net.minecraft.class_1113.class_1114;

public final class s {
   private static final Map<String, class_3414> EVENTS = new HashMap<>();
   private static final Map<String, Long> LAST = new HashMap<>();

   private s() {
   }

   public static void play(String var0, float var1, float var2) {
      if (q.module().sounds.enabled()) {
         emit(var0, var1, var2);
      }
   }

   public static void attack(String var0, float var1, float var2) {
      if (!q.module().attackSounds.is("Sword")) {
         emit(var0, var1, var2);
      }
   }

   private static void emit(String var0, float var1, float var2) {
      long var3 = System.nanoTime();
      Long var5 = LAST.get(var0);
      if (var5 == null || var3 - var5 >= 35000000L) {
         LAST.put(var0, var3);
         float var6 = var1 * q.module().volume.get().floatValue();
         if (!(var6 <= 0.001F)) {
            class_3414 var7 = EVENTS.computeIfAbsent(var0, var0x -> class_3414.method_47908(qo.id("knife." + var0x)));
            float var8 = 1.0F + (float)ThreadLocalRandom.current().nextDouble(-0.035, 0.035);
            class_310.method_1551()
               .method_1483()
               .method_4873(
                  new class_1109(
                     var7.comp_3319(),
                     class_3419.field_15248,
                     Math.min(1.0F, var6),
                     Math.clamp(var2 * var8, 0.5F, 2.0F),
                     class_1113.method_43221(),
                     false,
                     0,
                     class_1114.field_5478,
                     0.0,
                     0.0,
                     0.0,
                     true
                  )
               );
         }
      }
   }

}
