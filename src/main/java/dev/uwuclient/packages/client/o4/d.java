package dev.uwuclient.packages.client.o4;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.uwuclient.er.v;
import dev.uwuclient.er.w;
import dev.uwuclient.er.o.b;
import dev.uwuclient.o4.z;
import dev.uwuclient.packages.client.o2.f;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import net.minecraft.class_11786;
import net.minecraft.class_12137;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_9296;

public final class d {
   private static final Map<String, class_9296> PROFILES = new HashMap<>();

   private d() {
   }

   public static void draw(w var0, String var1, class_2960 var2, float var3, float var4, float var5, float var6) {
      GpuTextureView var7 = null;
      if (var2 != null) {
         try {
            var7 = class_310.method_1551().method_1531().method_4619(var2).method_71659();
         } catch (IllegalStateException var11) {
         }
      }

      if (var7 == null && z.lookable(var1)) {
         String var8 = var1.toLowerCase(Locale.ROOT);
         class_9296 var9 = PROFILES.get(var8);
         if (var9 == null) {
            if (PROFILES.size() > 256) {
               PROFILES.clear();
            }

            var9 = class_9296.method_74889(var1);
            PROFILES.put(var8, var9);
         }

         class_11786 var10 = class_310.method_1551().method_73362();
         if (var10.method_74320(var9).isDone()) {
            var7 = var10.method_73495(var9).method_74051();
         }
      }

      if (var7 == null) {
         var0.roundRectGradient(
            var3, var4, var5, var5, var6, 135.0F, v.withAlpha(dev.uwuclient.e7.w.INDIGO, 0.7F), v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.6F)
         );
         String var13 = var1.isEmpty() ? "?" : var1.substring(0, 1).toUpperCase(Locale.ROOT);
         f.pause();
         var0.text(
            dev.uwuclient.er.o.y.BOLD,
            var13,
            var3 + var5 / 2.0F,
            var4 + var5 / 2.0F + var5 * 0.03F,
            var5 * 0.55F,
            dev.uwuclient.e7.w.TEXT,
            b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
         f.resume();
      } else {
         class_12137 var12 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
         var0.image(var7, var12, false, var3, var4, var5, var5, 0.125F, 0.125F, 0.25F, 0.25F, var6, -1);
         var0.image(var7, var12, false, var3, var4, var5, var5, 0.625F, 0.125F, 0.75F, 0.25F, var6, -1);
      }
   }

}
