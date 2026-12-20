package dev.uwuclient.ei;

import dev.uwuclient.o0.r;
import java.util.Locale;
import net.minecraft.class_10055;
import net.minecraft.class_4587;
import net.minecraft.class_591;
import org.joml.Matrix4f;
import org.joml.Vector3f;

final class a {
   float cx;
   float cy;
   float cz;
   final float[] corners = new float[24];
   float upX;
   float upY = 1.0F;
   float upZ;
   float forwardX;
   float forwardY;
   float forwardZ = 1.0F;
   float bodyUpX;
   float bodyUpY = 1.0F;
   float bodyUpZ;
   float px = 0.0625F;
   float halfWidth = 4.5F;
   boolean upsideDown;
   boolean gliding;
   boolean swimming;
   boolean hurt;
   boolean dying;
   boolean pictured;
   private final float[] bounds = new float[7];
   private final Matrix4f head = new Matrix4f();
   private final Vector3f v = new Vector3f();

   void measure(class_4587 var1, class_591 var2, class_10055 var3) {
      Matrix4f var4 = var1.method_23760().method_23761();
      var4.transformDirection(this.v.set(0.0F, -1.0F, 0.0F)).normalize();
      this.bodyUpX = this.v.x;
      this.bodyUpY = this.v.y;
      this.bodyUpZ = this.v.z;
      var1.method_22903();
      var2.method_63512().method_22703(var1);
      var2.field_3398.method_22703(var1);
      this.head.set(var1.method_23760().method_23761());
      var1.method_22909();
      q.bounds(var2, var3, this.bounds);
      r.raise(var3, this.bounds);
      this.from(this.head, this.bounds, 0.0625F);
      this.upsideDown = var3.field_53455;
      this.gliding = var3.field_53411;
      this.swimming = var3.field_53403 > 0.5F;
      this.hurt = var3.field_53460;
      this.dying = var3.field_53449 > 0.0F;
      this.pictured = false;
   }

   void picture(Matrix4f var1, float[] var2) {
      this.bodyUpX = 0.0F;
      this.bodyUpY = 1.0F;
      this.bodyUpZ = 0.0F;
      this.from(var1, var2, 1.0F);
      this.upsideDown = this.gliding = this.swimming = this.hurt = this.dying = this.pictured = false;
   }

   private void from(Matrix4f var1, float[] var2, float var3) {
      var1.transformPosition(this.v.set(0.0F, -4.0F * var3, 0.0F));
      this.cx = this.v.x;
      this.cy = this.v.y;
      this.cz = this.v.z;

      for (int var4 = 0; var4 < 8; var4++) {
         var1.transformPosition(this.v.set(var2[(var4 & 1) == 0 ? 0 : 3] * var3, var2[(var4 & 2) == 0 ? 1 : 4] * var3, var2[(var4 & 4) == 0 ? 2 : 5] * var3));
         this.corners[var4 * 3] = this.v.x;
         this.corners[var4 * 3 + 1] = this.v.y;
         this.corners[var4 * 3 + 2] = this.v.z;
      }

      var1.transformDirection(this.v.set(0.0F, -1.0F, 0.0F)).normalize();
      this.upX = this.v.x;
      this.upY = this.v.y;
      this.upZ = this.v.z;
      var1.transformDirection(this.v.set(0.0F, 0.0F, -1.0F)).normalize();
      this.forwardX = this.v.x;
      this.forwardY = this.v.y;
      this.forwardZ = this.v.z;
      float var6 = var1.transformDirection(this.v.set(var3, 0.0F, 0.0F)).length();
      float var5 = var1.transformDirection(this.v.set(0.0F, 0.0F, var3)).length();
      this.px = (var6 + var5) * 0.5F;
      this.halfWidth = var2[6];
   }

   String describe() {
      float[] var1 = this.bounds;
      return String.format(
         Locale.ROOT,
         "sources %s, box x %.1f..%.1f y %.1f..%.1f z %.1f..%.1f, half width %.1f",
         Integer.toBinaryString(q.sources),
         var1[0],
         var1[3],
         var1[1],
         var1[4],
         var1[2],
         var1[5],
         var1[6]
      );
   }

   float reach(float var1, float var2, float var3) {
      float var4 = 0.0F;

      for (int var5 = 0; var5 < 8; var5++) {
         float var6 = (this.corners[var5 * 3] - this.cx) * var1 + (this.corners[var5 * 3 + 1] - this.cy) * var2 + (this.corners[var5 * 3 + 2] - this.cz) * var3;
         var4 = Math.max(var4, var6);
      }

      return var4;
   }
}
