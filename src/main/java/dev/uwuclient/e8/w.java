package dev.uwuclient.e8;

import dev.uwuclient.qo;
import dev.uwuclient.oq.q;
import java.nio.ByteBuffer;
import java.util.Locale;
import net.minecraft.class_10055;
import net.minecraft.class_10186;
import net.minecraft.class_10192;
import net.minecraft.class_10201;
import net.minecraft.class_1304;
import net.minecraft.class_1799;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4588;
import net.minecraft.class_5321;
import net.minecraft.class_591;
import net.minecraft.class_630;
import net.minecraft.class_742;
import net.minecraft.class_746;
import net.minecraft.class_7920;
import net.minecraft.class_8685;
import net.minecraft.class_9334;
import net.minecraft.class_10186.class_10190;
import net.minecraft.class_4587.class_4665;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class w {
   static final double DETAIL = 20.0;
   private static final float INSET = 0.02F;
   private static final Vector3f NORMAL = new Vector3f();
   private static final Vector3f POSITION = new Vector3f();
   private static final int[] SHADED = new int[4];
   private static final float[] BENT = new float[3];
   private static class_10201 equipment;
   private static final int HEIGHT = 0;
   private static final int HEAD_WIDTH = 1;
   private static final int HEAD_HEIGHT = 2;
   private static final int HEAD_DEPTH = 3;
   private static final int BODY_WIDTH = 4;
   private static final int BODY_DEPTH = 5;
   private static final int LEG_WIDTH = 6;
   private static final int LEG_DEPTH = 7;
   private static final float[] shown = new float[]{1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F};
   private static final float[] TARGET = new float[8];
   private static long easedAt;
   private static g.u devBuild;
   private static boolean bypass;
   private static boolean timing;
   private static long paintNanos;
   private static long paintQuads;
   private static long frames;
   private static long lastReport;
   private static final int[] TRIANGLES = new int[]{0, 1, 2, 0, 2, 3};

   private w() {
   }

   private static v module() {
      return dev.uwuclient.eb.y.SKINS_3D;
   }

   public static void pose(class_591 var0, class_10055 var1) {
      o var2 = (o)var0;
      if (var2.uwuclient$body()) {
         r.c var3 = voxels(var1, var2.uwuclient$slim());
         body(var0, var3 != null && var3.fullModel ? var3 : null);
         if (var3 == null) {
            clear(var0);
         } else if (var3.fullModel) {
            boolean var7 = f.moves(var1);
            if (var7 && var1.field_53410) {
               f.uncrouch(var0);
            }

            rig(var0, var3);
            if (var1.field_53410 && !var7) {
               var0.field_3398.field_3656 -= 2.0F;
               var0.field_3391.field_3656 -= 2.0F;
               var0.field_3401.field_3656 -= 2.0F;
               var0.field_27433.field_3656 -= 2.0F;
               var0.field_3392.field_3656 -= 2.0F;
               var0.field_3397.field_3656 -= 2.0F;
            }

            clear(var0);
            f.pose(var0, var1, var3);
         } else {
            boolean var4 = !covered(var1.field_55309, class_1304.field_6169);
            boolean var5 = !covered(var1.field_53418, class_1304.field_6174);
            boolean var6 = !covered(var1.field_53419, class_1304.field_6172);
            set(var0.field_3394, var4 ? var3.layers[0] : null);
            set(var0.field_3483, var5 && var6 ? var3.layers[1] : null);
            set(var0.field_3486, var5 ? var3.layers[2] : null);
            set(var0.field_3484, var5 ? var3.layers[3] : null);
            set(var0.field_3479, var6 ? var3.layers[4] : null);
            set(var0.field_3482, var6 ? var3.layers[5] : null);
         }
      }
   }

   public static void hand(class_591 var0, class_2960 var1, class_630 var2) {
      o var3 = (o)var0;
      boolean var4 = var2 == var0.field_27433;
      class_630 var5 = var4 ? var0.field_3484 : var0.field_3486;
      r.c var6 = var3.uwuclient$body() && module().enabled() && module().firstPerson.enabled() ? i.get(var1, var3.uwuclient$slim()) : null;
      set(var5, var6 == null ? null : var6.layers[var4 ? 3 : 2]);
      if (g.voxelModel(var1) != null) {
         r.c var7 = i.get(var1, var3.uwuclient$slim());
         set(var2, var7 == null ? null : var7.layers[var4 ? 3 : 2]);
         set(var5, null);
      } else {
         set(var2, null);
      }
   }

   public static void handPose(class_630 var0) {
      r.p var1 = ((y)(Object)var0).uwuclient$voxels();
      if (var1 != null) {
         var0.field_3656 = var0.field_3656 + Math.max(0.0F, 10.0F - var1.maxY);
      }

      if (var1 != null && var1.part == 2) {
         j.handPose(var0);
      }
   }

   private static r.c voxels(class_10055 var0, boolean var1) {
      if (module().enabled() && var0.field_53520 != null) {
         class_746 var2 = class_310.method_1551().field_1724;
         boolean var3 = var2 != null && var0.field_53528 == var2.method_5628();
         return var3 || module().others.enabled() && !(var0.field_53332 > 400.0) ? i.get(var0.field_53520.comp_1626().comp_3627(), var1) : null;
      } else {
         return null;
      }
   }

   private static void clear(class_591 var0) {
      set(var0.field_3394, null);
      set(var0.field_3483, null);
      set(var0.field_3486, null);
      set(var0.field_3484, null);
      set(var0.field_3479, null);
      set(var0.field_3482, null);
   }

   private static void body(class_591 var0, r.c var1) {
      set(var0.field_3398, var1 == null ? null : var1.layers[0]);
      set(var0.field_3391, var1 == null ? null : var1.layers[1]);
      set(var0.field_3401, var1 == null ? null : var1.layers[2]);
      set(var0.field_27433, var1 == null ? null : var1.layers[3]);
      set(var0.field_3392, var1 == null ? null : var1.layers[4]);
      set(var0.field_3397, var1 == null ? null : var1.layers[5]);
   }

   private static void joint(class_630 var0, r.c var1, int var2) {
      float[] var3 = r.PIVOT[var2];
      float[] var4 = var1.pivots[var2];
      float var5 = var4[0] / var3[0];
      var0.field_3657 *= var5;
      if (var2 == 2 || var2 == 3) {
         var0.field_3655 *= var5;
      }

      var0.field_3656 = var0.field_3656 + (var4[1] - var3[1]);
      var0.field_3655 = var0.field_3655 + (var4[2] - var3[2]);
   }

   public static void rig(class_591 var0, r.c var1) {
      joint(var0.field_3401, var1, 2);
      joint(var0.field_27433, var1, 3);
      joint(var0.field_3392, var1, 4);
      joint(var0.field_3397, var1, 5);
      float[] var2 = var1.pivots[0];
      float var3 = (float)Math.sin(var0.field_3391.field_3654);
      float var4 = (float)Math.cos(var0.field_3391.field_3654);
      var0.field_3398.field_3657 = var0.field_3391.field_3657 + var2[0];
      var0.field_3398.field_3656 = var0.field_3391.field_3656 + var4 * var2[1] - var3 * var2[2];
      var0.field_3398.field_3655 = var0.field_3391.field_3655 + var3 * var2[1] + var4 * var2[2];
      if (var1.rigidHead) {
         var0.field_3398.field_3654 = var0.field_3391.field_3654;
         var0.field_3398.field_3675 = var0.field_3391.field_3675;
         var0.field_3398.field_3674 = var0.field_3391.field_3674;
      } else {
         var0.field_3398.field_3654 = Math.clamp(var0.field_3398.field_3654, -0.35F, 0.4F);
         var0.field_3398.field_3675 = Math.clamp(var0.field_3398.field_3675, -0.7F, 0.7F);
      }
   }

   private static void set(class_630 var0, r.p var1) {
      ((y)(Object)var0).uwuclient$voxels(var1);
   }

   private static boolean covered(class_1799 var0, class_1304 var1) {
      return var0.method_7960() ? false : var1 == class_1304.field_6169 || armor(var0, var1);
   }

   private static boolean armor(class_1799 var0, class_1304 var1) {
      if (var0.method_7960()) {
         return false;
      } else {
         class_10192 var2 = (class_10192)var0.method_58694(class_9334.field_54196);
         if (var2 != null && var2.comp_3174() == var1 && !var2.comp_3176().isEmpty()) {
            class_10201 var3 = equipment;
            if (var3 == null) {
               return true;
            } else {
               class_10186 var4 = var3.method_64087((class_5321)var2.comp_3176().get());
               return !var4.method_63996(var1 == class_1304.field_6172 ? class_10190.field_54126 : class_10190.field_54125).isEmpty();
            }
         } else {
            return false;
         }
      }
   }

   public static void hideArmor(Object var0, class_10055 var1) {
      class_310 var2 = class_310.method_1551();
      if (var0 == var2.field_1724 && module().enabled() && module().hideArmor.enabled() && !var2.field_1690.method_31044().method_31034()) {
         if (armor(var1.field_55309, class_1304.field_6169)) {
            var1.field_55309 = class_1799.field_8037;
         }

         if (armor(var1.field_53418, class_1304.field_6174)) {
            var1.field_53418 = class_1799.field_8037;
         }

         if (armor(var1.field_53419, class_1304.field_6172)) {
            var1.field_53419 = class_1799.field_8037;
         }

         if (armor(var1.field_53420, class_1304.field_6166)) {
            var1.field_53420 = class_1799.field_8037;
         }
      }
   }

   public static void equipment(class_10201 var0) {
      equipment = var0;
   }

   public static void paint(r.p var0, class_4665 var1, class_4588 var2, int var3, int var4, int var5) {
      long var6 = timing ? System.nanoTime() : 0L;
      float var8 = shellThickness(var0);
      Matrix4f var9 = var1.method_23761();
      int var10 = var5 >>> 24;
      int var11 = var5 >>> 16 & 0xFF;
      int var12 = var5 >>> 8 & 0xFF;
      int var13 = var5 & 0xFF;

      for (int var14 = 0; var14 < 4; var14++) {
         float var15 = r.SHADE[var14];
         SHADED[var14] = var10 << 24 | Math.round(var11 * var15) << 16 | Math.round(var12 * var15) << 8 | Math.round(var13 * var15);
      }

      int[] var38 = var0.data;
      int[] var39 = var0.box;
      float var16 = var39[0];
      float var17 = var39[1];
      float var18 = var39[2];
      float var19 = var0.cellSize;
      boolean var20 = q.active();
      int var21 = 0;

      for (byte var22 = 0; var21 < var0.quads; var22 += 5) {
         int var23 = var38[var22];
         int[] var24 = r.NORMALS[var23 & 7];
         if (var20 && q.lower(var17 + var19 * ((var38[var22 + 1] >>> 8 & 0xFF) + (var38[var22 + 3] >>> 8 & 0xFF)) / 2.0F)) {
            q.turnNormal(var24[0], var24[1], var24[2], BENT);
            var1.method_56820(BENT[0], BENT[1], BENT[2], NORMAL);
         } else {
            var1.method_56820(var24[0], var24[1], var24[2], NORMAL);
         }

         float var25 = NORMAL.x;
         float var26 = NORMAL.y;
         float var27 = NORMAL.z;
         float var28 = var23 >>> 3 & 63;
         float var29 = var23 >>> 9 & 63;

         for (int var30 = 0; var30 < 4; var30++) {
            int var31 = var38[var22 + 1 + var30];
            float var32 = var16 + (var31 & 0xFF) * var19 + offset(var31 >>> 24, var8);
            float var33 = var17 + (var31 >>> 8 & 0xFF) * var19 + offset(var31 >>> 26, var8);
            float var34 = var18 + (var31 >>> 16 & 0xFF) * var19 + offset(var31 >>> 28, var8);
            if (var20) {
               q.map(var32, var33, var34, BENT);
               var32 = BENT[0];
               var33 = BENT[1];
               var34 = BENT[2];
            }

            var9.transformPosition(var32 / 16.0F, var33 / 16.0F, var34 / 16.0F, POSITION);
            int var35 = var23 >>> 23 + 2 * var30 & 3;
            float var36 = (var28 + ((var35 & 1) != 0 ? 0.98F : 0.02F)) / 64.0F;
            float var37 = (var29 + ((var35 & 2) != 0 ? 0.98F : 0.02F)) / 64.0F;
            var2.method_23919(POSITION.x, POSITION.y, POSITION.z, SHADED[var23 >>> 15 + 2 * var30 & 3], var36, var37, var4, var3, var25, var26, var27);
         }

         var21++;
      }

      if (timing) {
         paintNanos = paintNanos + (System.nanoTime() - var6);
         paintQuads = paintQuads + var0.quads;
      }
   }

   public static float shellThickness(r.p var0) {
      return r.THICKNESS[var0.part] * module().depth.floatValue();
   }

   private static float offset(int var0, float var1) {
      var0 &= 3;
      return var0 == 1 ? -var1 : (var0 == 2 ? var1 : 0.0F);
   }

   public static r.c voxelsOf(class_2960 var0, boolean var1) {
      return i.get(var0, var1);
   }

   public static r.c layers(class_8685 var0) {
      return module().enabled() ? i.get(var0.comp_1626().comp_3627(), var0.comp_1629() == class_7920.field_41122) : null;
   }

   public static int triangles(ByteBuffer var0, r.p var1, Matrix4f var2) {
      float var3 = r.THICKNESS[var1.part] * module().depth.floatValue();
      int var4 = 0;

      for (int var5 = 0; var5 < var1.quads && var0.remaining() >= 168; var5++) {
         int[] var6 = r.NORMALS[var1.normal(var5)];
         var2.transformDirection(NORMAL.set(var6[0], var6[1], var6[2])).normalize();
         byte var7 = (byte)Math.round(NORMAL.x * 127.0F);
         byte var8 = (byte)Math.round(NORMAL.y * 127.0F);
         byte var9 = (byte)Math.round(NORMAL.z * 127.0F);
         float var10 = var1.texelU(var5);
         float var11 = var1.texelV(var5);

         for (int var15 : TRIANGLES) {
            var2.transformPosition(
               POSITION.set(var1.coordinate(var5, var15, 0, var3), var1.coordinate(var5, var15, 1, var3), var1.coordinate(var5, var15, 2, var3))
            );
            int var16 = var1.uvCorner(var5, var15);
            var0.putFloat(POSITION.x).putFloat(POSITION.y).putFloat(POSITION.z);
            var0.putFloat((var10 + ((var16 & 1) != 0 ? 0.98F : 0.02F)) / 64.0F).putFloat((var11 + ((var16 & 2) != 0 ? 0.98F : 0.02F)) / 64.0F);
            byte var17 = (byte)Math.round(r.SHADE[var1.shade(var5, var15)] * 255.0F);
            var0.put(var17).put(var17).put(var17).put((byte)-1);
            var0.put(var7).put(var8).put(var9).put((byte)0);
            var4++;
         }
      }

      return var4;
   }

   public static class_8685 wear(class_742 var0, class_8685 var1) {
      if (!bypass && var0 == class_310.method_1551().field_1724) {
         return module().enabled() ? module().preset().dress(var1) : var1;
      } else {
         return var1;
      }
   }

   public static void size(Object var0, class_10055 var1) {
      if (var0 == class_310.method_1551().field_1724) {
         float var2 = shown[0];
         float var3 = var2 * (24.0F + 8.0F * shown[2]) / 32.0F;
         if (var2 != 1.0F || var3 != 1.0F) {
            var1.field_53453 *= var2;
            var1.field_53331 *= var3;
            if (var1.field_53338 != null) {
               var1.field_53338 = var1.field_53338.method_1021(var3);
            }
         }

         var1.field_61822 = var1.field_61822 * (var2 * (0.5F + 0.5F * shown[4]));
      }
   }

   public static void shape(class_591 var0, class_10055 var1) {
      class_746 var2 = class_310.method_1551().field_1724;
      if (var2 != null && var1.field_53528 == var2.method_5628()) {
         if (!plain()) {
            var0.field_3398.field_37938 = var0.field_3398.field_37938 * shown[1];
            var0.field_3398.field_37939 = var0.field_3398.field_37939 * shown[2];
            var0.field_3398.field_37940 = var0.field_3398.field_37940 * shown[3];
            var0.field_3391.field_37938 = var0.field_3391.field_37938 * shown[4];
            var0.field_3391.field_37940 = var0.field_3391.field_37940 * shown[5];
            float var3 = (4.0F * shown[4] + 1.0F) / 5.0F;
            var0.field_3401.field_3657 *= var3;
            var0.field_3401.field_3655 *= var3;
            var0.field_27433.field_3657 *= var3;
            var0.field_27433.field_3655 *= var3;
            var0.field_3392.field_3657 = var0.field_3392.field_3657 * shown[4];
            var0.field_3397.field_3657 = var0.field_3397.field_3657 * shown[4];
            var0.field_3392.field_37938 = var0.field_3392.field_37938 * shown[6];
            var0.field_3392.field_37940 = var0.field_3392.field_37940 * shown[7];
            var0.field_3397.field_37938 = var0.field_3397.field_37938 * shown[6];
            var0.field_3397.field_37940 = var0.field_3397.field_37940 * shown[7];
         }
      }
   }

   private static boolean plain() {
      for (float var3 : shown) {
         if (var3 != 1.0F) {
            return false;
         }
      }

      return true;
   }

   public static float yourHeight() {
      return shown[0];
   }

   public static float bodyWidth() {
      return shown[4];
   }

   public static float armSpread() {
      return (4.0F * shown[4] + 1.0F) / 5.0F;
   }

   public static void build(Matrix4f var0, int var1) {
      switch (var1) {
         case 0:
            var0.scale(shown[1], shown[2], shown[3]);
            break;
         case 1:
            var0.scale(shown[4], 1.0F, shown[5]);
         case 2:
         case 3:
         default:
            break;
         case 4:
         case 5:
            var0.scale(shown[6], 1.0F, shown[7]);
      }
   }

   public static float drawnHeight(Object var0) {
      return var0 == class_310.method_1551().field_1724 ? shown[0] : 1.0F;
   }

   private static void ease() {
      g var0 = module().enabled() && module().size.enabled() ? module().preset() : g.OWN;
      g.u var1 = devBuild != null && var0 != g.OWN ? devBuild : var0.build;
      float var2 = var0.height;
      TARGET[0] = var1.scale(var2);
      TARGET[1] = var1.headWidth();
      TARGET[2] = var1.headHeight();
      TARGET[3] = var1.headDepth();
      TARGET[4] = var1.bodyWidth();
      TARGET[5] = var1.bodyDepth();
      TARGET[6] = var1.legWidth();
      TARGET[7] = var1.legDepth();
      long var3 = System.nanoTime();
      float var5 = easedAt == 0L ? 1.0F : Math.min(0.25F, (float)(var3 - easedAt) / 1.0E9F);
      easedAt = var3;
      float var6 = 1.0F - (float)Math.exp(-var5 * 9.0F);

      for (int var7 = 0; var7 < shown.length; var7++) {
         shown[var7] = shown[var7] + (TARGET[var7] - shown[var7]) * var6;
         if (Math.abs(TARGET[var7] - shown[var7]) < 0.001F) {
            shown[var7] = TARGET[var7];
         }
      }
   }

   public static class_8685 own() {
      bypass = true;

      class_8685 var0;
      try {
         var0 = dev.uwuclient.ok.t.skin();
      } finally {
         bypass = false;
      }

      return var0;
   }

   static void release() {
   }

   public static void frame() {
      ease();
      if (timing) {
         frames++;
         long var0 = System.nanoTime();
         if (var0 - lastReport > 2000000000L) {
            if (frames > 0L) {
               qo.LOGGER
                  .info(
                     "3D Skins: {} quads and {} ms a frame over {} frames; {}",
                     new Object[]{paintQuads / frames, String.format(Locale.ROOT, "%.3f", paintNanos / 1000000.0 / frames), frames, i.stats()}
                  );
            }

            frames = 0L;
            paintQuads = 0L;
            paintNanos = 0L;
            lastReport = var0;
         }
      }
   }

   public static void reloaded() {
      m.close();
      i.clear();
   }

   public static void dev(String var0) {
      String[] var1 = var0.split(";", 2);
      String var2 = var1.length > 1 ? var1[1] : "";
      String var3 = var1[0];
      switch (var3) {
         case "wear":
            g var6 = g.byKey(var2);
            if (var6 != null) {
               module().skin.set(var6.label);
            }
            break;
         case "depth":
            module().depth.set(Double.parseDouble(var2));
            break;
         case "build":
            String[] var5 = var2.isEmpty() ? new String[0] : var2.split(";");
            devBuild = var5.length < 7
               ? null
               : new g.u(
                  Float.parseFloat(var5[0]),
                  Float.parseFloat(var5[1]),
                  Float.parseFloat(var5[2]),
                  Float.parseFloat(var5[3]),
                  Float.parseFloat(var5[4]),
                  Float.parseFloat(var5[5]),
                  Float.parseFloat(var5[6])
               );
            break;
         case "timing":
            timing = Boolean.parseBoolean(var2);
            lastReport = System.nanoTime();
            frames = 0L;
            paintQuads = 0L;
            paintNanos = 0L;
            break;
         case "clear":
            i.clear();
            break;
         case "habit":
            f.devHabit(Integer.parseInt(var2));
            break;
         case "log":
            qo.LOGGER.info("3D Skins: {}, wearing {}, depth {}", new Object[]{i.stats(), module().preset().label, module().depth.get()});
            break;
         default:
            qo.LOGGER.warn("3D Skins: unknown dev step {}", var0);
      }
   }
}
