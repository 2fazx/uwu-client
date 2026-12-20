package dev.uwuclient.m;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import dev.uwuclient.mixin.M1605;
import dev.uwuclient.mixin.M1676;
import dev.uwuclient.mixin.M1677;
import dev.uwuclient.mixin.M1768;
import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_10017;
import net.minecraft.class_12247;
import net.minecraft.class_12250;
import net.minecraft.class_1309;
import net.minecraft.class_1921;
import net.minecraft.class_2960;
import net.minecraft.class_3879;
import net.minecraft.class_4587;
import net.minecraft.class_5819;
import net.minecraft.class_630;
import net.minecraft.class_10017.class_11680;
import net.minecraft.class_12247.class_12248;
import net.minecraft.class_630.class_593;
import net.minecraft.class_630.class_618;
import net.minecraft.class_630.class_628;
import org.joml.Matrix4f;
import org.joml.Vector3f;

final class q {
   private static final class_1921 HIDDEN = class_1921.method_75940(
      "uwuclient_afterglow_hidden", class_12247.method_75927(dev.uwuclient.er.p.x.AFTERGLOW).method_75938()
   );
   static final int MAX_QUADS = 384;
   private static final int QUAD_FLOATS = 16;
   final class_1309 entity;
   final int seed;
   final h style;
   float age;
   float duration;
   float progress;
   float front;
   float charge;
   float flash;
   class_10017 state;
   boolean ghost;
   boolean preview;
   float bottom;
   float height = 1.8F;
   float yaw;
   float flip;
   double feetX;
   double feetY;
   double feetZ;
   float originX;
   float originY;
   float originZ;
   final float[] quads = new float[6144];
   int quadCount;
   float area;
   private long capturedFrame = -1L;
   private float lowest;
   private float highest;
   private final float[] body = new float[3];
   private final float[] corners = new float[12];
   private final Vector3f vertex = new Vector3f();
   float[] sparks;
   int sparkCount;
   int released;
   private final Map<class_1921, class_1921> types = new IdentityHashMap<>();
   private final class_12250 transform = new class_12250("uwuclient_afterglow", this::matrix);

   q(class_1309 var1, int var2, h var3) {
      this.entity = var1;
      this.seed = var2;
      this.style = var3;
   }

   boolean finished() {
      return this.progress >= 1.0F;
   }

   private Matrix4f matrix() {
      return new Matrix4f(
         this.originX,
         this.originY,
         this.originZ,
         this.front,
         this.height,
         this.yaw,
         this.flip,
         this.seed,
         x.packedFirst(),
         x.packedSecond(),
         x.packedAccent(),
         x.glow(),
         this.charge,
         this.flash,
         this.bottom,
         0.0F
      );
   }

   class_1921 swap(class_1921 var1) {
      class_1921 var2 = this.types.get(var1);
      if (var2 == null) {
         var2 = this.rebuild(var1);
         this.types.put(var1, var2 == null ? HIDDEN : var2);
      }

      return var2 == HIDDEN ? null : var2;
   }

   private class_1921 rebuild(class_1921 var1) {
      if (var1.method_23031() != dev.uwuclient.er.p.x.AFTERGLOW.getVertexFormat()) {
         return null;
      } else {
         M1676 var2 = (M1676)(Object)((M1677)var1).uwuclient$setup();
         Object var3 = var2.uwuclient$textures().get("Sampler0");
         if (var3 == null) {
            return null;
         } else {
            class_2960 var4 = ((M1768)var3).uwuclient$location();
            RenderPipeline var5 = var1.method_73243();
            RenderPipeline var6;
            if (var5.getBlendFunction().isEmpty()) {
               var6 = dev.uwuclient.er.p.x.AFTERGLOW;
            } else {
               if (!((BlendFunction)var5.getBlendFunction().get()).equals(BlendFunction.TRANSLUCENT)) {
                  return null;
               }

               var6 = var5.getShaderDefines().comp_3104().contains("EMISSIVE")
                  ? dev.uwuclient.er.p.x.AFTERGLOW_EMISSIVE
                  : dev.uwuclient.er.p.x.AFTERGLOW_TRANSLUCENT;
            }

            class_12248 var7 = class_12247.method_75927(var6)
               .method_75934("Sampler0", var4)
               .method_75933(this.transform)
               .method_75930(var2.uwuclient$layeringTransform());
            if (var6 != dev.uwuclient.er.p.x.AFTERGLOW_EMISSIVE) {
               var7.method_75928();
            }

            if (var2.uwuclient$sortOnUpload()) {
               var7.method_75937();
            }

            return class_1921.method_75940("uwuclient_afterglow", var7.method_75938());
         }
      }
   }

   List<class_11680> shadow(List<class_11680> var1) {
      float var2 = 1.0F - x.smoothstep(0.1F, 0.75F, this.progress);
      return var2 >= 1.0F
         ? var1
         : var1.stream()
            .map(var1x -> new class_11680(var1x.comp_4546(), var1x.comp_4547(), var1x.comp_4548(), var1x.comp_4549(), var1x.comp_4550() * var2))
            .toList();
   }

   <S> void capture(class_3879<? super S> var1, S var2, class_4587 var3, long var4) {
      if (this.capturedFrame != var4) {
         this.capturedFrame = var4;
         this.quadCount = 0;
         this.area = 0.0F;
         this.lowest = Float.POSITIVE_INFINITY;
         this.highest = Float.NEGATIVE_INFINITY;
      }

      if (this.quadCount < 384) {
         var1.method_2819(var2);
         this.walk(var1.method_63512(), var3);
      }
   }

   private void walk(class_630 var1, class_4587 var2) {
      M1605 var3 = (M1605)(Object)var1;
      List<class_628> var4 = var3.uwuclient$cubes();
      Map<String, class_630> var5 = var3.uwuclient$children();
      if (var1.field_3665 && (!var4.isEmpty() || !var5.isEmpty())) {
         var2.method_22903();
         var1.method_22703(var2);
         if (!var1.field_38456) {
            Matrix4f var6 = var2.method_23760().method_23761();

            for (class_628 var8 : var4) {
               for (class_593 var12 : var8.field_3649) {
                  class_618[] var13 = var12.comp_3184();

                  for (int var14 = 0; var14 < 4; var14++) {
                     var6.transformPosition(var13[var14].method_74250(), var13[var14].method_74251(), var13[var14].method_74252(), this.vertex);
                     this.corners[var14 * 3] = this.vertex.x - this.originX;
                     this.corners[var14 * 3 + 1] = this.vertex.y - this.originY;
                     this.corners[var14 * 3 + 2] = this.vertex.z - this.originZ;
                  }

                  this.quad();
               }
            }
         }

         for (class_630 var16 : var5.values()) {
            this.walk(var16, var2);
         }

         var2.method_22909();
      }
   }

   private void quad() {
      if (this.quadCount < 384) {
         float[] var1 = this.corners;
         float var2 = var1[3] - var1[0];
         float var3 = var1[4] - var1[1];
         float var4 = var1[5] - var1[2];
         float var5 = var1[9] - var1[0];
         float var6 = var1[10] - var1[1];
         float var7 = var1[11] - var1[2];
         float var8 = var3 * var7 - var4 * var6;
         float var9 = var4 * var5 - var2 * var7;
         float var10 = var2 * var6 - var3 * var5;
         float var11 = (float)Math.sqrt(var8 * var8 + var9 * var9 + var10 * var10);
         if (!(var11 < 1.0E-5F)) {
            int var12 = this.quadCount++ * 16;
            System.arraycopy(var1, 0, this.quads, var12, 12);
            this.quads[var12 + 12] = var8 / var11;
            this.quads[var12 + 13] = var9 / var11;
            this.quads[var12 + 14] = var10 / var11;
            this.quads[var12 + 15] = var11;
            this.area += var11;

            for (byte var13 = 0; var13 < 12; var13 += 3) {
               s.toBody(var1[var13], var1[var13 + 1], var1[var13 + 2], this.yaw, this.flip, this.body);
               this.lowest = Math.min(this.lowest, this.body[1]);
               this.highest = Math.max(this.highest, this.body[1]);
            }

            this.bottom = this.lowest;
            this.height = Math.max(this.highest - this.lowest, 0.2F);
         }
      }
   }

   void plan(int var1, class_5819 var2) {
      float[] var3 = new float[var1 * 4];
      long[] var4 = new long[var1];
      float var5 = 0.12F;

      for (int var6 = 0; var6 < var1; var6++) {
         int var7 = this.pick(var2.method_43057() * this.area);
         float var8 = var2.method_43057();
         float var9 = var2.method_43057();
         this.point(var7, var8, var9, this.vertex);
         s.toBody(this.vertex.x, this.vertex.y, this.vertex.z, this.yaw, this.flip, this.body);
         float var10 = s.field(this.body[0], this.body[1], this.body[2], this.bottom, this.height, this.seed) * (1.0F - var5) + var2.method_43057() * var5;
         var3[var6 * 4] = var7;
         var3[var6 * 4 + 1] = var8;
         var3[var6 * 4 + 2] = var9;
         var3[var6 * 4 + 3] = var10;
         var4[var6] = (long)Float.floatToRawIntBits(var10) << 32 | var6;
      }

      Arrays.sort(var4);
      this.sparks = new float[var1 * 4];

      for (int var11 = 0; var11 < var1; var11++) {
         System.arraycopy(var3, (int)var4[var11] * 4, this.sparks, var11 * 4, 4);
      }

      this.sparkCount = var1;
   }

   private int pick(float var1) {
      for (int var2 = 0; var2 < this.quadCount; var2++) {
         var1 -= this.quadArea(var2);
         if (var1 <= 0.0F) {
            return var2;
         }
      }

      return this.quadCount - 1;
   }

   void point(int var1, float var2, float var3, Vector3f var4) {
      float var5 = (1.0F - var2) * (1.0F - var3);
      float var6 = var2 * (1.0F - var3);
      float var7 = var2 * var3;
      float var8 = (1.0F - var2) * var3;
      int var9 = var1 * 16;
      float[] var10 = this.quads;
      var4.set(
         var10[var9] * var5 + var10[var9 + 3] * var6 + var10[var9 + 6] * var7 + var10[var9 + 9] * var8,
         var10[var9 + 1] * var5 + var10[var9 + 4] * var6 + var10[var9 + 7] * var7 + var10[var9 + 10] * var8,
         var10[var9 + 2] * var5 + var10[var9 + 5] * var6 + var10[var9 + 8] * var7 + var10[var9 + 11] * var8
      );
   }

   float normal(int var1, int var2) {
      return this.quads[var1 * 16 + 12 + var2];
   }

   float quadArea(int var1) {
      return this.quads[var1 * 16 + 15];
   }
}