package dev.uwuclient.packages.client.qs;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.uwuclient.qs.t;
import java.util.Arrays;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_12137;
import net.minecraft.class_12206;
import net.minecraft.class_1664;
import net.minecraft.class_1944;
import net.minecraft.class_2338;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_7920;
import net.minecraft.class_8685;
import org.joml.Matrix4f;
import org.joml.Vector3f;

final class i {
   private static final float[] SHADE = new float[]{1.0F, 0.8F, 0.6F};
   private static final int MAX_VERTICES = 360;
   private static final float[][] XYZ = new float[3][1080];
   private static final float[][] UV = new float[3][720];
   private static final int[] COUNT = new int[3];
   private static float textureHeight = 64.0F;

   private i() {
   }

   static void render(WorldRenderContext var0, t.r var1, p var2, float var3, Matrix4f var4) {
      class_310 var5 = class_310.method_1551();
      if (var5.field_1724 != null && var5.field_1687 != null && !var5.field_1724.method_5767() && !f.capturing()) {
         float var6 = Math.clamp((xk.boarding(var3) - 0.66F) / 0.34F, 0.0F, 1.0F);
         if (!(var6 <= 0.0F)) {
            var6 = var6 * var6 * (3.0F - 2.0F * var6);
            class_8685 var7 = var5.field_1724.method_52814();
            GpuTextureView var8 = var5.method_1531().method_4619(var7.comp_1626().comp_3627()).method_71659();
            if (var8 != null) {
               boolean var9 = var8.getHeight(0) * 2 == var8.getWidth(0);
               textureHeight = var9 ? 32.0F : 64.0F;
               boolean var10 = var7.comp_1629() == class_7920.field_41122;
               Arrays.fill(COUNT, 0);
               arm(var5, var1, var2, 1, var6, var9, var10);
               arm(var5, var1, var2, -1, var6, var9, var10);
               float var11 = brightness(var5, var3);
               class_12137 var12 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);

               for (int var13 = 0; var13 < 3; var13++) {
                  if (COUNT[var13] != 0) {
                     r.drawTriangles(
                        var0, var8, var12, var4, Arrays.copyOf(XYZ[var13], COUNT[var13] * 3), Arrays.copyOf(UV[var13], COUNT[var13] * 2), var11 * SHADE[var13]
                     );
                  }
               }
            }
         }
      }
   }

   private static void arm(class_310 var0, t.r var1, p var2, int var3, float var4, boolean var5, boolean var6) {
      Vector3f var7 = var1.kind() == t.j.CAR ? onRim(var1, var2, var3) : onBar(var1, var2, var3);
      if (var7 != null) {
         boolean var8 = var1.kind() == t.j.CAR;
         Vector3f var9 = var1.eye();
         Vector3f var10 = new Vector3f(var9.x + var3 * (var8 ? 0.2F : 0.24F), var9.y - (var8 ? 0.36F : 0.3F), var9.z + (var8 ? -0.02F : 0.02F));
         Vector3f var11 = new Vector3f(var10).lerp(var7, var4);
         Vector3f var12 = new Vector3f(var10).lerp(var11, 0.5F).add(var3 * 0.05F, var8 ? -0.13F : -0.1F, 0.0F);
         Vector3f var13 = new Vector3f(var11).sub(var12).normalize();
         Vector3f var14 = new Vector3f(var11).sub(new Vector3f(var13).mul(0.055F));
         Vector3f var15 = new Vector3f(var11).add(new Vector3f(var13).mul(0.03F));
         int var16 = var6 ? 3 : 4;
         int var17 = var3 > 0 && !var5 ? 32 : 40;
         int var18 = var3 > 0 && !var5 ? 48 : 16;
         float var19 = 0.03F;
         box(var10, var12, var19 * 1.15F, var17, var18, var16, 0, 5, var3);
         box(var12, var14, var19, var17, var18, var16, 5, 10, var3);
         box(var14, var15, var19 * 1.3F, var17, var18, var16, 10, 12, var3);
         if (!var5 && var0.field_1724.method_74091(var3 > 0 ? class_1664.field_7568 : class_1664.field_7570)) {
            int var20 = var3 > 0 ? 48 : 40;
            int var21 = var3 > 0 ? 48 : 32;
            box(var10, var12, var19 * 1.15F + 0.004F, var20, var21, var16, 0, 5, var3);
            box(var12, var14, var19 + 0.004F, var20, var21, var16, 5, 10, var3);
         }
      }
   }

   private static Vector3f onRim(t.r var0, p var1, int var2) {
      t.o var3 = var0.steer();
      if (var3 == null) {
         return null;
      } else {
         Vector3f var4 = new Vector3f(var3.axis()).normalize();
         Vector3f var5 = new Vector3f(0.0F, 1.0F, 0.0F).sub(new Vector3f(var4).mul(var4.y)).normalize();
         Vector3f var6 = new Vector3f(var4).cross(var5);
         float var7 = var2 * 1.42F + Math.clamp(var1.steer * var3.ratio(), -0.9F, 0.9F);
         float var8 = class_3532.method_15362(var7) * var0.rimRadius();
         float var9 = class_3532.method_15374(var7) * var0.rimRadius();
         return new Vector3f(var3.pivot()).add(var5.x * var8 + var6.x * var9, var5.y * var8 + var6.y * var9, var5.z * var8 + var6.z * var9);
      }
   }

   private static Vector3f onBar(t.r var0, p var1, int var2) {
      Vector3f var3 = var2 > 0 ? var0.gripLeft() : var0.gripRight();
      if (var3 == null) {
         return null;
      } else {
         t.o var4 = var0.steer();
         if (var4 == null) {
            return new Vector3f(var3);
         } else {
            float var5 = (var0.bike() ? var1.wheelAngle : var1.steer) * var4.ratio();
            Vector3f var6 = var4.pivot();
            Vector3f var7 = var4.axis();
            return new Matrix4f()
               .translate(var6)
               .rotate(var5, var7.x, var7.y, var7.z)
               .translate(-var6.x, -var6.y, -var6.z)
               .transformPosition(new Vector3f(var3));
         }
      }
   }

   private static void box(Vector3f var0, Vector3f var1, float var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      Vector3f var9 = new Vector3f(var1).sub(var0).normalize();
      Vector3f var10 = new Vector3f(var9).cross(0.0F, 1.0F, 0.0F);
      if (var10.lengthSquared() < 1.0E-6F) {
         var10.set(1.0F, 0.0F, 0.0F);
      }

      var10.normalize();
      Vector3f var11 = new Vector3f(var10).cross(var9).normalize();
      Vector3f var12 = corner(var0, var10, var11, -var2, var2);
      Vector3f var13 = corner(var0, var10, var11, var2, var2);
      Vector3f var14 = corner(var0, var10, var11, var2, -var2);
      Vector3f var15 = corner(var0, var10, var11, -var2, -var2);
      Vector3f var16 = corner(var1, var10, var11, -var2, var2);
      Vector3f var17 = corner(var1, var10, var11, var2, var2);
      Vector3f var18 = corner(var1, var10, var11, var2, -var2);
      Vector3f var19 = corner(var1, var10, var11, -var2, -var2);
      float var20 = var4 + 4 + var6;
      float var21 = var4 + 4 + var7;
      float var22 = var3;
      float var23 = var3 + 4;
      float var24 = var3 + 4 + var5;
      float var25 = var3 + 8 + var5;
      quad(0, var12, var13, var17, var16, var25, var20, var25 + var5, var21);
      quad(2, var15, var14, var18, var19, var23, var20, var23 + var5, var21);
      quad(1, var13, var14, var18, var17, var8 > 0 ? var24 : var22, var20, (var8 > 0 ? var24 : var22) + 4.0F, var21);
      quad(1, var12, var15, var19, var16, var8 > 0 ? var22 : var24, var20, (var8 > 0 ? var22 : var24) + 4.0F, var21);
      quad(1, var12, var13, var14, var15, var3 + 4, var4, var3 + 4 + var5, var4 + 4);
      quad(1, var16, var17, var18, var19, var3 + 4 + var5, var4, var3 + 4 + 2 * var5, var4 + 4);
   }

   private static Vector3f corner(Vector3f var0, Vector3f var1, Vector3f var2, float var3, float var4) {
      return new Vector3f(var0.x + var1.x * var3 + var2.x * var4, var0.y + var1.y * var3 + var2.y * var4, var0.z + var1.z * var3 + var2.z * var4);
   }

   private static void quad(int var0, Vector3f var1, Vector3f var2, Vector3f var3, Vector3f var4, float var5, float var6, float var7, float var8) {
      vertex(var0, var1, var5, var6);
      vertex(var0, var2, var7, var6);
      vertex(var0, var3, var7, var8);
      vertex(var0, var1, var5, var6);
      vertex(var0, var3, var7, var8);
      vertex(var0, var4, var5, var8);
   }

   private static void vertex(int var0, Vector3f var1, float var2, float var3) {
      int var4 = COUNT[var0];
      if (var4 < 360) {
         XYZ[var0][var4 * 3] = var1.x;
         XYZ[var0][var4 * 3 + 1] = var1.y;
         XYZ[var0][var4 * 3 + 2] = var1.z;
         UV[var0][var4 * 2] = var2 / 64.0F;
         UV[var0][var4 * 2 + 1] = var3 / textureHeight;
         COUNT[var0] = var4 + 1;
      }
   }

   private static float brightness(class_310 var0, float var1) {
      class_2338 var2 = class_2338.method_49638(xk.renderPosition(var1).method_1031(0.0, 1.0, 0.0));
      float var3 = var0.field_1687.method_8314(class_1944.field_9284, var2) / 15.0F;
      float var4 = var0.field_1687.method_8314(class_1944.field_9282, var2) / 15.0F;
      float var5 = (Float)var0.field_1773.method_19418().method_75756().method_75689(class_12206.field_64340, var1) * (float) (Math.PI / 180.0);
      float var6 = var0.field_1687.method_8597().comp_642() ? Math.clamp(class_3532.method_15362(var5) * 3.0F + 0.25F, 0.0F, 1.0F) : 0.0F;
      return Math.clamp(0.3F + var3 * (0.13F + 0.58F * var6) + var4 * 0.65F, 0.3F, 1.0F);
   }

}
