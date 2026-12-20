package dev.uwuclient.u.u;

import dev.uwuclient.qo;
import dev.uwuclient.f.t;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashMap;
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

final class w {
   static final List<w.e> CAMOS = List.of(
      new w.e("Galaxy", "galaxy", -13751750, 0.75F, new int[]{-15003080, -4952848, -727297}),
      new w.e("Lilac Pearl", "lilac_pearl", -4279591, 0.9F, new int[]{-4944913, -2324, -1451777}),
      new w.e("Fade", "fade", -13949134, 0.8F, new int[]{-8774688, -34104, -474806}),
      new w.e("Damascus", "damascus", -12894906, 0.9F, new int[]{-13355458, -4736058, -1775634}),
      new w.e("Ruby", "ruby", -14543333, 0.8F, new int[]{-12974832, -1826753, -30050}),
      new w.e("Arctic", "arctic", -3551012, 1.0F, new int[]{-2300690, -1, -9732198}),
      new w.e("Gold", "gold", -15264740, 0.85F, new int[]{-5080542, -9078, -15264740}),
      new w.e("Obsidian", "obsidian", -15462119, 0.85F, new int[]{-15791082, -14016192, -8765482})
   );
   private static final class_2960 WHITE = qo.id("textures/knife/white.png");
   private static final Vector3f SHEEN = new Vector3f(-0.29F, 0.52F, 0.8F).normalize();
   private static final int[] FORWARD = new int[]{0, 1, 2, 3};
   private static final int[] MIRRORED = new int[]{2, 1, 0, 3};
   private static volatile z model;
   private static volatile boolean failed;
   private static int[][][][] quads;
   private static int[][][][] used;
   private static float[] xyz = new float[0];
   private static float[] normals = new float[0];
   private static int[] colours = new int[0];
   static long spent;
   static long draws;
   static long since = System.nanoTime();

   private w() {
   }

   static w.e camo(String var0) {
      for (w.e var2 : CAMOS) {
         if (var2.name.equals(var0)) {
            return var2;
         }
      }

      return CAMOS.getFirst();
   }

   static z model() {
      z var0 = model;
      if (var0 == null && !failed) {
         synchronized (w.class) {
            if (model == null && !failed) {
               try (InputStream var2 = w.class.getResourceAsStream("/assets/uwuclient/knives/butterfly/model.bin")) {
                  if (var2 == null) {
                     throw new FileNotFoundException("assets/uwuclient/knives/butterfly/model.bin");
                  }

                  z var3 = z.read(var2);
                  int[][][][] var4 = new int[var3.parts.length][3][2][];
                  int[][][][] var5 = new int[var3.parts.length][3][2][];
                  int var6 = 0;

                  for (int var7 = 0; var7 < var3.parts.length; var7++) {
                     z.u var8 = var3.parts[var7];
                     var6 = Math.max(var6, var8.vertices());

                     for (int var9 = 0; var9 < 3; var9++) {
                        for (int var10 = 0; var10 < 2; var10++) {
                           int var11 = var10 == 0 ? 0 : 1;
                           int[] var12 = triangles(var8.triangles(var9), var8.mat, (byte)var11);
                           var4[var7][var9][var10] = pair(var12);
                           var5[var7][var9][var10] = used(var12, var8.vertices());
                        }
                     }
                  }

                  xyz = new float[var6 * 3];
                  normals = new float[var6 * 3];
                  colours = new int[var6];
                  quads = var4;
                  used = var5;
                  model = var3;
               } catch (Throwable var16) {
                  failed = true;
                  qo.LOGGER.error("uwu client could not read the butterfly knife", var16);
               }
            }

            return model;
         }
      } else {
         return var0;
      }
   }

   static void draw(
      z var0,
      int var1,
      float var2,
      float var3,
      w.e var4,
      class_4587 var5,
      class_11659 var6,
      int var7,
      int var8,
      boolean var9,
      Quaternionfc var10,
      boolean var11,
      boolean var12
   ) {
      Vector3f var13 = var10 == null ? SHEEN : var10.transform(new Vector3f(SHEEN));
      Matrix4f var14 = new Matrix4f();

      for (int var15 = 0; var15 < 3; var15++) {
         var5.method_22903();
         if (var15 == 1) {
            var5.method_34425(var0.hinge(var15, var2, var14));
         } else if (var15 == 2) {
            var5.method_34425(var0.hinge(var15, var3, var14));
         }

         z.u var16 = var0.parts[var15];
         int[][] var17 = quads[var15][var1];
         int[][] var18 = used[var15][var1];
         var6.method_73483(var5, class_12249.method_75994(WHITE), new w.l(var16, var17[0], var18[0], var4.steel, var4.shine, var7, var8, var13, var11, var12));
         var6.method_73483(var5, class_12249.method_75994(var4.texture()), new w.l(var16, var17[1], var18[1], -1, 0.35F, var7, var8, var13, var11, var12));
         if (var9) {
            var6.method_73483(var5, class_12249.method_75997(), (var5x, var6x) -> {
               glint(var16, var17[0], var18[0], var5x, var6x, var7, var12);
               glint(var16, var17[1], var18[1], var5x, var6x, var7, var12);
            });
         }

         var5.method_22909();
      }
   }

   static String timing() {
      long var0 = System.nanoTime();
      double var2 = Math.max(1.0E-9, (var0 - since) / 1.0E9);
      String var4 = String.format(
         Locale.ROOT,
         "%d shape draws in %.1f s: %.3f ms of every second, %.1f us a draw",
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

   private static void place(z.u var0, int[] var1, class_4665 var2) {
      Matrix4f var3 = var2.method_23761();
      Vector3f var4 = new Vector3f();
      float[] var5 = xyz;
      float[] var6 = normals;

      for (int var10 : var1) {
         int var11 = var10 * 3;
         var3.transformPosition(var0.pos[var11], var0.pos[var11 + 1], var0.pos[var11 + 2], var4);
         var5[var11] = var4.x;
         var5[var11 + 1] = var4.y;
         var5[var11 + 2] = var4.z;
         var2.method_56820(var0.nor[var11], var0.nor[var11 + 1], var0.nor[var11 + 2], var4);
         var6[var11] = var4.x;
         var6[var11 + 1] = var4.y;
         var6[var11 + 2] = var4.z;
      }
   }

   private static int[] triangles(int[] var0, byte[] var1, byte var2) {
      int var3 = 0;

      for (byte var4 = 0; var4 < var0.length; var4 += 3) {
         var3 += var1[var0[var4]] == var2 ? 1 : 0;
      }

      int[] var7 = new int[var3 * 3];
      int var5 = 0;

      for (byte var6 = 0; var6 < var0.length; var6 += 3) {
         if (var1[var0[var6]] == var2) {
            var7[var5++] = var0[var6];
            var7[var5++] = var0[var6 + 1];
            var7[var5++] = var0[var6 + 2];
         }
      }

      return var7;
   }

   static int[] pair(int[] var0) {
      int var1 = var0.length / 3;
      HashMap var2 = new HashMap(var1 * 4);

      for (int var3 = 0; var3 < var1; var3++) {
         for (int var4 = 0; var4 < 3; var4++) {
            var2.putIfAbsent(edge(var0[var3 * 3 + var4], var0[var3 * 3 + (var4 + 1) % 3]), var3);
         }
      }

      boolean[] var18 = new boolean[var1];
      int[] var19 = new int[var1 * 4];
      int var5 = 0;

      for (int var6 = 0; var6 < var1; var6++) {
         if (!var18[var6]) {
            var18[var6] = true;
            int var7 = -1;
            int var8 = 0;
            int var9 = 0;
            int var10 = 0;
            int var11 = 0;

            for (int var12 = 0; var12 < 3 && var7 < 0; var12++) {
               int var13 = var0[var6 * 3 + var12];
               int var14 = var0[var6 * 3 + (var12 + 1) % 3];
               Integer var15 = (Integer)var2.get(edge(var14, var13));
               if (var15 != null && !var18[var15]) {
                  for (int var16 = 0; var16 < 3; var16++) {
                     int var17 = var0[var15 * 3 + var16];
                     if (var17 != var13 && var17 != var14) {
                        var7 = var15;
                        var8 = var13;
                        var9 = var14;
                        var10 = var0[var6 * 3 + (var12 + 2) % 3];
                        var11 = var17;
                        break;
                     }
                  }
               }
            }

            if (var7 < 0) {
               var19[var5++] = var0[var6 * 3];
               var19[var5++] = var0[var6 * 3 + 1];
               var19[var5++] = var0[var6 * 3 + 2];
               var19[var5++] = var0[var6 * 3 + 2];
            } else {
               var18[var7] = true;
               var19[var5++] = var9;
               var19[var5++] = var10;
               var19[var5++] = var8;
               var19[var5++] = var11;
            }
         }
      }

      return Arrays.copyOf(var19, var5);
   }

   private static long edge(int var0, int var1) {
      return (long)var0 << 32 | var1 & 4294967295L;
   }

   private static int[] used(int[] var0, int var1) {
      boolean[] var2 = new boolean[var1];
      int var3 = 0;

      for (int var7 : var0) {
         if (!var2[var7]) {
            var2[var7] = true;
            var3++;
         }
      }

      int[] var8 = new int[var3];
      int var9 = 0;

      for (int var10 = 0; var10 < var1; var10++) {
         if (var2[var10]) {
            var8[var9++] = var10;
         }
      }

      return var8;
   }

   private static void glint(z.u var0, int[] var1, int[] var2, class_4665 var3, class_4588 var4, int var5, boolean var6) {
      place(var0, var2, var3);
      float[] var7 = xyz;
      float[] var8 = normals;
      int[] var9 = var6 && var3.method_23761().determinant3x3() < 0.0F ? MIRRORED : FORWARD;

      for (byte var10 = 0; var10 < var1.length; var10 += 4) {
         for (int var14 : var9) {
            int var15 = var1[var10 + var14];
            float var16 = var0.pos[var15 * 3];
            float var17 = var0.pos[var15 * 3 + 1];
            float var18 = var0.pos[var15 * 3 + 2];
            var4.method_23919(
               var7[var15 * 3],
               var7[var15 * 3 + 1],
               var7[var15 * 3 + 2],
               -1,
               (var16 + var18 * 0.5F) * 4.0F,
               var17 * 4.0F,
               class_4608.field_21444,
               var5,
               var8[var15 * 3],
               var8[var15 * 3 + 1],
               var8[var15 * 3 + 2]
            );
         }
      }
   }

   record e(String name, String file, int steel, float shine, int[] swatch) {
      class_2960 texture() {
         return qo.id("textures/knives/butterfly/" + this.file + ".png");
      }
   }

   private record l(z.u part, int[] quads, int[] used, int colour, float shine, int light, int overlay, Vector3f sheen, boolean display, boolean firstPerson)
      implements t {
      public void render(class_4665 var1, class_4588 var2) {
         long var3 = System.nanoTime();
         z.u var5 = this.part;
         w.place(var5, this.used, var1);
         float[] var6 = w.xyz;
         float[] var7 = w.normals;
         int[] var8 = w.colours;
         int var9 = this.colour >> 16 & 0xFF;
         int var10 = this.colour >> 8 & 0xFF;
         int var11 = this.colour & 0xFF;
         boolean var12 = this.colour == -1;
         float var13 = this.sheen.x;
         float var14 = this.sheen.y;
         float var15 = this.sheen.z;
         boolean var16 = this.display;

         for (int var20 : this.used) {
            float var21 = Math.abs(var7[var20 * 3] * var13 + var7[var20 * 3 + 1] * var14 + var7[var20 * 3 + 2] * var15);
            if (var12) {
               int var22 = var16 ? 255 : (int)(255.0F * (0.82F + 0.18F * var21));
               var8[var20] = 0xFF000000 | var22 << 16 | var22 << 8 | var22;
            } else if (var16) {
               float var36 = var21 * var21;
               float var23 = var36 * var36;
               float var24 = var23 * var23;
               float var25 = var24 * var23 * this.shine;
               float var26 = 1.0F + 0.35F * var36;
               int var27 = Math.min(255, (int)(var9 * var26 + 30.0F + var25 * 190.0F));
               int var28 = Math.min(255, (int)(var10 * var26 + 27.0F + var25 * 196.0F));
               int var29 = Math.min(255, (int)(var11 * var26 + 40.0F + var25 * 215.0F));
               var8[var20] = 0xFF000000 | var27 << 16 | var28 << 8 | var29;
            } else {
               float var37 = var21 * var21;
               float var39 = var37 * var37;
               float var41 = var39 * var39;
               float var43 = var41 * var41;
               float var45 = var43 * var41 * var39 * this.shine;
               float var46 = 0.85F + 0.3F * var37;
               int var47 = Math.min(255, (int)(var9 * var46 + var45 * 220.0F));
               int var48 = Math.min(255, (int)(var10 * var46 + var45 * 228.0F));
               int var30 = Math.min(255, (int)(var11 * var46 + var45 * 245.0F));
               var8[var20] = 0xFF000000 | var47 << 16 | var48 << 8 | var30;
            }
         }

         int[] var31 = this.firstPerson && var1.method_23761().determinant3x3() < 0.0F ? w.MIRRORED : w.FORWARD;
         int[] var32 = this.quads;
         float[] var33 = var5.uv;

         for (byte var34 = 0; var34 < var32.length; var34 += 4) {
            for (int var42 : var31) {
               int var44 = var32[var34 + var42];
               var2.method_23919(
                  var6[var44 * 3],
                  var6[var44 * 3 + 1],
                  var6[var44 * 3 + 2],
                  var8[var44],
                  var33[var44 * 2],
                  var33[var44 * 2 + 1],
                  this.overlay,
                  this.light,
                  var7[var44 * 3],
                  var7[var44 * 3 + 1],
                  var7[var44 * 3 + 2]
               );
            }
         }

         w.spent = w.spent + (System.nanoTime() - var3);
         w.draws++;
      }
   }
}
