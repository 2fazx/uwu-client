package dev.uwuclient.x;

import dev.uwuclient.er.v;
import dev.uwuclient.er.o.b;
import dev.uwuclient.loader.api.winter.B0;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import net.minecraft.class_2818;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_2902.class_2903;

final class y {
   private static final float LIFT = 7.0F;
   private static final float TITLE_SIZE = 8.5F;
   private static final float INFO_SIZE = 7.0F;
   private static final float HEIGHT = 27.0F;
   private static final float RADIUS = 9.0F;
   private static final float BADGE = 19.0F;
   private static final float PAD = 8.0F;
   private static final float SHRINK = 0.35F;
   private static final float BEAM_HEIGHT = 90.0F;
   private static final float BEAM_FROM = 96.0F;
   private static final int MAX_PINS = 24;
   private static final Int2ObjectOpenHashMap<dev.uwuclient.ex.z> presence = new Int2ObjectOpenHashMap();
   private static final float[] screen = new float[2];
   private static final float[] other = new float[2];

   private y() {
   }

   static void reset() {
      presence.clear();
      o.clear();
   }

   static void render(class_310 var0, t var1) {
      class_638 var2 = var0.field_1687;
      if (var2 != null && var0.field_1724 != null && !var0.field_1690.field_1842 && B0.m60()) {
         h var3 = w.module();
         o.update(var3, w.shown(var0));
         float var4 = dev.uwuclient.er.t.get().delta();
         double var5 = var0.field_1724.method_23317();
         double var7 = var0.field_1724.method_23321();
         float var9 = var3.range.floatValue();
         List<g> var10 = w.shown(var0);
         List<g> var11 = new ArrayList<>();
         HashSet<Integer> var12 = new HashSet<>();

         for (g var14 : var10) {
            if (Math.hypot(var14.x - var5, var14.z - var7) <= var9 + 48.0F) {
               var12.add(var14.id);
               var11.add(var14);
            }
         }

         for (g var29 : var10) {
            presence.computeIfAbsent(var29.id, var0x -> dev.uwuclient.ex.z.smooth(0.0F));
         }

         float var28 = dev.uwuclient.ex.t.PANEL.dt(var4);
         presence.int2ObjectEntrySet().removeIf(var2x -> {
            dev.uwuclient.ex.z var3x = (dev.uwuclient.ex.z)var2x.getValue();
            var3x.target(var12.contains(var2x.getIntKey()) ? 1.0F : 0.0F).update(var28);
            return !var12.contains(var2x.getIntKey()) && var3x.value() < 0.01F;
         });
         if (!var11.isEmpty()) {
            var11.sort((var4x, var5x) -> Double.compare(Math.hypot(var5x.x - var5, var5x.z - var7), Math.hypot(var4x.x - var5, var4x.z - var7)));
            if (var11.size() > 24) {
               var11 = var11.subList(var11.size() - 24, var11.size());
            }

            int var30 = 0xFF000000 | var3.color.get();
            int var15 = v.lerp(var30, dev.uwuclient.e7.w.PINK, 0.35F) | 0xFF000000;
            dev.uwuclient.er.t var16 = dev.uwuclient.er.t.get();
            var16.beginWorld();
            dev.uwuclient.er.w var17 = var16.worldCanvas();
            float var18 = var16.time();

            for (g var20 : var11) {
               dev.uwuclient.ex.z var21 = (dev.uwuclient.ex.z)presence.get(var20.id);
               float var22 = var21 == null ? 1.0F : var21.value();
               double var23 = Math.hypot(var20.x - var5, var20.z - var7);
               var22 *= (float)Math.clamp((var9 + 48.0F - var23) / 48.0, 0.0, 1.0);
               if (!(var22 <= 0.01F)) {
                  float var25 = ground(var2, var20.x, var20.z);
                  boolean var26 = w.tier(var20) == 2;
                  if (var26 && var3.beams.get()) {
                     beam(var17, var20.x, var25, var20.z, var30, var15, var22, var23);
                  }

                  if (var20.y != Integer.MIN_VALUE && var20.y < var25 - 2.0F) {
                     depth(var17, var20.x, var25, var20.y, var20.z, var15, var22, var23);
                  }

                  pin(var17, var20, var25, var22, var30, var15, var26, var23, var18);
               }
            }

            var16.flushWorld();
         }
      }
   }

   private static void pin(dev.uwuclient.er.w var0, g var1, float var2, float var3, int var4, int var5, boolean var6, double var7, float var9) {
      if (B0.m62(var1.x, var2 + 7.0F, var1.z, var0.width(), var0.height(), screen)) {
         float var10 = screen[0];
         float var11 = screen[1];
         if (!(var10 < -160.0F) && !(var10 > var0.width() + 160.0F) && !(var11 < -80.0F) && !(var11 > var0.height() + 140.0F)) {
            var3 *= (float)Math.clamp((var7 - 6.0) / 10.0, 0.18, 1.0);
            float var12 = B0.m70(var1.x, var2 + 7.0F, var1.z);
            float var13 = B0.m71(var12, B0.m69(), 0.35F);
            String var14 = var1.title(var6);
            class_310 var15 = class_310.method_1551();
            int var16 = var1.signals();
            String var17 = var7 < 12.0 ? "you are above it" : w.distanceText(var15, var1);
            if (var16 >= 2) {
               var17 = var17 + " · " + var16 + " signals";
            }

            var0.push();
            var0.translate(var10, var11);
            var0.scale(var13);
            var0.pushAlpha(var3);
            if (B0.m62(var1.x, var2, var1.z, var0.width(), var0.height(), other)) {
               float var18 = (other[0] - var10) / var13;
               float var19 = (other[1] - var11) / var13;
               float var20 = (float)Math.hypot(var18, var19);
               if (var19 > 2.0F && var20 < 260.0F) {
                  var0.line(0.0F, 0.0F, var18, var19, 1.2F, v.withAlpha(var4, 0.85F), v.withAlpha(var5, 0.0F));
                  var0.glowCircle(var18, var19, 3.0F, 6.0F, v.withAlpha(var5, 0.55F));
                  var0.circle(var18, var19, 2.4F, var5);
                  var0.circle(var18, var19, 1.0F, -1);
               }
            }

            pill(var0, var1, var14, var17, var4, var5, var6, var9);
            var0.popAlpha();
            var0.pop();
         }
      }
   }

   private static void pill(dev.uwuclient.er.w var0, g var1, String var2, String var3, int var4, int var5, boolean var6, float var7) {
      float var8 = var0.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var2, 8.5F);
      float var9 = var0.textWidth(dev.uwuclient.er.o.y.MEDIUM, var3, 7.0F);
      float var10 = 29.0F;
      float var11 = var10 + Math.max(var8, var9) + 8.0F + 14.0F;
      float var12 = 27.0F;
      var0.push();
      var0.translate(-var11 / 2.0F, -var12 - 3.0F);
      var0.shadow(0.0F, 0.0F, var11, var12, 9.0F, 10.0F, 0.0F, 0.0F, 2.0F, v.withAlpha(-16777216, 0.3F));
      if (var6) {
         float var13 = 0.5F + 0.5F * (float)Math.sin(var7 * 2.2F);
         var0.glow(0.0F, 0.0F, var11, var12, 9.0F, 12.0F, v.withAlpha(var5, 0.14F + 0.12F * var13));
      }

      var0.glass(0.0F, 0.0F, var11, var12, 9.0F, v.withAlpha(B0.m32(-16119788), 0.62F), 1.0F, 1.15F, 0.012F);
      var0.roundRectCorners(0.0F, 0.0F, var11, var12, 9.0F, 352321535, 184549375, 16777215, 16777215);
      var0.roundRectOutlineGradient(0.0F, 0.0F, var11, var12, 9.0F, 1.0F, 90.0F, v.withAlpha(var4, var6 ? 0.7F : 0.42F), 218103807);
      float var16 = (var12 - 19.0F) / 2.0F;
      var0.glow(var16, var16, 19.0F, 19.0F, 9.5F, 8.0F, v.withAlpha(var5, 0.35F));
      var0.roundRectGradient(var16, var16, 19.0F, 19.0F, 9.5F, 135.0F, var4, var5);
      var0.icon(var6 ? "scan-search" : var1.lead().icon, var16 + 9.5F, var16 + 9.5F, 10.64F, -1);
      var0.text(dev.uwuclient.er.o.y.SEMIBOLD, var2, var10, 9.5F, 8.5F, dev.uwuclient.e7.w.TEXT, b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
      var0.text(dev.uwuclient.er.o.y.MEDIUM, var3, var10, 18.5F, 7.0F, dev.uwuclient.e7.w.TEXT_2, b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
      float var14 = var11 - 8.0F - 5.0F;
      float var15 = var12 / 2.0F;
      var0.ring(var14, var15, 5.0F, 1.6F, 587202559);
      var0.arc(var14, var15, 5.0F, 1.6F, -90.0F, 360.0F * var1.confidence(), var4, var5, true);
      var0.pop();
   }

   private static void beam(dev.uwuclient.er.w var0, double var1, float var3, double var4, int var6, int var7, float var8, double var9) {
      float var11 = var3 + 7.0F + 4.0F;
      if (!(var9 < 96.0)
         && B0.m62(var1, var11, var4, var0.width(), var0.height(), screen)
         && B0.m62(var1, var11 + 90.0F, var4, var0.width(), var0.height(), other)) {
         float var12 = var8 * (float)Math.clamp((var9 - 96.0) / 96.0, 0.0, 1.0);
         float var13 = (float)Math.clamp(320.0 / Math.max(var9, 1.0), 0.8, 2.0);
         var0.line(screen[0], screen[1], other[0], other[1], var13 * 4.0F, v.withAlpha(var7, 0.07F * var12), v.withAlpha(var7, 0.0F));
         var0.line(screen[0], screen[1], other[0], other[1], var13, v.withAlpha(var6, 0.38F * var12), v.withAlpha(var7, 0.0F));
      }
   }

   private static void depth(dev.uwuclient.er.w var0, double var1, float var3, int var4, double var5, int var7, float var8, double var9) {
      if (!(var9 > 160.0)) {
         float var11 = var8 * (float)Math.clamp((160.0 - var9) / 40.0, 0.0, 1.0);
         int var12 = Math.min(40, (int)((var3 - var4) / 2.0F));

         for (int var13 = 0; var13 <= var12; var13++) {
            double var14 = var3 - (var3 - var4 - 0.5) * var13 / Math.max(1, var12);
            if (B0.m62(var1, var14, var5, var0.width(), var0.height(), screen)) {
               var0.circle(screen[0], screen[1], 1.1F, v.withAlpha(var7, 0.55F * var11));
            }
         }

         if (B0.m62(var1, var4 + 0.5, var5, var0.width(), var0.height(), screen)) {
            var0.ring(screen[0], screen[1], 4.5F, 1.4F, v.withAlpha(var7, 0.9F * var11));
            var0.circle(screen[0], screen[1], 1.6F, v.withAlpha(-1, var11));
         }
      }
   }

   private static float ground(class_638 var0, double var1, double var3) {
      int var5 = (int)Math.floor(var1);
      int var6 = (int)Math.floor(var3);
      class_2818 var7 = var0.method_2935().method_12126(var5 >> 4, var6 >> 4, false);
      return var7 != null && !var7.method_12223() ? var7.method_12005(class_2903.field_13203, var5 & 15, var6 & 15) + 1 : var0.method_8615();
   }
}