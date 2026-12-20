package dev.uwuclient.e6;

import dev.uwuclient.mixin.M1605;
import dev.uwuclient.mixin.M1677;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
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

final class i {
   static final int FLOATS = 8;
   private float[] data = new float[32768];
   private int[] slots = new int[4096];
   private int vertices;
   private final List<i.u> runs = new ArrayList<>();
   private int slot = -1;
   private class_12337 runTexture;
   private int runFirst;
   private final Vector3f position = new Vector3f();
   private final Vector3f normal = new Vector3f();

   void reset() {
      this.vertices = 0;
      this.runs.clear();
      this.runTexture = null;
      this.slot = -1;
   }

   void body(int var1) {
      this.slot = var1;
   }

   List<i.u> runs() {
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

   void quads(class_4665 var1, List<class_777> var2, class_1921 var3) {
      if (this.slot >= 0 && !var2.isEmpty() && this.texture(var3)) {
         Matrix4f var4 = var1.method_23761();

         for (class_777 var6 : var2) {
            var1.method_56821(var6.comp_3723().method_68072(), this.normal);

            for (int var7 = 0; var7 < 4; var7++) {
               Vector3fc var8 = var6.method_76648(var7);
               var4.transformPosition(var8.x(), var8.y(), var8.z(), this.position);
               long var9 = var6.method_76649(var7);
               this.vertex(this.position, class_5611.method_76641(var9), class_5611.method_76642(var9), this.normal);
            }
         }
      }
   }

   void part(class_630 var1, class_4587 var2, class_1921 var3, class_1058 var4) {
      if (this.slot >= 0 && this.texture(var3)) {
         this.walk(var1, var2, var4);
      }
   }

   private void walk(class_630 var1, class_4587 var2, class_1058 var3) {
      if (var1.field_3665) {
         M1605 var4 = (M1605)(Object)var1;
         var2.method_22903();
         var1.method_22703(var2);
         if (!var1.field_38456) {
            class_4665 var5 = var2.method_23760();
            Matrix4f var6 = var5.method_23761();

            for (class_628 var8 : var4.uwuclient$cubes()) {
               for (class_593 var12 : var8.field_3649) {
                  var5.method_56821(var12.comp_3185(), this.normal);

                  for (class_618 var16 : var12.comp_3184()) {
                     var6.transformPosition(var16.method_74250(), var16.method_74251(), var16.method_74252(), this.position);
                     float var17 = var16.comp_3187();
                     float var18 = var16.comp_3188();
                     if (var3 != null) {
                        var17 = var3.method_4580(var17);
                        var18 = var3.method_4570(var18);
                     }

                     this.vertex(this.position, var17, var18, this.normal);
                  }
               }
            }
         }

         for (class_630 var20 : var4.uwuclient$children().values()) {
            this.walk(var20, var2, var3);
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
         this.runs.add(new i.u(this.runTexture, this.runFirst, this.vertices - this.runFirst));
      }

      this.runTexture = null;
   }

   private void vertex(Vector3f var1, float var2, float var3, Vector3f var4) {
      if (this.vertices == this.slots.length) {
         this.slots = Arrays.copyOf(this.slots, this.slots.length * 2);
         this.data = Arrays.copyOf(this.data, this.data.length * 2);
      }

      int var5 = this.vertices * 8;
      this.data[var5] = var1.x;
      this.data[var5 + 1] = var1.y;
      this.data[var5 + 2] = var1.z;
      this.data[var5 + 3] = var2;
      this.data[var5 + 4] = var3;
      this.data[var5 + 5] = var4.x;
      this.data[var5 + 6] = var4.y;
      this.data[var5 + 7] = var4.z;
      this.slots[this.vertices] = this.slot;
      this.vertices++;
   }

   record u(class_12337 texture, int first, int count) {
   }
}
