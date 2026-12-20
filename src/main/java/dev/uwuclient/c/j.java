package dev.uwuclient.c;

import dev.uwuclient.loader.api.winter.B0;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2483;
import net.minecraft.class_2487;
import net.minecraft.class_2520;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_7923;
import net.minecraft.class_2338.class_2339;

final class j {
   private static final int GHOST = -34148;
   private static final int CARD_LINES = 9;
   private static final Long2ObjectOpenHashMap<r> MARKS = new Long2ObjectOpenHashMap();
   private static final q LOOK = new q();
   private static final List<r> DRAW = new ArrayList<>();
   private static final float[] P = new float[3];
   private static r aimed;
   private static class_638 lastLevel;
   private static boolean wasOn;

   private j() {
   }

   static boolean active() {
      return dev.uwuclient.eb.y.BLOCK_ENTITY_DEBUG.enabled() || !MARKS.isEmpty();
   }

   static void ping(h.k var0) {
      r var1 = (r)MARKS.get(var0.pos);
      if (var1 != null && dev.uwuclient.eb.y.BLOCK_ENTITY_DEBUG.pings.enabled()) {
         var1.flash = 1.0F;
      }
   }

   static void collect(s var0, x var1, class_310 var2) {
      u var3 = dev.uwuclient.eb.y.BLOCK_ENTITY_DEBUG;
      if (var2.field_1687 != lastLevel) {
         lastLevel = var2.field_1687;
         MARKS.clear();
         h.clear();
         if (var3.enabled()) {
            h.seed();
         }
      }

      boolean var4 = var3.enabled();
      if (!var4 && wasOn) {
         h.clear();
      }

      wasOn = var4;
      float var5 = var3.range.floatValue();
      double var6 = (double)var5 * var5;
      ObjectIterator var8 = MARKS.values().iterator();

      while (var8.hasNext()) {
         r var9 = (r)var8.next();
         var9.present = false;
      }

      class_638 var33 = var2.field_1687;
      if (var4 && var33 != null) {
         class_2339 var34 = new class_2339();
         ObjectIterator var10 = h.RECORDS.values().iterator();

         while (var10.hasNext()) {
            h.k var11 = (h.k)var10.next();
            if (var3.types.has(k.id(var11.type))) {
               double var12 = class_2338.method_10061(var11.pos) + 0.5;
               double var14 = class_2338.method_10071(var11.pos) + 0.5;
               double var16 = class_2338.method_10083(var11.pos) + 0.5;
               double var18 = var12 - var1.camX;
               double var20 = var14 - var1.camY;
               double var22 = var16 - var1.camZ;
               double var24 = var18 * var18 + var20 * var20 + var22 * var22;
               if (!(var24 > var6)) {
                  var34.method_16363(var11.pos);
                  class_2680 var26 = var33.method_8320(var34);
                  boolean var27 = !var11.type.method_20526(var26);
                  if (!var27 || var3.ghosts.enabled()) {
                     r var28 = (r)MARKS.get(var11.pos);
                     j.e var29;
                     if (var28 == null) {
                        var28 = new r();
                        var29 = new j.e();
                        var28.data = var29;
                        MARKS.put(var11.pos, var28);
                     } else {
                        var29 = (j.e)var28.data;
                     }

                     var29.record = var11;
                     var29.ghost = var27;
                     class_238 var30 = var27 ? null : bounds(var33, var34, var26);
                     if (var30 == null) {
                        var28.box(
                           class_2338.method_10061(var11.pos),
                           class_2338.method_10071(var11.pos),
                           class_2338.method_10083(var11.pos),
                           class_2338.method_10061(var11.pos) + 1,
                           class_2338.method_10071(var11.pos) + 1,
                           class_2338.method_10083(var11.pos) + 1
                        );
                     } else {
                        var28.box(var30.field_1323, var30.field_1322, var30.field_1321, var30.field_1320, var30.field_1325, var30.field_1324);
                     }

                     int var31 = var3.types.customColor(k.id(var11.type));
                     int var32 = n.of(
                        var3.colours, var3.color, var31 == -1 ? k.color(var11.type) : var31 & 16777215, class_7923.field_41181.method_10206(var11.type)
                     );
                     var28.color = var27 ? dev.uwuclient.er.v.lerp(var32, -34148, 0.75F) : var32;
                     var28.strength = var27 ? 0.6F : 1.0F;
                     var28.present = true;
                  }
               }
            }
         }
      }

      DRAW.clear();
      ObjectIterator var35 = MARKS.values().iterator();

      while (var35.hasNext()) {
         r var36 = (r)var35.next();
         var36.step(var1.dt);
         ((j.e)var36.data).placed = false;
         if (var36.present) {
            double var37 = var36.tx - var1.camX;
            double var13 = var36.ty - var1.camY;
            double var15 = var36.tz - var1.camZ;
            var36.distance = Math.sqrt(var37 * var37 + var13 * var13 + var15 * var15);
            DRAW.add(var36);
         }
      }

      MARKS.values().removeIf(r::gone);
      aimed = null;
      if (!DRAW.isEmpty()) {
         LOOK.boxes(var3);
         y.marks(var0, var1, LOOK, DRAW, var5);
         aimed = aim(var1);
         place(var1, var3);
      }
   }

   private static class_238 bounds(class_638 var0, class_2338 var1, class_2680 var2) {
      class_265 var3 = var2.method_26218(var0, var1);
      return var3.method_1110() ? null : var3.method_1107().method_996(var1);
   }

   private static r aim(x var0) {
      float var1 = var0.forward.x;
      float var2 = var0.forward.y;
      float var3 = var0.forward.z;
      r var4 = null;
      double var5 = Double.MAX_VALUE;

      for (r var8 : DRAW) {
         if (var8.present) {
            double var9 = enter(
               var1,
               var2,
               var3,
               var8.minX - var0.camX,
               var8.minY - var0.camY,
               var8.minZ - var0.camZ,
               var8.maxX - var0.camX,
               var8.maxY - var0.camY,
               var8.maxZ - var0.camZ
            );
            if (var9 >= 0.0 && var9 < var5) {
               var5 = var9;
               var4 = var8;
            }
         }
      }

      if (var4 != null) {
         return var4;
      } else {
         double var13 = Math.cos(Math.toRadians(4.0));

         for (r var10 : DRAW) {
            if (var10.present && !(var10.distance < 0.001)) {
               double var11 = ((var10.tx - var0.camX) * var1 + (var10.ty - var0.camY) * var2 + (var10.tz - var0.camZ) * var3) / var10.distance;
               if (var11 > var13) {
                  var13 = var11;
                  var4 = var10;
               }
            }
         }

         return var4;
      }
   }

   private static double enter(double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16) {
      double var18 = 0.0;
      double var20 = Double.MAX_VALUE;
      double[] var22 = new double[]{var0, var2, var4};
      double[] var23 = new double[]{var6, var8, var10};
      double[] var24 = new double[]{var12, var14, var16};

      for (int var25 = 0; var25 < 3; var25++) {
         if (Math.abs(var22[var25]) < 1.0E-9) {
            if (var23[var25] > 0.0 || var24[var25] < 0.0) {
               return -1.0;
            }
         } else {
            double var26 = var23[var25] / var22[var25];
            double var28 = var24[var25] / var22[var25];
            var18 = Math.max(var18, Math.min(var26, var28));
            var20 = Math.min(var20, Math.max(var26, var28));
         }
      }

      return var20 >= var18 ? var18 : -1.0;
   }

   private static void place(x var0, u var1) {
      for (r var3 : DRAW) {
         j.e var4 = (j.e)var3.data;
         boolean var5 = var3 == aimed || var1.card.is("Always") || var1.card.is("Nearby") && var3.distance < 10.0;
         if (var5 && !(var3.appear <= 0.01F)) {
            double var6 = (var3.minX + var3.maxX) * 0.5;
            double var8 = (var3.minZ + var3.maxZ) * 0.5;
            if (var0.project((float)(var6 - var0.camX), (float)(var3.maxY + 0.12 - var0.camY), (float)(var8 - var0.camZ), P)) {
               var4.placed = true;
               var4.x = P[0];
               var4.y = P[1];
            }
         }
      }
   }

   static boolean anyCards() {
      for (r var1 : DRAW) {
         if (((j.e)var1.data).placed) {
            return true;
         }
      }

      return false;
   }

   static void cards(dev.uwuclient.er.w var0) {
      float var1 = var0.pixelScale();
      long var2 = System.nanoTime();

      for (int var4 = DRAW.size() - 1; var4 >= 0; var4--) {
         r var5 = DRAW.get(var4);
         j.e var6 = (j.e)var5.data;
         if (var6.placed) {
            float var7 = o.smoothstep(0.3F, 1.0F, var5.appear);
            if (var5 == aimed) {
               card(var0, var6, var5, var6.x / var1, var6.y / var1, var7, var2);
            } else {
               h.k var8 = var6.record;
               int var9 = var8.chunkPackets + var8.updates + var8.events;
               b.pill(var0, var6.x / var1, var6.y / var1 - 22.0F, k.name(var8.type), var9 > 0 ? "×" + var9 : null, var5.color, var7 * 0.92F);
            }
         }
      }
   }

   private static void card(dev.uwuclient.er.w var0, j.e var1, r var2, float var3, float var4, float var5, long var6) {
      h.k var8 = var1.record;
      class_2487 var9 = var8.tag;
      ArrayList<String[]> var10 = new ArrayList();
      int var11 = 0;
      if (var9 != null) {
         for (Entry var13 : var9.method_59874()) {
            if (var10.size() >= 9) {
               var11++;
            } else {
               var10.add(new String[]{(String)var13.getKey(), summary((class_2520)var13.getValue())});
            }
         }
      }

      float var28 = 248.0F;
      float var29 = 11.0F;
      float var14 = 15.0F;
      float var15 = var29 + 18.0F + 15.0F + (var10.isEmpty() ? 16.0F : 8.0F + var10.size() * var14 + (var11 > 0 ? var14 : 0.0F)) + var29;
      float var16 = var3 - var28 / 2.0F;
      float var17 = var4 - var15 - 6.0F;
      float var18 = 12.0F;
      var0.push();
      var0.translate(var16, var17);
      var0.pushAlpha(var5);
      var0.glass(0.0F, 0.0F, var28, var15, var18, dev.uwuclient.er.v.withAlpha(B0.m32(-16119788), 0.7F), 1.0F, 1.15F, 0.012F);
      var0.roundRectCorners(0.0F, 0.0F, var28, var15, var18, 352321535, 184549375, 16777215, 16777215);
      var0.roundRectOutlineGradient(0.0F, 0.0F, var28, var15, var18, 1.0F, 90.0F, dev.uwuclient.er.v.withAlpha(var2.color, 0.55F), 218103807);
      if (var2.flash > 0.01F) {
         var0.glow(0.0F, 0.0F, var28, var15, var18, 14.0F, dev.uwuclient.er.v.withAlpha(var2.color, 0.25F * var2.flash));
      }

      float var19 = var29 + 9.0F;
      var0.glowCircle(var29 + 4.0F, var19, 3.0F, 7.0F, dev.uwuclient.er.v.withAlpha(var2.color, 0.5F));
      var0.circle(var29 + 4.0F, var19, 3.0F, dev.uwuclient.er.v.withAlpha(var2.color, 1.0F));
      var0.text(
         dev.uwuclient.er.o.y.SEMIBOLD,
         k.name(var8.type),
         var29 + 14.0F,
         var19,
         12.5F,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      String var10000;
      if (var1.ghost) {
         var10000 = "Ghost";
      } else {
         switch (var8.source) {
            case WORLD:
               var10000 = "World";
               break;
            case CHUNK:
               var10000 = "Chunk";
               break;
            case UPDATE:
               var10000 = "Update";
               break;
            default:
               throw new MatchException(null, null);
         }
      }

      String var20 = var10000;
      chip(var0, var28 - var29, var19, var20.toUpperCase(Locale.ROOT), var1.ghost ? -34148 : var2.color);
      var19 += 17.0F;
      class_2338 var21 = class_2338.method_10092(var8.pos);
      int var22 = var8.chunkPackets + var8.updates + var8.events;
      String var23 = var21.method_10263()
         + ", "
         + var21.method_10264()
         + ", "
         + var21.method_10260()
         + "  ·  "
         + size(var8.bytes)
         + "  ·  "
         + var22
         + " "
         + B0.m90(var22, "packet", "packets")
         + "  ·  "
         + ago(var6 - var8.last);
      B0.m35();
      var0.text(
         dev.uwuclient.er.o.y.MEDIUM,
         B0.m34(dev.uwuclient.er.o.y.MEDIUM, var23, 10.5F, var28 - var29 * 2.0F, 0.0F),
         var29,
         var19,
         10.5F,
         dev.uwuclient.e7.w.TEXT_2,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      B0.m36();
      var19 += 9.0F;
      var0.rect(var29, var19, var28 - var29 * 2.0F, 1.0F, 352321535);
      var19 += 4.0F;
      if (var10.isEmpty()) {
         var19 += 8.0F;
         var0.text(
            dev.uwuclient.er.o.y.REGULAR,
            var9 == null ? "No data was sent" : "Empty",
            var29,
            var19,
            10.5F,
            dev.uwuclient.e7.w.TEXT_3,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
      } else {
         float var24 = 0.0F;
         B0.m35();

         for (String[] var26 : var10) {
            var24 = Math.max(var24, var0.textWidth(dev.uwuclient.er.o.y.MEDIUM, var26[0], 10.5F));
         }

         var24 = Math.min(var24, (var28 - var29 * 2.0F) * 0.45F);

         for (String[] var37 : var10) {
            var19 += var14;
            float var27 = var19 - var14 / 2.0F;
            var0.text(
               dev.uwuclient.er.o.y.MEDIUM,
               B0.m34(dev.uwuclient.er.o.y.MEDIUM, var37[0], 10.5F, var24, 0.0F),
               var29,
               var27,
               10.5F,
               dev.uwuclient.e7.w.TEXT_3,
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
            var0.text(
               dev.uwuclient.er.o.y.REGULAR,
               B0.m34(dev.uwuclient.er.o.y.REGULAR, var37[1], 10.5F, var28 - var29 * 2.0F - var24 - 10.0F, 0.0F),
               var29 + var24 + 10.0F,
               var27,
               10.5F,
               dev.uwuclient.e7.w.TEXT,
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
         }

         B0.m36();
         if (var11 > 0) {
            var19 += var14;
            B0.m35();
            var0.text(
               dev.uwuclient.er.o.y.MEDIUM,
               "+ " + var11 + " " + B0.m90(var11, "more key", "more keys"),
               var29,
               var19 - var14 / 2.0F,
               10.5F,
               dev.uwuclient.e7.w.TEXT_3,
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
            B0.m36();
         }
      }

      var0.popAlpha();
      var0.pop();
   }

   private static void chip(dev.uwuclient.er.w var0, float var1, float var2, String var3, int var4) {
      float var5 = var0.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var3, 9.0F, 0.08F);
      float var6 = var5 + 14.0F;
      float var7 = 16.0F;
      var0.roundRect(var1 - var6, var2 - var7 / 2.0F, var6, var7, var7 / 2.0F, dev.uwuclient.er.v.withAlpha(var4, 0.18F));
      var0.roundRectOutline(var1 - var6, var2 - var7 / 2.0F, var6, var7, var7 / 2.0F, 1.0F, dev.uwuclient.er.v.withAlpha(var4, 0.55F));
      var0.text(
         dev.uwuclient.er.o.y.SEMIBOLD,
         var3,
         var1 - var6 / 2.0F,
         var2,
         9.0F,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.CENTER,
         dev.uwuclient.er.o.z.MIDDLE,
         0.08F
      );
   }

   static String summary(class_2520 var0) {
      if (var0 instanceof class_2487 var3) {
         return "{ " + var3.method_10546() + " " + B0.m90(var3.method_10546(), "key", "keys") + " }";
      } else if (var0 instanceof class_2483 var2) {
         return "[ " + var2.size() + " " + B0.m90(var2.size(), "entry", "entries") + " ]";
      } else {
         String var1 = var0.toString();
         return var1.length() > 40 ? var1.substring(0, 39) + "…" : var1;
      }
   }

   private static String size(int var0) {
      return var0 < 1024 ? var0 + " B" : String.format(Locale.ROOT, "%.1f KB", var0 / 1024.0);
   }

   private static String ago(long var0) {
      long var2 = var0 / 1000000000L;
      if (var2 < 1L) {
         return B0.m50("just now");
      } else {
         return var2 < 60L ? var2 + "s" : var2 / 60L + "m";
      }
   }

   static String describe() {
      return MARKS.size() + " marks, aimed " + (aimed == null ? "none" : k.name(((j.e)aimed.data).record.type)) + "; " + h.describe();
   }

   static final class e {
      h.k record;
      boolean ghost;
      long pinged;
      boolean placed;
      float x;
      float y;
   }
}