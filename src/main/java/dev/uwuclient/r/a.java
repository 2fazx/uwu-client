package dev.uwuclient.r;

import dev.uwuclient.mixin.M1605;
import dev.uwuclient.mixin.M1677;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import net.minecraft.class_1058;
import net.minecraft.class_1921;
import net.minecraft.class_4587;
import net.minecraft.class_5611;
import net.minecraft.class_630;
import net.minecraft.class_777;
import net.minecraft.class_12247.class_12337;
import net.minecraft.class_4587.class_4665;
import net.minecraft.class_630.class_593;
import net.minecraft.class_630.class_618;
import net.minecraft.class_630.class_628;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector3fc;

final class a {
   static final int FLOATS = 12;
   static final int EDGE = 1;
   static final int FOIL = 2;
   static final int ITEM = 4;
   private float[] data = new float[49152];
   private int[] lights = new int[4096];
   private int[] meta = new int[4096];
   private int vertices;
   private final List<a.o> runs = new ArrayList<>();
   private class_12337 runTexture;
   private int runFirst;
   private final Vector3f position = new Vector3f();
   private final Vector3f normal = new Vector3f();
   private final float[] quadUv = new float[8];
   private final float[] quadPositions = new float[12];

   void reset() {
      this.vertices = 0;
      this.runs.clear();
      this.runTexture = null;
   }

   boolean isEmpty() {
      return this.vertices == 0;
   }

   List<a.o> runs() {
      this.endRun();
      return this.runs;
   }

   float[] data() {
      return this.data;
   }

   int[] lights() {
      return this.lights;
   }

   int[] meta() {
      return this.meta;
   }

   int vertices() {
      return this.vertices;
   }

   void quads(class_4665 var1, List<class_777> var2, class_1921 var3, int var4, int var5, int var6) {
      if (!var2.isEmpty() && this.texture(var3)) {
         Matrix4f var7 = var1.method_23761();

         for (class_777 var9 : var2) {
            var1.method_56821(var9.comp_3723().method_68072(), this.normal);

            for (int var10 = 0; var10 < 4; var10++) {
               Vector3fc var11 = var9.method_76648(var10);
               var7.transformPosition(var11.x(), var11.y(), var11.z(), this.position);
               this.quadPositions[var10 * 3] = this.position.x;
               this.quadPositions[var10 * 3 + 1] = this.position.y;
               this.quadPositions[var10 * 3 + 2] = this.position.z;
               long var12 = var9.method_76649(var10);
               this.quadUv[var10 * 2] = class_5611.method_76641(var12);
               this.quadUv[var10 * 2 + 1] = class_5611.method_76642(var12);
            }

            int var14 = var6 | 4;
            if (edgeStrip(this.quadUv, var9.comp_3724())) {
               var14 |= 1;
            }

            this.quad(this.quadPositions, this.quadUv, this.normal, var4, var5, var14);
         }
      }
   }

   static boolean edgeStrip(float[] var0, class_1058 var1) {
      int var2 = var1.method_45851().method_45807();
      int var3 = var1.method_45851().method_45815();
      float var4 = Math.abs(var1.method_4577() - var1.method_4594()) / Math.max(1, var2);
      float var5 = Math.abs(var1.method_4575() - var1.method_4593()) / Math.max(1, var3);
      return edgeStrip(var0, var4, var5);
   }

   static boolean edgeStrip(float[] var0, float var1, float var2) {
      float var3 = Math.min(Math.min(var0[0], var0[2]), Math.min(var0[4], var0[6]));
      float var4 = Math.max(Math.max(var0[0], var0[2]), Math.max(var0[4], var0[6]));
      float var5 = Math.min(Math.min(var0[1], var0[3]), Math.min(var0[5], var0[7]));
      float var6 = Math.max(Math.max(var0[1], var0[3]), Math.max(var0[5], var0[7]));
      return var4 - var3 < var1 * 1.5F || var6 - var5 < var2 * 1.5F;
   }

   void part(class_630 var1, class_4587 var2, class_1921 var3, class_1058 var4, int var5, int var6, int var7, Set<class_630> var8) {
      if (this.texture(var3)) {
         this.walk(var1, var2, var4, var5, var6, var7, var8);
      }
   }

   private void walk(class_630 var1, class_4587 var2, class_1058 var3, int var4, int var5, int var6, Set<class_630> var7) {
      if (var1.field_3665 && !var7.contains(var1)) {
         M1605 var8 = (M1605)(Object)var1;
         var2.method_22903();
         var1.method_22703(var2);
         if (!var1.field_38456) {
            class_4665 var9 = var2.method_23760();
            Matrix4f var10 = var9.method_23761();

            for (class_628 var12 : var8.uwuclient$cubes()) {
               for (class_593 var16 : var12.field_3649) {
                  class_618[] var17 = var16.comp_3184();
                  if (var17.length == 4) {
                     var9.method_56821(var16.comp_3185(), this.normal);

                     for (int var18 = 0; var18 < 4; var18++) {
                        class_618 var19 = var17[var18];
                        var10.transformPosition(var19.method_74250(), var19.method_74251(), var19.method_74252(), this.position);
                        this.quadPositions[var18 * 3] = this.position.x;
                        this.quadPositions[var18 * 3 + 1] = this.position.y;
                        this.quadPositions[var18 * 3 + 2] = this.position.z;
                        float var20 = var19.comp_3187();
                        float var21 = var19.comp_3188();
                        if (var3 != null) {
                           var20 = var3.method_4580(var20);
                           var21 = var3.method_4570(var21);
                        }

                        this.quadUv[var18 * 2] = var20;
                        this.quadUv[var18 * 2 + 1] = var21;
                     }

                     this.quad(this.quadPositions, this.quadUv, this.normal, var4, var5, var6);
                  }
               }
            }
         }

         for (class_630 var23 : var8.uwuclient$children().values()) {
            this.walk(var23, var2, var3, var4, var5, var6, var7);
         }

         var2.method_22909();
      }
   }

   private boolean texture(class_1921 var1) {
      class_12337 var2 = (class_12337)((M1677)var1).uwuclient$setup().method_75926().get("Sampler0");
      if (var2 == null) {
         return false;
      } else {
         if (this.runTexture == null || this.runTexture.comp_5226() != var2.comp_5226()) {
            this.endRun();
            this.runTexture = var2;
            this.runFirst = this.vertices;
         }

         return true;
      }
   }

   private void endRun() {
      if (this.runTexture != null && this.vertices > this.runFirst) {
         this.runs.add(new a.o(this.runTexture, this.runFirst, this.vertices - this.runFirst));
      }

      this.runTexture = null;
   }

   private void quad(float[] var1, float[] var2, Vector3f var3, int var4, int var5, int var6) {
      float var7 = Math.min(Math.min(var2[0], var2[2]), Math.min(var2[4], var2[6]));
      float var8 = Math.max(Math.max(var2[0], var2[2]), Math.max(var2[4], var2[6]));
      float var9 = Math.min(Math.min(var2[1], var2[3]), Math.min(var2[5], var2[7]));
      float var10 = Math.max(Math.max(var2[1], var2[3]), Math.max(var2[5], var2[7]));
      if (this.vertices + 4 > this.meta.length) {
         int var11 = this.meta.length * 2;
         this.data = Arrays.copyOf(this.data, var11 * 12);
         this.lights = Arrays.copyOf(this.lights, var11);
         this.meta = Arrays.copyOf(this.meta, var11);
      }

      int var14 = var5 & 0xFF | (var6 & 0xFF) << 8;

      for (int var12 = 0; var12 < 4; var12++) {
         int var13 = this.vertices * 12;
         this.data[var13] = var1[var12 * 3];
         this.data[var13 + 1] = var1[var12 * 3 + 1];
         this.data[var13 + 2] = var1[var12 * 3 + 2];
         this.data[var13 + 3] = var2[var12 * 2];
         this.data[var13 + 4] = var2[var12 * 2 + 1];
         this.data[var13 + 5] = var3.x;
         this.data[var13 + 6] = var3.y;
         this.data[var13 + 7] = var3.z;
         this.data[var13 + 8] = var7;
         this.data[var13 + 9] = var9;
         this.data[var13 + 10] = var8;
         this.data[var13 + 11] = var10;
         this.lights[this.vertices] = var4;
         this.meta[this.vertices] = var14;
         this.vertices++;
      }
   }

   record o(class_12337 texture, int first, int count) {
   }
}
