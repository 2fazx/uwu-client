package dev.uwuclient.f;

import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.uwuclient.mixin.M1605;
import dev.uwuclient.mixin.M1677;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.class_1058;
import net.minecraft.class_1268;
import net.minecraft.class_1921;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_5611;
import net.minecraft.class_630;
import net.minecraft.class_777;
import net.minecraft.class_11659.class_11660;
import net.minecraft.class_12247.class_12337;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_4587.class_4665;
import net.minecraft.class_630.class_593;
import net.minecraft.class_630.class_618;
import net.minecraft.class_630.class_628;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4f;

final class l {
   static final int FLOATS = 8;
   private float[] data = new float[8192];
   private int[] colors = new int[1024];
   private boolean[] outline = new boolean[1024];
   private int vertices;
   private final List<l.t> runs = new ArrayList<>();
   private class_1268 hand;
   private boolean sweeps = true;
   private class_12337 runTexture;
   private class_1268 runHand;
   private boolean runSweeps;
   private int runFirst;
   private final Vector3f position = new Vector3f();
   private final Vector3f normal = new Vector3f();
   private final l.n shapes = new l.n();
   private float[] scratch = new float[2048];

   void reset() {
      this.vertices = 0;
      this.runs.clear();
      this.runTexture = null;
      this.runHand = null;
      this.hand = null;
      this.sweeps = true;
   }

   void hand(class_1268 var1) {
      this.endRun();
      this.hand = var1;
      this.sweeps = true;
   }

   void sweeps(boolean var1) {
      if (var1 != this.sweeps) {
         this.endRun();
         this.sweeps = var1;
      }
   }

   List<l.t> runs() {
      this.endRun();
      return this.runs;
   }

   float[] data() {
      return this.data;
   }

   int[] colors() {
      return this.colors;
   }

   int vertices() {
      return this.vertices;
   }

   boolean has(class_1268 var1) {
      for (l.t var3 : this.runs()) {
         if (var3.hand == var1 && var3.sweeps) {
            return true;
         }
      }

      return false;
   }

   void quads(class_4665 var1, List<class_777> var2, int[] var3, class_1921 var4) {
      if (this.hand != null && !var2.isEmpty() && this.texture(var4)) {
         Matrix4f var5 = var1.method_23761();

         for (class_777 var7 : var2) {
            int var8 = var7.comp_3722();
            int var9 = trailColor(dev.uwuclient.f.n.of(var7.comp_3724()), var8 >= 0 && var8 < var3.length ? var3[var8] : -1);
            var1.method_56821(var7.comp_3723().method_68072(), this.normal);
            boolean var10 = var7.comp_3723().method_10166() != class_2351.field_11051;

            for (int var11 = 0; var11 < 4; var11++) {
               Vector3fc var12 = var7.method_76648(var11);
               var5.transformPosition(var12.x(), var12.y(), var12.z(), this.position);
               long var13 = var7.method_76649(var11);
               this.vertex(this.position, class_5611.method_76641(var13), class_5611.method_76642(var13), var9, this.normal, var10);
            }
         }
      }
   }

   void part(class_630 var1, class_4587 var2, class_1921 var3, class_1058 var4, int var5) {
      if (this.hand != null && this.texture(var3)) {
         this.walk(var1, var2, var4, trailColor(var4 != null ? dev.uwuclient.f.n.of(var4) : 0, var5));
      }
   }

   void shape(class_4665 var1, class_1921 var2, class_11660 var3) {
      if (this.hand != null && var2.method_23033() == class_5596.field_27382 && this.texture(var2)) {
         var3.render(var1, this.shapes);
         this.shapes.flush();
      }
   }

   private static int trailColor(int var0, int var1) {
      return var0 == 0 ? var1 & 16777215 | -2147483648 : dev.uwuclient.f.n.multiply(0xFF000000 | var0, var1) | 0xFF000000;
   }

   private void walk(class_630 var1, class_4587 var2, class_1058 var3, int var4) {
      if (var1.field_3665) {
         M1605 var5 = (M1605)(Object)var1;
         var2.method_22903();
         var1.method_22703(var2);
         if (!var1.field_38456) {
            class_4665 var6 = var2.method_23760();
            Matrix4f var7 = var6.method_23761();

            for (class_628 var9 : var5.uwuclient$cubes()) {
               for (class_593 var13 : var9.field_3649) {
                  var6.method_56821(var13.comp_3185(), this.normal);

                  for (class_618 var17 : var13.comp_3184()) {
                     var7.transformPosition(var17.method_74250(), var17.method_74251(), var17.method_74252(), this.position);
                     float var18 = var17.comp_3187();
                     float var19 = var17.comp_3188();
                     if (var3 != null) {
                        var18 = var3.method_4580(var18);
                        var19 = var3.method_4570(var19);
                     }

                     this.vertex(this.position, var18, var19, var4, this.normal, true);
                  }
               }
            }
         }

         for (class_630 var21 : var5.uwuclient$children().values()) {
            this.walk(var21, var2, var3, var4);
         }

         var2.method_22909();
      }
   }

   private boolean texture(class_1921 var1) {
      class_12337 var2 = (class_12337)((M1677)var1).uwuclient$setup().method_75926().get("Sampler0");
      if (var2 == null) {
         return false;
      } else {
         if (this.runTexture == null || this.runHand != this.hand || this.runSweeps != this.sweeps || this.runTexture.comp_5226() != var2.comp_5226()) {
            this.endRun();
            this.runTexture = var2;
            this.runHand = this.hand;
            this.runSweeps = this.sweeps;
            this.runFirst = this.vertices;
         }

         return true;
      }
   }

   private void endRun() {
      if (this.runTexture != null && this.runHand != null && this.vertices > this.runFirst) {
         this.runs.add(new l.t(this.runHand, this.runTexture, this.runFirst, this.vertices - this.runFirst, this.runSweeps));
      }

      this.runTexture = null;
      this.runHand = null;
   }

   private void vertex(Vector3f var1, float var2, float var3, int var4, Vector3f var5, boolean var6) {
      if (this.vertices == this.colors.length) {
         this.colors = Arrays.copyOf(this.colors, this.colors.length * 2);
         this.data = Arrays.copyOf(this.data, this.data.length * 2);
         this.outline = Arrays.copyOf(this.outline, this.outline.length * 2);
      }

      this.outline[this.vertices] = var6;
      int var7 = this.vertices * 8;
      this.data[var7] = var1.x;
      this.data[var7 + 1] = var1.y;
      this.data[var7 + 2] = var1.z;
      this.data[var7 + 3] = var2;
      this.data[var7 + 4] = var3;
      this.data[var7 + 5] = var5.x;
      this.data[var7 + 6] = var5.y;
      this.data[var7 + 7] = var5.z;
      this.colors[this.vertices] = var4;
      this.vertices++;
   }

   int hull(class_1268 var1, Matrix4f var2, float var3, float var4, float[] var5) {
      int var6 = 0;
      float[] var7 = this.scratch(this.vertices * 2);
      Vector4f var8 = new Vector4f();

      for (l.t var10 : this.runs()) {
         if (var10.hand == var1) {
            for (int var11 = var10.first; var11 < var10.first + var10.count; var11++) {
               if (this.outline[var11]) {
                  int var12 = var11 * 8;
                  var2.transform(var8.set(this.data[var12], this.data[var12 + 1], this.data[var12 + 2], 1.0F));
                  if (!(var8.w <= 1.0E-4F)) {
                     var7[var6 * 2] = (var8.x / var8.w * 0.5F + 0.5F) * var3;
                     var7[var6 * 2 + 1] = (0.5F - var8.y / var8.w * 0.5F) * var4;
                     var6++;
                  }
               }
            }
         }
      }

      return var6 < 3 ? 0 : convexHull(var7, var6, var5);
   }

   private float[] scratch(int var1) {
      if (this.scratch.length < var1) {
         this.scratch = new float[Math.max(var1, this.scratch.length * 2)];
      }

      return this.scratch;
   }

   static int convexHull(float[] var0, int var1, float[] var2) {
      Integer[] var3 = new Integer[var1];

      for (int var4 = 0; var4 < var1; var4++) {
         var3[var4] = var4;
      }

      Arrays.sort(
         var3,
         (var1x, var2x) -> var0[var1x * 2] != var0[var2x * 2]
            ? Float.compare(var0[var1x * 2], var0[var2x * 2])
            : Float.compare(var0[var1x * 2 + 1], var0[var2x * 2 + 1])
      );
      int[] var9 = new int[var1 * 2];
      int var5 = 0;

      for (int var6 = 0; var6 < var1; var6++) {
         int var7 = var3[var6];

         while (var5 >= 2 && cross(var0, var9[var5 - 2], var9[var5 - 1], var7) <= 0.0F) {
            var5--;
         }

         var9[var5++] = var7;
      }

      int var10 = var1 - 2;

      for (int var12 = var5 + 1; var10 >= 0; var10--) {
         int var8 = var3[var10];

         while (var5 >= var12 && cross(var0, var9[var5 - 2], var9[var5 - 1], var8) <= 0.0F) {
            var5--;
         }

         var9[var5++] = var8;
      }

      var10 = Math.min(var5 - 1, var2.length / 2);

      for (int var13 = 0; var13 < var10; var13++) {
         var2[var13 * 2] = var0[var9[var13] * 2];
         var2[var13 * 2 + 1] = var0[var9[var13] * 2 + 1];
      }

      return var10;
   }

   private static float cross(float[] var0, int var1, int var2, int var3) {
      return (var0[var2 * 2] - var0[var1 * 2]) * (var0[var3 * 2 + 1] - var0[var1 * 2 + 1])
         - (var0[var2 * 2 + 1] - var0[var1 * 2 + 1]) * (var0[var3 * 2] - var0[var1 * 2]);
   }

   boolean bounds(class_1268 var1, float[] var2) {
      boolean var3 = false;
      var2[0] = var2[1] = var2[2] = Float.POSITIVE_INFINITY;
      var2[3] = var2[4] = var2[5] = Float.NEGATIVE_INFINITY;

      for (l.t var5 : this.runs()) {
         if (var5.hand == var1 && var5.sweeps) {
            for (int var6 = var5.first; var6 < var5.first + var5.count; var6++) {
               int var7 = var6 * 8;

               for (int var8 = 0; var8 < 3; var8++) {
                  var2[var8] = Math.min(var2[var8], this.data[var7 + var8]);
                  var2[var8 + 3] = Math.max(var2[var8 + 3], this.data[var7 + var8]);
               }

               var3 = true;
            }
         }
      }

      return var3;
   }

   private final class n implements class_4588 {
      private boolean open;
      private float x;
      private float y;
      private float z;
      private float u;
      private float v;
      private float nx;
      private float ny = 1.0F;
      private float nz;
      private int color = -1;
      private final Vector3f at = new Vector3f();
      private final Vector3f facing = new Vector3f();

      public class_4588 method_22912(float var1, float var2, float var3) {
         this.flush();
         this.open = true;
         this.x = var1;
         this.y = var2;
         this.z = var3;
         this.u = this.v = this.nx = this.nz = 0.0F;
         this.ny = 1.0F;
         this.color = -1;
         return this;
      }

      public class_4588 method_1336(int var1, int var2, int var3, int var4) {
         this.color = var4 << 24 | var1 << 16 | var2 << 8 | var3;
         return this;
      }

      public class_4588 method_39415(int var1) {
         this.color = var1;
         return this;
      }

      public class_4588 method_22913(float var1, float var2) {
         this.u = var1;
         this.v = var2;
         return this;
      }

      public class_4588 method_60796(int var1, int var2) {
         return this;
      }

      public class_4588 method_22921(int var1, int var2) {
         return this;
      }

      public class_4588 method_22914(float var1, float var2, float var3) {
         this.nx = var1;
         this.ny = var2;
         this.nz = var3;
         return this;
      }

      public class_4588 method_75298(float var1) {
         return this;
      }

      void flush() {
         if (this.open) {
            this.open = false;
            l.this.vertex(
               this.at.set(this.x, this.y, this.z), this.u, this.v, this.color & 16777215 | -2147483648, this.facing.set(this.nx, this.ny, this.nz), true
            );
         }
      }
   }

   record t(class_1268 hand, class_12337 texture, int first, int count, boolean sweeps) {
   }
}
