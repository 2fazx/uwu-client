package dev.uwuclient.c;

import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import net.minecraft.class_11890;
import net.minecraft.class_1297;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_638;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

final class d {
   private static final int LOW = 16740230;
   private static final double PAD = 0.12;
   private static final Int2ObjectOpenHashMap<r> MARKS = new Int2ObjectOpenHashMap();
   private static final q LOOK = new q();
   private static final List<r> DRAW = new ArrayList<>();
   private static final float[] P = new float[3];
   private static float[] arrowWays = new float[16];
   private static float[] arrowRings = new float[16];
   private static float[] arrowShown = new float[16];
   private static int arrows;
   private static final float[] REACH = new float[1];
   private static class_638 lastLevel;
   private static long frames;

   private d() {
   }

   static boolean active() {
      return dev.uwuclient.eb.y.PLAYER_ESP.enabled() || !MARKS.isEmpty();
   }

   static void letGo() {
   }

   static void collect(s var0, x var1, class_310 var2) {
      a var3 = dev.uwuclient.eb.y.PLAYER_ESP;
      if (var2.field_1687 != lastLevel) {
         lastLevel = var2.field_1687;
         MARKS.clear();
      }

      boolean var4 = var3.enabled();
      float var5 = var3.range.floatValue();
      frames++;
      ObjectIterator var6 = MARKS.values().iterator();

      while (var6.hasNext()) {
         r var7 = (r)var6.next();
         var7.present = false;
      }

      if (var4 && var2.field_1687 != null && var2.field_1724 != null) {
         float var29 = var1.partialTick;
         class_1297 var32 = var2.method_1560();

         for (class_1297 var9 : var2.field_1687.method_18112()) {
            if (var9 instanceof class_11890 var10
               && var9 != var2.field_1724
               && var9 != var32
               && var10.method_5805()
               && !var10.method_7325()
               && !var10.method_31481()
               && (!var10.method_5767() || var3.invisible.enabled())) {
               boolean var11 = dev.uwuclient.ec.i.is(var10);
               if (!var11 || !var3.friends.is("Hide")) {
                  double var12 = class_3532.method_16436(var29, var10.field_6038, var10.method_23317());
                  double var14 = class_3532.method_16436(var29, var10.field_5971, var10.method_23318());
                  double var16 = class_3532.method_16436(var29, var10.field_5989, var10.method_23321());
                  double var18 = var12 - var1.camX;
                  double var20 = var14 + var10.method_17682() * 0.5 - var1.camY;
                  double var22 = var16 - var1.camZ;
                  double var24 = Math.sqrt(var18 * var18 + var20 * var20 + var22 * var22);
                  if (!(var24 > var5)) {
                     r var26 = (r)MARKS.get(var10.method_5628());
                     d.p var27;
                     if (var26 == null) {
                        var26 = new r();
                        var27 = new d.p();
                        var26.data = var27;
                        var27.health = health(var10);
                        var27.hurtTime = var10.field_6235;
                        MARKS.put(var10.method_5628(), var26);
                     } else {
                        var27 = (d.p)var26.data;
                     }

                     class_238 var28 = var10.method_5829().method_989(var12 - var10.method_23317(), var14 - var10.method_23318(), var16 - var10.method_23321());
                     var26.box(var28.field_1323, var28.field_1322, var28.field_1321, var28.field_1320, var28.field_1325, var28.field_1324);
                     var26.present = true;
                     var27.friend = var11;
                     var27.name = dev.uwuclient.i.c.plain(var10.method_5477().getString());
                     var27.away = (float)var24;
                     if (var10.field_6235 > var27.hurtTime) {
                        var26.flash = 1.0F;
                     }

                     var27.hurtTime = var10.field_6235;
                     var27.health = var27.health + (health(var10) - var27.health) * (1.0F - (float)Math.exp(-var1.dt / 0.12F));
                     if ((frames + var10.method_5628()) % 4L == 0L) {
                        var27.visible = inSight(var2, var32, var1, var28);
                     }

                     var27.sight = var27.sight + ((var27.visible ? 1.0F : 0.0F) - var27.sight) * (1.0F - (float)Math.exp(-var1.dt / 0.1F));
                     var26.color = color(var3, var10, var27);
                  }
               }
            }
         }
      }

      DRAW.clear();
      var6 = MARKS.values().iterator();

      while (var6.hasNext()) {
         r var33 = (r)var6.next();
         var33.step(var1.dt);
         if (var33.present) {
            double var35 = var33.tx - var1.camX;
            double var38 = var33.ty - var1.camY;
            double var41 = var33.tz - var1.camZ;
            var33.distance = Math.sqrt(var35 * var35 + var38 * var38 + var41 * var41);
            DRAW.add(var33);
         }

         ((d.p)var33.data).framed = false;
         ((d.p)var33.data).labelled = false;
      }

      MARKS.values().removeIf(r::gone);
      if (!DRAW.isEmpty()) {
         LOOK.set(var3.style, var3.width, var3.glow, var3.fill, var3.walls, var3.tracers);
         LOOK.arrows(var3.arrows(), var3.arrowDistance.floatValue(), var3.arrowSize.floatValue(), var3.glow.floatValue());
         boolean var31 = var3.style.is("Frame");
         LOOK.style = var3.style.is("Corners") ? "Corners" : "Outline";
         DRAW.sort(Comparator.comparingDouble(var0x -> var0x.distance));
         arrows = 0;

         for (r var36 : DRAW) {
            d.p var37 = (d.p)var36.data;
            float var39 = 1.0F - o.smoothstep(var5 * 0.85F, var5, (float)var36.distance);
            if (!(var39 <= 0.001F)) {
               int var40 = dev.uwuclient.er.v.withAlpha(var36.color, var39);
               if (var31) {
                  frame(var0, var1, var3, var36, var37, var40);
               } else {
                  o.box(var0, var1, LOOK, var36.minX, var36.minY, var36.minZ, var36.maxX, var36.maxY, var36.maxZ, var40, var36.appear, var36.flash);
                  label(var1, var36, var37);
               }

               if (LOOK.arrows) {
                  o.arrow(var0, var1, LOOK, var36.tx, var36.ty, var36.tz, var40, arrowRing(var1, var36, var37), 1.0F);
               } else {
                  var37.arrowRing = -1.0F;
                  if (LOOK.tracers) {
                     o.tracer(var0, var1, LOOK, var36.tx, var36.ty, var36.tz, var40, 1.0F);
                  }
               }
            }
         }
      }
   }

   private static float health(class_11890 var0) {
      float var1 = Math.max(1.0F, var0.method_6063());
      return class_3532.method_15363((var0.method_6032() + var0.method_6067() * 0.0F) / var1, 0.0F, 1.0F);
   }

   private static boolean inSight(class_310 var0, class_1297 var1, x var2, class_238 var3) {
      if (var0.field_1687 != null && var1 != null) {
         class_243 var4 = new class_243(var2.camX, var2.camY, var2.camZ);
         double var5 = (var3.field_1323 + var3.field_1320) * 0.5;
         double var7 = (var3.field_1321 + var3.field_1324) * 0.5;

         for (double var12 : new double[]{var3.field_1325 - 0.2, (var3.field_1322 + var3.field_1325) * 0.5}) {
            class_243 var14 = new class_243(var5, var12, var7);
            if (var0.field_1687.method_17742(new class_3959(var4, var14, class_3960.field_23142, class_242.field_1348, var1)).method_17783()
               == class_240.field_1333) {
               return true;
            }
         }

         return false;
      } else {
         return true;
      }
   }

   private static int color(a var0, class_11890 var1, d.p var2) {
      if (var2.friend && var0.friends.is("Own colour")) {
         return 0xFF000000 | var0.friendColor.argb();
      } else {
         String var3 = var0.colours.get();
         dev.uwuclient.et.s var4 = dev.uwuclient.et.s.resolve(!var3.equals("Health") && !var3.equals("Team") ? var3 : "Accent", var0.color.argb());
         int var5 = 0xFF000000 | n.along(var4, 0.42F);
         if (var3.equals("Health")) {
            return dev.uwuclient.er.v.lerp(-36986, var5, o.smoothstep(0.15F, 0.85F, var2.health));
         } else if (var3.equals("Team")) {
            int var6 = var1.method_22861();
            return var6 == 16777215 ? var5 : n.readable(var6 & 16777215);
         } else {
            return var5;
         }
      }
   }

   private static float arrowRing(x var0, r var1, d.p var2) {
      float var3 = o.sharp(var0);
      float var4 = LOOK.arrowRing * var3;
      float var5 = LOOK.arrowSize * var3;
      float var6 = var5 * 0.9F;
      float var7 = var0.way((float)(var1.tx - var0.camX), (float)(var1.ty - var0.camY), (float)(var1.tz - var0.camZ), REACH);
      float var8 = var4;

      for (int var9 = 0; var9 < arrows; var9++) {
         float var10 = Math.abs(var7 - arrowWays[var9]);
         if (var10 > Math.PI) {
            var10 = (float) (Math.PI * 2) - var10;
         }

         float var11 = 1.0F - o.smoothstep(var5 * 0.6F, var5 * 1.15F, var10 * arrowRings[var9]);
         var8 = Math.max(var8, var4 + (arrowRings[var9] - var4 + var6) * var11 * arrowShown[var9]);
      }

      var8 = Math.min(var8, var4 + 3.0F * var6);
      var2.arrowRing = var2.arrowRing < 0.0F ? var8 : var2.arrowRing + (var8 - var2.arrowRing) * (1.0F - (float)Math.exp(-var0.dt / 0.08F));
      float var13 = var2.arrowRing;
      float var14 = REACH[0];
      float var15 = var14 < 0.0F ? 1.0F : o.smoothstep(var13 + var5 * 0.5F, var13 + var5 * 2.5F, var14);
      if (arrows == arrowWays.length) {
         arrowWays = Arrays.copyOf(arrowWays, arrows * 2);
         arrowRings = Arrays.copyOf(arrowRings, arrows * 2);
         arrowShown = Arrays.copyOf(arrowShown, arrows * 2);
      }

      arrowWays[arrows] = var7;
      arrowRings[arrows] = var13;
      arrowShown[arrows] = var15;
      arrows++;
      return var13;
   }

   private static void frame(s var0, x var1, a var2, r var3, d.p var4, int var5) {
      float var6 = Float.MAX_VALUE;
      float var7 = Float.MAX_VALUE;
      float var8 = -Float.MAX_VALUE;
      float var9 = -Float.MAX_VALUE;

      for (int var10 = 0; var10 < 8; var10++) {
         double var11 = (var10 & 1) == 0 ? var3.minX - 0.12 : var3.maxX + 0.12;
         double var13 = (var10 & 2) == 0 ? var3.minY - 0.06 : var3.maxY + 0.12;
         double var15 = (var10 & 4) == 0 ? var3.minZ - 0.12 : var3.maxZ + 0.12;
         if (!var1.project((float)(var11 - var1.camX), (float)(var13 - var1.camY), (float)(var15 - var1.camZ), P)) {
            return;
         }

         var6 = Math.min(var6, P[0]);
         var7 = Math.min(var7, P[1]);
         var8 = Math.max(var8, P[0]);
         var9 = Math.max(var9, P[1]);
      }

      float var32 = o.easeOut(var3.appear);
      float var33 = 1.0F + 0.16F * (1.0F - var32) + 0.05F * var3.flash;
      float var12 = (var6 + var8) * 0.5F;
      float var34 = (var7 + var9) * 0.5F;
      float var14 = (var8 - var6) * 0.5F * var33;
      float var35 = (var9 - var7) * 0.5F * var33;
      var6 = var12 - var14;
      var8 = var12 + var14;
      var7 = var34 - var35;
      var9 = var34 + var35;
      float var16 = var1.height;
      float var17 = dev.uwuclient.er.v.alpha(var5) / 255.0F * (LOOK.hidden + (1.0F - LOOK.hidden) * var4.sight) * (1.0F + 0.5F * var3.flash);
      int var18 = dev.uwuclient.er.v.withAlpha(var3.flash > 0.01F ? dev.uwuclient.er.v.lerp(var5, -1, var3.flash * 0.5F) : var5, 1.0F);
      float var19 = LOOK.radius * 1.05F;
      float var20 = LOOK.reach;
      float var21 = class_3532.method_15363(Math.min(var8 - var6, var9 - var7) * 0.28F, 5.0F, 46.0F);
      bracket(var0, var6, var16 - var7, var21, -var21, var18, var19, var20, var17, var32);
      bracket(var0, var8, var16 - var7, -var21, -var21, var18, var19, var20, var17, var32);
      bracket(var0, var6, var16 - var9, var21, var21, var18, var19, var20, var17, var32);
      bracket(var0, var8, var16 - var9, -var21, var21, var18, var19, var20, var17, var32);
      if (var2.health.enabled()) {
         float var22 = var6 - (var19 * 2.0F + 4.0F);
         float var23 = var16 - var7;
         float var24 = var16 - var9;
         float var25 = (var23 - var24) * var32;
         var0.line(var22, var24, var22, var24 + var25, -1, var19 * 0.9F, var19 + 1.5F, var17 * 0.16F, 1.0F, true);
         float var26 = class_3532.method_15363(var4.health, 0.0F, 1.0F);
         int var27 = dev.uwuclient.er.v.lerp(-36986, var18, o.smoothstep(0.15F, 0.85F, var26));
         if (var26 > 0.001F) {
            var0.line(var22, var24, var22, var24 + var25 * var26, var27, var19 * 0.9F, var20 * 0.8F, var17, 1.0F, true);
         }
      }

      var4.framed = true;
      var4.x0 = var6;
      var4.y0 = var7;
      var4.x1 = var8;
      var4.y1 = var9;
      var4.labelled = true;
      var4.labelX = var12;
      var4.labelY = var9 + 6.0F;
   }

   private static void bracket(s var0, float var1, float var2, float var3, float var4, int var5, float var6, float var7, float var8, float var9) {
      var0.line(var1, var2, var1 + var3, var2, var5, var6, var7, var8, var9, true);
      var0.line(var1, var2, var1, var2 + var4, var5, var6, var7, var8, var9, true);
   }

   private static void label(x var0, r var1, d.p var2) {
      double var3 = (var1.minX + var1.maxX) * 0.5;
      double var5 = (var1.minZ + var1.maxZ) * 0.5;
      if (var0.project((float)(var3 - var0.camX), (float)(var1.minY - 0.15 - var0.camY), (float)(var5 - var0.camZ), P)) {
         var2.labelled = true;
         var2.labelX = P[0];
         var2.labelY = P[1] + 6.0F;
      }
   }

   static Iterable<r> drawn() {
      return DRAW;
   }

   static String describe() {
      return MARKS.size() + " players";
   }

   static final class p {
      String name = "";
      float health = 1.0F;
      float sight = 1.0F;
      boolean visible = true;
      int hurtTime;
      boolean friend;
      boolean framed;
      float x0;
      float y0;
      float x1;
      float y1;
      boolean labelled;
      float labelX;
      float labelY;
      float away;
      float arrowRing = -1.0F;
   }
}
