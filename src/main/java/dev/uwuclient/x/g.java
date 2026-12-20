package dev.uwuclient.x;

import dev.uwuclient.opt.EnumValues;

final class g {
   static final g.d[] KINDS = (g.d[])((g.d[])EnumValues.values(g.d.class));
   final int id;
   double x;
   double z;
   int y = Integer.MIN_VALUE;
   final float[] strength = new float[KINDS.length];
   final String[] detail = new String[KINDS.length];
   final long[] confirmed = new long[KINDS.length];
   int[] rects = new int[0];
   boolean hiddenPortal;
   long first;
   long last;
   int announced;

   g(int var1, double var2, double var4, long var6) {
      this.id = var1;
      this.x = var2;
      this.z = var4;
      this.first = var6;
      this.last = var6;
   }

   float confidence() {
      float var1 = 1.0F;

      for (float var5 : this.strength) {
         var1 *= 1.0F - Math.max(0.0F, Math.min(0.99F, var5));
      }

      return 1.0F - var1;
   }

   int signals() {
      int var1 = 0;

      for (float var5 : this.strength) {
         if (var5 >= 0.35F) {
            var1++;
         }
      }

      return var1;
   }

   g.d lead() {
      g.d var1 = g.d.ENTRANCE;
      float var2 = -1.0F;

      for (g.d var6 : KINDS) {
         if (this.strength[var6.ordinal()] > var2) {
            var2 = this.strength[var6.ordinal()];
            var1 = var6;
         }
      }

      return var1;
   }

   String title(boolean var1) {
      if (var1) {
         return "Likely base";
      } else {
         g.d var2 = this.lead();
         return var2 == g.d.PORTAL && this.hiddenPortal ? "Hidden portal" : var2.title;
      }
   }

   boolean empty() {
      for (float var4 : this.strength) {
         if (var4 > 0.05F) {
            return false;
         }
      }

      return true;
   }

   static enum d {
      ENTRANCE("Way down", "arrow-down-to-line"),
      PORTAL("Portal link", "door-open"),
      WITHER("Wither farm", "skull"),
      ACTIVITY("Sus chunk", "radar");

      final String title;
      final String icon;

      private d(String var3, String var4) {
         this.title = var3;
         this.icon = var4;
      }
   }
}
