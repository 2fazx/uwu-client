package dev.uwuclient.o6;

import dev.uwuclient.eb.y;
import dev.uwuclient.er.v;
import dev.uwuclient.er.w;
import dev.uwuclient.j.n;

final class m implements q {
   private static final int SEGMENTS = 36;
   private static final float LIFE = 1.7F;
   private static final int RINGS = 2;

   @Override
   public void draw(w var1, int var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      n var9 = y.JUMP_CIRCLES;
      dev.uwuclient.et.s var10 = dev.uwuclient.et.s.resolve(var9.palette.modes().get(var2), var9.color.argb());
      int var11 = 0xFF000000 | var10.first;
      int var12 = 0xFF000000 | var10.second;
      int var13 = 0xFF000000 | var10.accent;
      float var14 = var9.glow.floatValue();
      float var15 = var3 + var5 / 2.0F;
      float var16 = var4 + var6 * 0.6F;
      float var17 = Math.min(var5 * 0.44F, var6 * 1.05F);
      float var18 = 0.34F;
      var1.push();
      var1.translate(var15, var16);
      var1.scale(1.0F, var18);
      var1.softCircle(0.0F, 0.0F, var17 * 0.82F, var17 * 0.5F, v.withAlpha(var12, 0.08F + 0.08F * var7));

      for (int var19 = 0; var19 < 2; var19++) {
         float var20 = (var8 * (1.0F + 0.35F * var7) / 1.7F + var19 / 2.0F + var2 * 0.17F) % 1.0F;
         float var21 = 1.0F - var20;
         float var22 = 1.0F - var21 * var21 * var21;
         float var23 = var17 * (0.22F + 0.78F * var22);
         float var24 = smoothstep(0.0F, 0.07F, var20) * (1.0F - smoothstep(0.38F, 1.0F, var20));
         if (!(var24 < 0.01F)) {
            float var25 = 2.6F * (1.0F - 0.5F * var20) / var18 * 0.55F;
            float var26 = var8 * 40.0F + var19 * 97 + var22 * 70.0F + var2 * 30;
            var1.ring(0.0F, 0.0F, var23, var25 * (5.0F + 7.0F * var14), v.withAlpha(var12, 0.05F * var24 * (0.4F + var14)));
            var1.ring(0.0F, 0.0F, var23, var25 * (2.2F + 2.0F * var14), v.withAlpha(var11, 0.12F * var24 * (0.4F + var14)));

            for (int var27 = 0; var27 < 36; var27++) {
               float var28 = var27 / 36.0F;
               float var29 = (var27 + 1) / 36.0F;
               int var30 = v.withAlpha(gradient(var28, var11, var12, var13), var24);
               int var31 = v.withAlpha(gradient(var29, var11, var12, var13), var24);
               var1.arc(0.0F, 0.0F, var23, var25, var26 + var28 * 360.0F, 10.6F, var30, var31, false);
            }
         }
      }

      var1.pop();
   }

   private static int gradient(float var0, int var1, int var2, int var3) {
      float var4 = var0 * 3.0F;
      if (var4 < 1.0F) {
         return v.lerp(var1, var2, var4);
      } else {
         return var4 < 2.0F ? v.lerp(var2, var3, var4 - 1.0F) : v.lerp(var3, var1, var4 - 2.0F);
      }
   }

   private static float smoothstep(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }
}
