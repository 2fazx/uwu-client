package dev.uwuclient.c;

import java.util.ArrayList;
import java.util.List;

public final class g {
   private static final double Y = 63.0;
   private static final float GLIDE = 7.0F;
   private static final float FADE_SECONDS = 0.25F;
   private static final double SAME_AREA = 128.0;
   private static final dev.uwuclient.c.q LOOK = new dev.uwuclient.c.q();
   private static final List<g.x> LINES = new ArrayList<>();

   private g() {
   }

   public static void show(List<g.q> var0) {
      ArrayList<g.q> var1 = new ArrayList<>(var0);

      for (g.x var3 : LINES) {
         var3.gone = true;
      }

      while (!var1.isEmpty()) {
         g.x var12 = null;
         g.q var14 = null;
         double var4 = 16384.0;

         for (g.x var7 : LINES) {
            if (var7.gone) {
               for (g.q var9 : var1) {
                  double var10 = (var9.x - var7.x) * (var9.x - var7.x) + (var9.z - var7.z) * (var9.z - var7.z);
                  if (var10 < var4) {
                     var4 = var10;
                     var12 = var7;
                     var14 = var9;
                  }
               }
            }
         }

         if (var12 == null) {
            break;
         }

         var12.gone = false;
         var12.to = var14;
         var1.remove(var14);
      }

      for (g.q var15 : var1) {
         LINES.add(new g.x(var15));
      }
   }

   public static void clear() {
      LINES.clear();
   }

   static boolean active() {
      return !LINES.isEmpty();
   }

   static void collect(s var0, dev.uwuclient.c.x var1, int var2) {
      float var3 = 1.0F - (float)Math.exp(-var1.dt * 7.0F);

      for (g.x var5 : LINES) {
         var5.strength = Math.clamp(var5.strength + (var5.gone ? -var1.dt : var1.dt) / 0.25F, 0.0F, 1.0F);
         var5.x = var5.x + (var5.to.x - var5.x) * var3;
         var5.z = var5.z + (var5.to.z - var5.z) * var3;
         if (var5.strength > 0.0F) {
            o.tracer(var0, var1, LOOK, var5.x, 63.0, var5.z, var2, var5.strength);
         }
      }

      LINES.removeIf(var0x -> var0x.gone && var0x.strength <= 0.0F);
   }

   public record q(double x, double z) {
   }

   private static final class x {
      double x;
      double z;
      g.q to;
      float strength;
      boolean gone;

      x(g.q var1) {
         this.x = var1.x;
         this.z = var1.z;
         this.to = var1;
      }
   }
}
