package dev.uwuclient.c;

import java.util.Arrays;
import java.util.List;

final class y {
   static final int MAX_BOXES = 4096;
   private static long[] order = new long[256];

   private y() {
   }

   static void marks(s var0, x var1, q var2, List<r> var3, float var4) {
      int var5 = var3.size();
      if (order.length < var5) {
         order = new long[Math.max(var5, order.length * 2)];
      }

      for (int var6 = 0; var6 < var5; var6++) {
         order[var6] = (long)Float.floatToRawIntBits((float)Math.max(0.0, ((r)var3.get(var6)).distance)) << 32 | var6;
      }

      Arrays.sort(order, 0, var5);
      int var11 = 0;

      for (int var7 = 0; var7 < var5; var7++) {
         r var8 = (r)var3.get((int)order[var7]);
         float var9 = var8.strength * (1.0F - o.smoothstep(var4 * 0.85F, var4, (float)var8.distance));
         if (!(var9 <= 0.001F)) {
            int var10 = dev.uwuclient.er.v.withAlpha(var8.color, var9);
            if (var11 < 4096 && var1.inView(var8.minX, var8.minY, var8.minZ, var8.maxX, var8.maxY, var8.maxZ, var8.distance)) {
               o.filled(var0, var1, var2, var8.minX, var8.minY, var8.minZ, var8.maxX, var8.maxY, var8.maxZ, var10, var8.flash);
               var11++;
            }

            if (var2.tracers) {
               o.tracer(var0, var1, var2, var8.tx, var8.ty, var8.tz, var10, 1.0F);
            }
         }
      }
   }
}
