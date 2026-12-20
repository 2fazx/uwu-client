package dev.uwuclient.x;

import dev.uwuclient.er.v;
import dev.uwuclient.q.b;
import dev.uwuclient.q.s;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_310;

final class o {
   private static final dev.uwuclient.q.x HIGHLIGHT = new dev.uwuclient.q.x("Chunk Finder");
   private static final long REFRESH_MS = 250L;
   private static long last;

   private o() {
   }

   static void update(h var0, List<g> var1) {
      long var2 = System.currentTimeMillis();
      if (var2 - last >= 250L) {
         last = var2;
         b var4 = HIGHLIGHT.style();
         int var5 = var0.color.get() & 16777215;
         int var6 = v.lerp(0xFF000000 | var5, dev.uwuclient.e7.w.PINK, 0.35F) & 16777215;
         var4.palette(var5, var6, dev.uwuclient.e7.w.PINK & 16777215);
         var4.labels = false;
         var4.throughWalls = true;
         var4.title = "Chunk Finder";
         var4.icon = "scan-search";
         if (!var0.tiles.get()) {
            HIGHLIGHT.show(List.of());
         } else {
            double var7 = var0.range.get() + 48.0;
            class_310 var9 = class_310.method_1551();
            ArrayList var10 = new ArrayList();

            for (g var12 : var1) {
               if (var9.field_1724 == null || !(Math.hypot(var12.x - var9.field_1724.method_23317(), var12.z - var9.field_1724.method_23321()) > var7)) {
                  if (var12.rects.length >= 4 && var12.y == Integer.MIN_VALUE) {
                     for (byte var15 = 0; var15 + 3 < var12.rects.length; var15 += 4) {
                        var10.add(new s.t(var12.rects[var15], var12.rects[var15 + 1], var12.rects[var15 + 2], var12.rects[var15 + 3]));
                     }
                  } else {
                     int var13 = (int)Math.floor(var12.x) >> 4;
                     int var14 = (int)Math.floor(var12.z) >> 4;
                     var10.add(new s.t(var13, var14, var13, var14));
                  }
               }
            }

            HIGHLIGHT.show(var10);
         }
      }
   }

   static void clear() {
      last = 0L;
      HIGHLIGHT.show(List.of());
   }
}
