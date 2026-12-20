package dev.uwuclient.n;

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

final class k {
   static final int FLOATS = 8;
   private float[] data = new float[16384];
   private int[] slots = new int[2048];
   private int vertices;
   private final List<k.h> runs = new ArrayList<>();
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

   List<k.h> runs() {
      this.endRun();
      return this.runs;
   }

   float[] data() {
      return this.data;
   }

   int[] slots() {
      return this.slots;
   }

   int vertices() {
      return this.vertices;
   }

   void part(class_630 var1, class_4587 var2, class_1921 var3, class_1058 var4, int var5) {
      if (this.texture(var3)) {
         this.walk(var1, var2, var4, var5);
      }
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
                  class_618[] var14 = var13.comp_3184();
                  if (var14.length == 4) {
                     var6.method_56821(var13.comp_3185(), this.normal);
                     this.grow();

                     for (class_618 var18 : var14) {
                        var7.transformPosition(var18.method_74250(), var18.method_74251(), var18.method_74252(), this.position);
                        float var19 = var18.comp_3187();
                        float var20 = var18.comp_3188();
                        if (var3 != null) {
                           var19 = var3.method_4580(var19);
                           var20 = var3.method_4570(var20);
                        }

                        int var21 = this.vertices * 8;
                        this.data[var21] = this.position.x;
                        this.data[var21 + 1] = this.position.y;
                        this.data[var21 + 2] = this.position.z;
                        this.data[var21 + 3] = var19;
                        this.data[var21 + 4] = var20;
                        this.data[var21 + 5] = this.normal.x;
                        this.data[var21 + 6] = this.normal.y;
                        this.data[var21 + 7] = this.normal.z;
                        this.slots[this.vertices] = var4;
                        this.vertices++;
                     }
                  }
               }
            }
         }

         for (class_630 var23 : var5.uwuclient$children().values()) {
            this.walk(var23, var2, var3, var4);
         }

         var2.method_22909();
      }
   }

   private void grow() {
      if (this.vertices + 4 > this.slots.length) {
         int var1 = this.slots.length * 2;
         this.data = Arrays.copyOf(this.data, var1 * 8);
         this.slots = Arrays.copyOf(this.slots, var1);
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
         this.runs.add(new k.h(this.runTexture, this.runFirst, this.vertices - this.runFirst));
      }

      this.runTexture = null;
   }

   record h(class_12337 texture, int first, int count) {
   }
}
