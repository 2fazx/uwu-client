package dev.uwuclient.od;

import dev.uwuclient.mixin.M1605;
import dev.uwuclient.mixin.M1677;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.class_1058;
import net.minecraft.class_1921;
import net.minecraft.class_4587;
import net.minecraft.class_630;
import net.minecraft.class_12247.class_12337;
import net.minecraft.class_4587.class_4665;
import net.minecraft.class_630.class_593;
import net.minecraft.class_630.class_618;
import net.minecraft.class_630.class_628;
import org.joml.Matrix4f;
import org.joml.Vector3f;

final class y {
   static final int FLOATS = 8;
   static final int SKIN = 0;
   static final int ARMOUR = 1;
   static final int FABRIC = 2;
   private float[] data = new float[32768];
   private int[] meta = new int[4096];
   private int vertices;
   private final List<y.g> runs = new ArrayList<>();
   private class_12337 runTexture;
   private int runFirst;
   private final Vector3f position = new Vector3f();
   private final Vector3f normal = new Vector3f();

   void reset() {
      this.vertices = 0;
      this.runs.clear();
      this.runTexture = null;
   }

   boolean isEmpty() {
      return this.vertices == 0;
   }

   List<y.g> runs() {
      this.endRun();
      return this.runs;
   }

   float[] data() {
      return this.data;
   }

   int[] meta() {
      return this.meta;
   }

   int vertices() {
      return this.vertices;
   }

   void part(class_630 var1, class_4587 var2, class_1921 var3, class_1058 var4, int var5, int var6) {
      if (this.texture(var3)) {
         this.walk(var1, var2, var4, var5, var6);
      }
   }

   private void walk(class_630 var1, class_4587 var2, class_1058 var3, int var4, int var5) {
      if (var1.field_3665) {
         M1605 var6 = (M1605)(Object)var1;
         var2.method_22903();
         var1.method_22703(var2);
         if (!var1.field_38456) {
            class_4665 var7 = var2.method_23760();
            Matrix4f var8 = var7.method_23761();
            int var9 = var4 & 0xFF | (var5 & 0xFF) << 8;

            for (class_628 var11 : var6.uwuclient$cubes()) {
               for (class_593 var15 : var11.field_3649) {
                  class_618[] var16 = var15.comp_3184();
                  if (var16.length == 4) {
                     var7.method_56821(var15.comp_3185(), this.normal);
                     this.ensure(4);

                     for (class_618 var20 : var16) {
                        var8.transformPosition(var20.method_74250(), var20.method_74251(), var20.method_74252(), this.position);
                        float var21 = var20.comp_3187();
                        float var22 = var20.comp_3188();
                        if (var3 != null) {
                           var21 = var3.method_4580(var21);
                           var22 = var3.method_4570(var22);
                        }

                        int var23 = this.vertices * 8;
                        this.data[var23] = this.position.x;
                        this.data[var23 + 1] = this.position.y;
                        this.data[var23 + 2] = this.position.z;
                        this.data[var23 + 3] = var21;
                        this.data[var23 + 4] = var22;
                        this.data[var23 + 5] = this.normal.x;
                        this.data[var23 + 6] = this.normal.y;
                        this.data[var23 + 7] = this.normal.z;
                        this.meta[this.vertices] = var9;
                        this.vertices++;
                     }
                  }
               }
            }
         }

         for (class_630 var25 : var6.uwuclient$children().values()) {
            this.walk(var25, var2, var3, var4, var5);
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
         this.runs.add(new y.g(this.runTexture, this.runFirst, this.vertices - this.runFirst));
      }

      this.runTexture = null;
   }

   private void ensure(int var1) {
      if (this.vertices + var1 > this.meta.length) {
         int var2 = this.meta.length * 2;
         this.data = Arrays.copyOf(this.data, var2 * 8);
         this.meta = Arrays.copyOf(this.meta, var2);
      }
   }

   record g(class_12337 texture, int first, int count) {
   }
}
