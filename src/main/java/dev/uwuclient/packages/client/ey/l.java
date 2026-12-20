package dev.uwuclient.packages.client.ey;

import dev.uwuclient.qo;
import dev.uwuclient.e7.i.h;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.y;
import dev.uwuclient.ex.s;
import dev.uwuclient.ey.d;
import dev.uwuclient.ey.g;
import java.util.Arrays;
import net.minecraft.class_10055;
import net.minecraft.class_11890;
import net.minecraft.class_310;
import net.minecraft.class_3532;

public final class l {
   private l() {
   }

   public static boolean showsYou(v var0) {
      return d.showing(var0);
   }

   public static boolean hidesHud() {
      return g.active();
   }

   public static void pose(class_11890 var0, class_10055 var1) {
      if (g.active() && var0 == class_310.method_1551().field_1724) {
         float var2 = s.SMOOTHSTEP.apply(Math.clamp((g.progress() - 0.15F) / 0.6F, 0.0F, 1.0F));
         var1.field_53447 = class_3532.method_16439(var2, var1.field_53447, 0.0F);
         var1.field_53448 = class_3532.method_16439(var2, var1.field_53448, -2.0F);
      }
   }

   public static void dev(String var0) {
      String[] var1 = var0.split(";");
      String[] var2 = Arrays.copyOfRange(var1, 1, var1.length);
      class_310 var3 = class_310.method_1551();
      String var4 = var1[0];
      switch (var4) {
         case "open":
            v var8 = y.byId(var2.length > 0 ? var2[0] : "target_esp");
            if (var8 != null && d.of(var8) != null) {
               var3.method_1507(h.studio(var3.field_1755 instanceof h ? null : var3.field_1755, var8));
            }
            break;
         case "log":
            d var7 = d.current();
            qo.LOGGER.info("Live preview: {}", var7 == null ? "none, camera: " + g.describe() : var7.describe());
            break;
         default:
            d var6 = d.current();
            if (var6 != null) {
               var6.dev(var1[0], var2);
            } else {
               qo.LOGGER.warn("Live preview: nothing open for {}", var0);
            }
      }
   }

}
