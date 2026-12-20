package dev.uwuclient.s;

import com.mojang.blaze3d.textures.GpuTextureView;
import dev.uwuclient.er.w;
import dev.uwuclient.opt.EnumValues;

public final class a {
   private static final r[] DESIGNS = (r[])((r[])EnumValues.values(r.class));

   public static int count() {
      return DESIGNS.length;
   }

   public static String label(int var0) {
      return DESIGNS[var0].label;
   }

   public static String family(int var0) {
      return DESIGNS[var0].family;
   }

   public static int accent(int var0) {
      return DESIGNS[var0].accent;
   }

   public void draw(w var1, int var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      r var9 = DESIGNS[var2];
      float var10 = var6 * 0.86F;
      float var11 = var10 * 10.0F / 16.0F;
      if (var11 > var5 * 0.6F) {
         var11 = var5 * 0.6F;
         var10 = var11 * 16.0F / 10.0F;
      }

      float var12 = var3 + var5 / 2.0F;
      float var13 = var4 + (var6 - var10) / 2.0F - var7 * 2.0F;
      float var14 = 0.035F * (float)Math.sin(var8 * 1.3F + var2 * 0.9F) + 0.02F * var7 * (float)Math.sin(var8 * 3.1F);
      var1.glowCircle(var12, var13 + var10 * 0.5F, var11 * 0.45F, var11 * 1.05F, dev.uwuclient.er.v.withAlpha(var9.accent, 0.12F + 0.16F * var7));
      var1.push();
      var1.translate(var12, var13);
      var1.rotate(var14);
      var1.shadow(-var11 / 2.0F, 3.0F, var11, var10, 5.0F, 12.0F, 1711276032);
      GpuTextureView var15 = v.swatches();
      if (var15 != null) {
         float var16 = (float)var2 / DESIGNS.length;
         float var17 = (float)(var2 + 1) / DESIGNS.length;
         var1.image(var15, v.swatchSampler(), false, -var11 / 2.0F, 0.0F, var11, var10, var16, 0.0F, var17, 1.0F, 4.0F, -1);
      } else {
         var1.roundRectGradient(
            -var11 / 2.0F,
            0.0F,
            var11,
            var10,
            4.0F,
            90.0F,
            dev.uwuclient.er.v.lerp(var9.accent, -16777216, 0.35F),
            dev.uwuclient.er.v.lerp(var9.accent, -16777216, 0.75F)
         );
      }

      var1.roundRectGradient(-var11 / 2.0F, 0.0F, var11, var10 * 0.18F, 4.0F, 90.0F, 1073741824, 0);
      var1.roundRectGradient(-var11 / 2.0F, 0.0F, var11 * 0.35F, var10, 4.0F, 0.0F, dev.uwuclient.er.v.withAlpha(-1, 0.06F + 0.05F * var7), 16777215);
      var1.roundRectOutline(-var11 / 2.0F, 0.0F, var11, var10, 4.0F, 1.0F, dev.uwuclient.er.v.withAlpha(-1, 0.1F + 0.12F * var7));
      var1.pop();
   }
}
