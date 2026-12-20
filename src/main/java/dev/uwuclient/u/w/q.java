package dev.uwuclient.u.w;

import dev.uwuclient.qo;
import dev.uwuclient.f.t;
import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_11659;
import net.minecraft.class_12249;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4608;
import net.minecraft.class_4587.class_4665;
import org.joml.Matrix4f;
import org.joml.Vector3f;

final class q {
   private static final class_2960 WHITE = qo.id("textures/knife/white.png");
   static final Vector3f SHEEN = new Vector3f(-0.36F, 0.62F, 0.7F).normalize();
   private static final float TIGHT = 28.0F;
   private static final float BRIGHT = 0.62F;
   private static final int[] FORWARD = new int[]{0, 1, 2, 3};
   private static final int[] MIRRORED = new int[]{0, 3, 2, 1};

   private q() {
   }

   static void submit(
      g var0, dev.uwuclient.u.w.d.n var1, class_4587 var2, class_11659 var3, int var4, int var5, boolean var6, Vector3f var7, boolean var8, boolean var9
   ) {
      int var10 = var1.accent() ? accentTint() : -1;
      var3.method_73483(var2, class_12249.method_75982(var1.texture()), new q.z(var0, var10, var4, var5, var9));
      if (!B0.m39() && var1.shine() > 0.0F) {
         var3.method_73483(var2, class_12249.method_75974(WHITE, 0.0F, 0.0F), new q.d(var0, var1, var7, var8, var4, var9));
      }

      if (var6) {
         var3.method_73483(var2, class_12249.method_75997(), (var3x, var4x) -> glint(var0, var3x, var4x, var4, var9));
      }
   }

   private static int accentTint() {
      int var0 = B0.m49();
      int var1 = var0 >> 16 & 0xFF;
      int var2 = var0 >> 8 & 0xFF;
      int var3 = var0 & 0xFF;
      return 0xFF000000 | var1 + (255 - var1) / 5 << 16 | var2 + (255 - var2) / 5 << 8 | var3 + (255 - var3) / 5;
   }

   private static int[] order(class_4665 var0, boolean var1) {
      return var1 && var0.method_23761().determinant3x3() < 0.0F ? MIRRORED : FORWARD;
   }

   private static void glint(g var0, class_4665 var1, class_4588 var2, int var3, boolean var4) {
      int[] var5 = order(var1, var4);

      for (int var6 = 0; var6 < var0.quads; var6++) {
         for (int var10 : var5) {
            int var11 = var0.corners[var6 * 4 + var10];
            var2.method_56824(var1, var0.x[var11], var0.y[var11], var0.z[var11])
               .method_39415(-1)
               .method_22913((var0.x[var11] + var0.z[var11] * 0.5F) * 9.0F, var0.y[var11] * 9.0F)
               .method_22922(class_4608.field_21444)
               .method_60803(var3)
               .method_60831(var1, var0.nx[var11], var0.ny[var11], var0.nz[var11]);
         }
      }
   }

   private record d(g mesh, dev.uwuclient.u.w.d.n camo, Vector3f light, boolean flat, int packedLight, boolean firstPerson) implements t {
      public void render(class_4665 var1, class_4588 var2) {
         g var3 = this.mesh;
         Matrix4f var4 = var1.method_23761();
         float[] var5 = new float[var3.vertices];
         Vector3f var6 = new Vector3f();
         Vector3f var7 = new Vector3f();
         Vector3f var8 = new Vector3f();
         int var9 = this.packedLight >> 4 & 15;
         int var10 = this.packedLight >> 20 & 15;
         float var11 = 0.62F * this.camo.shine() * (0.12F + 0.88F * Math.max(var9, var10) / 15.0F);

         for (int var12 = 0; var12 < var3.vertices; var12++) {
            if (var3.part[var12] != 1) {
               var1.method_56820(var3.nx[var12], var3.ny[var12], var3.nz[var12], var7);
               if (this.flat) {
                  var8.set(0.0F, 0.0F, 1.0F);
               } else {
                  var4.transformPosition(var6.set(var3.x[var12], var3.y[var12], var3.z[var12]));
                  var8.set(var6).negate().normalize();
               }

               var8.add(this.light).normalize();
               float var13 = Math.max(0.0F, var7.dot(var8));
               if (!(var13 < 0.8F)) {
                  float var14 = 1.0F - 0.75F * var3.rough(var12);
                  var5[var12] = (float)Math.pow(var13, 28.0F * (0.4F + var14)) * var11 * (0.25F + 0.75F * var3.metal(var12)) * var14;
               }
            }
         }

         int var28 = this.camo.glow();
         float var29 = (var28 >> 16 & 0xFF) / 255.0F;
         float var30 = (var28 >> 8 & 0xFF) / 255.0F;
         float var15 = (var28 & 0xFF) / 255.0F;
         int[] var16 = q.order(var1, this.firstPerson);

         for (int var17 = 0; var17 < var3.quads; var17++) {
            int var18 = var3.corners[var17 * 4];
            int var19 = var3.corners[var17 * 4 + 1];
            int var20 = var3.corners[var17 * 4 + 2];
            int var21 = var3.corners[var17 * 4 + 3];
            if (!(var5[var18] + var5[var19] + var5[var20] + var5[var21] < 0.004F)) {
               for (int var25 : var16) {
                  int var26 = var3.corners[var17 * 4 + var25];
                  float var27 = Math.min(1.0F, var5[var26]);
                  var2.method_56824(var1, var3.x[var26], var3.y[var26], var3.z[var26])
                     .method_22915(var27 * var29, var27 * var30, var27 * var15, 1.0F)
                     .method_22913(0.5F, 0.5F)
                     .method_22922(class_4608.field_21444)
                     .method_60803(this.packedLight)
                     .method_60831(var1, var3.nx[var26], var3.ny[var26], var3.nz[var26]);
               }
            }
         }
      }
   }

   private record z(g mesh, int tint, int light, int overlay, boolean firstPerson) implements t {
      public void render(class_4665 var1, class_4588 var2) {
         g var3 = this.mesh;
         int[] var4 = q.order(var1, this.firstPerson);

         for (int var5 = 0; var5 < var3.quads; var5++) {
            for (int var9 : var4) {
               int var10 = var3.corners[var5 * 4 + var9];
               int var11 = this.tint != -1 && var3.part[var10] == 0 ? this.tint : -1;
               var2.method_56824(var1, var3.x[var10], var3.y[var10], var3.z[var10])
                  .method_39415(var11)
                  .method_22913(var3.u[var10], var3.v[var10])
                  .method_22922(this.overlay)
                  .method_60803(this.light)
                  .method_60831(var1, var3.nx[var10], var3.ny[var10], var3.nz[var10]);
            }
         }
      }
   }
}
