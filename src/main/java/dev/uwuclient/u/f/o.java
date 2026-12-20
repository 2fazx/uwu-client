package dev.uwuclient.u.f;

import dev.uwuclient.qo;
import dev.uwuclient.f.t;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_11659;
import net.minecraft.class_12249;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4608;
import net.minecraft.class_4587.class_4665;
import org.joml.Matrix4f;
import org.joml.Quaternionfc;
import org.joml.Vector3f;

final class o {
   static final List<o.b> CAMOS = List.of(
      new o.b("Original", "original", -1, -1, -1, 1.0F, 1.0F, 1.0F, -9539984, -2499875),
      new o.b("Fade", "fade", -9237, -1, -1, 1.0F, 1.0F, 1.0F, -5751604, -615064),
      new o.b("Doppler", "doppler", -3029006, -7574644, -1, 1.0F, 1.0F, 1.0F, -15069906, -8831863),
      new o.b("Emerald", "emerald", -3673381, -9731984, -1, 1.0F, 1.0F, 1.0F, -13178488, -14052250),
      new o.b("Ruby", "ruby", -340788, -7578532, -1, 1.0F, 1.0F, 1.0F, -9038302, -839869),
      new o.b("Marble Fade", "marble", -1, -1, -1, 1.0F, 1.0F, 1.0F, -2675131, -15042),
      new o.b("Tiger Tooth", "tiger", -9324, -6392484, -1, 1.0F, 1.0F, 1.0F, -14018040, -407209),
      new o.b("Crimson Web", "web", -6384492, -10080722, -1, 0.7F, 0.55F, 1.0F, -13564409, -5697516),
      new o.b("Case Hardened", "case", -1, -1, -1, 1.0F, 1.0F, 1.0F, -10850344, -737197),
      new o.b("Damascus", "damascus", -1, -1, -1, 1.0F, 1.0F, 1.0F, -11579566, -1907477),
      new o.b("Night", "night", -11053218, -11780032, -3355444, 0.35F, 0.3F, 0.5F, -14869218, -7434600),
      new o.b("Gold", "gold", -13200, -5077648, -1, 1.0F, 1.0F, 1.0F, -5211614, -341911),
      new o.b("Lilac", "lilac", -1650177, -6388302, -1, 1.0F, 1.0F, 1.0F, -6917908, -3429385),
      new o.b("Frost", "frost", -2363137, -6379331, -1, 1.0F, 1.0F, 1.0F, -7425324, -1378817)
   );
   private static final Vector3f LIGHT = new Vector3f(0.35F, 0.75F, 0.55F).normalize();
   private static final Vector3f SHEEN = new Vector3f(-0.29F, 0.52F, 0.8F).normalize();
   private static final int[] FORWARD = new int[]{0, 1, 2, 3};
   private static final int[] MIRRORED = new int[]{2, 1, 0, 3};
   private static volatile x model;
   private static volatile boolean failed;
   private static float[] xyz = new float[0];
   private static float[] normals = new float[0];
   private static int[] colours = new int[0];
   static long spent;
   static long draws;
   static long since = System.nanoTime();

   private o() {
   }

   static o.b camo(String var0) {
      for (o.b var2 : CAMOS) {
         if (var2.name.equals(var0)) {
            return var2;
         }
      }

      return CAMOS.getFirst();
   }

   static class_2960 handle(int var0) {
      return qo.id("textures/knives/hunting/handle_" + var0 + ".png");
   }

   static int size(float var0) {
      return var0 > 520.0F ? 512 : (var0 > 260.0F ? 256 : (var0 > 130.0F ? 128 : 64));
   }

   static x model() {
      x var0 = model;
      if (var0 == null && !failed) {
         synchronized (o.class) {
            if (model == null && !failed) {
               try (InputStream var2 = o.class.getResourceAsStream("/assets/uwuclient/knives/hunting/model.bin")) {
                  if (var2 == null) {
                     throw new FileNotFoundException("assets/uwuclient/knives/hunting/model.bin");
                  }

                  x var3 = x.read(var2);
                  int var4 = 0;

                  for (x.y var8 : var3.parts) {
                     var4 = Math.max(var4, var8.vertices());
                  }

                  xyz = new float[var4 * 3];
                  normals = new float[var4 * 3];
                  colours = new int[var4];
                  model = var3;
               } catch (Throwable var12) {
                  failed = true;
                  qo.LOGGER.error("uwu client could not read the hunting knife", var12);
               }
            }

            return model;
         }
      } else {
         return var0;
      }
   }

   static void draw(
      x var0,
      float var1,
      o.b var2,
      int var3,
      class_4587 var4,
      class_11659 var5,
      int var6,
      int var7,
      boolean var8,
      o.j var9,
      Quaternionfc var10,
      boolean var11
   ) {
      Vector3f var12 = var9 == o.j.WORLD && var10 != null ? var10.transform(new Vector3f(LIGHT)) : LIGHT;
      class_2960 var13 = handle(var3);
      int[] var14 = var11 ? MIRRORED : FORWARD;

      for (int var15 = 0; var15 < var0.parts.length; var15++) {
         x.y var16 = var0.parts[var15];
         boolean var17 = var15 == 2;
         var4.method_22903();
         if (var17 && var1 != 0.0F) {
            var4.method_34425(new Matrix4f().rotationZ((float)Math.toRadians(var1)));
         }

         o.q var18 = new o.q(
            var16, var17, var2, var17 ? var2.gloss : var2.handleGloss, var17 ? var2.mirror : var2.mirror * 0.8F, var6, var7, var9, var12, var14
         );
         var5.method_73483(var4, class_12249.method_75994(var17 ? var2.blade(var3) : var13), var18);
         if (var8) {
            var5.method_73483(var4, class_12249.method_75997(), (var3x, var4x) -> glint(var16, var3x, var4x, var6, var14));
         }

         var4.method_22909();
      }
   }

   static String timing() {
      long var0 = System.nanoTime();
      double var2 = Math.max(1.0E-9, (var0 - since) / 1.0E9);
      String var4 = String.format(
         Locale.ROOT,
         "%d part draws in %.1f s: %.3f ms of every second, %.1f us a draw",
         draws,
         var2,
         spent / 1000000.0 / var2,
         draws == 0L ? 0.0 : spent / 1000.0 / draws
      );
      spent = 0L;
      draws = 0L;
      since = var0;
      return var4;
   }

   private static void place(x.y var0, class_4665 var1) {
      Matrix4f var2 = var1.method_23761();
      Vector3f var3 = new Vector3f();
      float[] var4 = xyz;
      float[] var5 = normals;
      int var6 = var0.vertices();

      for (int var7 = 0; var7 < var6; var7++) {
         int var8 = var7 * 3;
         var2.transformPosition(var0.pos[var8], var0.pos[var8 + 1], var0.pos[var8 + 2], var3);
         var4[var8] = var3.x;
         var4[var8 + 1] = var3.y;
         var4[var8 + 2] = var3.z;
         var1.method_56820(var0.nor[var8], var0.nor[var8 + 1], var0.nor[var8 + 2], var3);
         var5[var8] = var3.x;
         var5[var8 + 1] = var3.y;
         var5[var8 + 2] = var3.z;
      }
   }

   private static void glint(x.y var0, class_4665 var1, class_4588 var2, int var3, int[] var4) {
      place(var0, var1);
      float[] var5 = xyz;
      float[] var6 = normals;
      int[] var7 = var0.quads;

      for (byte var8 = 0; var8 < var7.length; var8 += 4) {
         for (int var12 : var4) {
            int var13 = var7[var8 + var12];
            float var14 = var0.pos[var13 * 3];
            float var15 = var0.pos[var13 * 3 + 1];
            float var16 = var0.pos[var13 * 3 + 2];
            var2.method_23919(
               var5[var13 * 3],
               var5[var13 * 3 + 1],
               var5[var13 * 3 + 2],
               -1,
               (var14 + var16 * 0.5F) * 3.0F,
               (var15 - var14 * 0.4F) * 3.0F,
               class_4608.field_21444,
               var3,
               var6[var13 * 3],
               var6[var13 * 3 + 1],
               var6[var13 * 3 + 2]
            );
         }
      }
   }

   record b(String name, String file, int steel, int wood, int dark, float gloss, float mirror, float handleGloss, int swatchA, int swatchB) {
      class_2960 blade(int var1) {
         return qo.id("textures/knives/hunting/blade/" + this.file + "_" + var1 + ".png");
      }

      int tint(int var1) {
         return var1 == 1 ? this.wood : (var1 == 2 ? this.dark : this.steel);
      }
   }

   static enum j {
      VIEW,
      WORLD,
      FLAT;
   }

   private record q(x.y part, boolean blade, o.b camo, float gloss, float mirror, int light, int overlay, o.j look, Vector3f lit, int[] order) implements t {
      public void render(class_4665 var1, class_4588 var2) {
         long var3 = System.nanoTime();
         x.y var5 = this.part;
         o.place(var5, var1);
         float[] var6 = o.xyz;
         float[] var7 = o.normals;
         int[] var8 = o.colours;
         float var9 = this.lit.x;
         float var10 = this.lit.y;
         float var11 = this.lit.z;
         int var12 = var5.vertices();

         for (int var13 = 0; var13 < var12; var13++) {
            int var14 = var13 * 3;
            float var15 = var5.metal[var13];
            float var16 = 1.0F;
            if (var15 > 0.001F) {
               float var17 = var7[var14];
               float var18 = var7[var14 + 1];
               float var19 = var7[var14 + 2];
               float var20;
               if (this.look == o.j.FLAT) {
                  float var21 = Math.abs(var17 * o.SHEEN.x + var18 * o.SHEEN.y + var19 * o.SHEEN.z);
                  float var22 = var21 * var21;
                  float var23 = var22 * var22;
                  float var24 = var23 * var23;
                  float var25 = var24 * var24;
                  var20 = 0.66F + 0.26F * var22 + 0.4F * var25 * var24 * this.gloss;
               } else {
                  float var49 = var6[var14];
                  float var51 = var6[var14 + 1];
                  float var52 = var6[var14 + 2];
                  float var53 = (float)Math.sqrt(var49 * var49 + var51 * var51 + var52 * var52);
                  if (var53 > 1.0E-6F) {
                     var49 /= var53;
                     var51 /= var53;
                     var52 /= var53;
                  }

                  float var54 = 2.0F * (var49 * var17 + var51 * var18 + var52 * var19);
                  float var26 = var49 - var54 * var17;
                  float var27 = var51 - var54 * var18;
                  float var28 = var52 - var54 * var19;
                  float var29 = Math.clamp((var27 * 0.5F + 0.5F - 0.3F) / 0.55F, 0.0F, 1.0F);
                  var29 = var29 * var29 * (3.0F - 2.0F * var29);
                  float var30 = 0.5F + 0.5F * var29;
                  float var31 = Math.max(0.0F, var26 * var9 + var27 * var10 + var28 * var11);
                  float var32 = var31 * var31;
                  float var33 = var32 * var32;
                  float var34 = var33 * var33;
                  float var35 = var34 * var34;
                  float var36 = var35 * var35;
                  var20 = 0.82F + (var30 - 0.82F) * this.mirror + 0.5F * var36 * var34 * this.gloss;
               }

               var16 = 1.0F + (Math.min(1.0F, var20) - 1.0F) * var15;
            }

            int var41 = this.blade ? -1 : this.camo.tint(var5.zone[var13]);
            int var43 = (int)((var41 >> 16 & 0xFF) * var16);
            int var45 = (int)((var41 >> 8 & 0xFF) * var16);
            int var47 = (int)((var41 & 0xFF) * var16);
            var8[var13] = 0xFF000000 | var43 << 16 | var45 << 8 | var47;
         }

         int[] var37 = this.order;
         int[] var38 = var5.quads;
         float[] var39 = var5.uv;

         for (byte var40 = 0; var40 < var38.length; var40 += 4) {
            for (int var48 : var37) {
               int var50 = var38[var40 + var48];
               var2.method_23919(
                  var6[var50 * 3],
                  var6[var50 * 3 + 1],
                  var6[var50 * 3 + 2],
                  var8[var50],
                  var39[var50 * 2],
                  var39[var50 * 2 + 1],
                  this.overlay,
                  this.light,
                  var7[var50 * 3],
                  var7[var50 * 3 + 1],
                  var7[var50 * 3 + 2]
               );
            }
         }

         o.spent = o.spent + (System.nanoTime() - var3);
         o.draws++;
      }
   }
}
