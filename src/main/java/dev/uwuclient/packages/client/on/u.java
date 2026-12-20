package dev.uwuclient.packages.client.on;

import dev.uwuclient.er.v;
import dev.uwuclient.er.w;
import dev.uwuclient.on.z;
import dev.uwuclient.packages.client.e7.x;

public final class u {
   private u() {
   }

   public static void draw(
      w var0, z var1, String var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11, boolean var12
   ) {
      if (!var1.hitMarker.enabled()) {
         var10 = 0.0F;
      }

      float var13 = var1.animation.is("Breathe") ? (float)Math.sin(var6 * 2.2F) * var1.breathing.floatValue() : 0.0F;
      float var14 = var1.gap.floatValue() + var7 * var1.spread.floatValue() + var8 * var1.kick.floatValue() + var13;
      float var15 = var1.length.floatValue();
      float var16 = var1.thickness.floatValue();
      float var17 = var14 + var15;
      int var18 = v.lerp(var1.primaryColor(), var1.targetColor.get(), var1.targetTint.enabled() ? var9 * 0.85F : 0.0F);
      int var19 = v.lerp(var1.secondaryColor(), var1.targetColor.get(), var1.targetTint.enabled() ? var9 * 0.7F : 0.0F);
      var18 = v.lerp(var18, -1, var10 * 0.65F);
      var0.push();
      var0.translate(var3, var4);
      var0.scale(var5 * var1.size.floatValue());
      var0.pushAlpha(var1.opacity.floatValue());

      for (int var20 = 0; var20 < 3; var20++) {
         float var21 = var16;
         int var22 = var18;
         int var23 = var19;
         if (var20 == 0) {
            if (var1.glow.floatValue() <= 0.0F) {
               continue;
            }

            var21 = var16 + 5.0F;
            var22 = var23 = v.withAlpha(var19, var1.glow.floatValue() * 0.13F);
         } else if (var20 == 1) {
            if (var1.outline.floatValue() <= 0.0F) {
               continue;
            }

            var21 = var16 + 2.0F * var1.outline.floatValue();
            var22 = var23 = x.tint(-536279277);
         }

         shape(var0, var2, var14, var15, var21, var22, var23);
         if (var1.dot.enabled() || var2.equals("Dot")) {
            float var24 = var16 * 0.52F + (var20 == 0 ? 2.5F : (var20 == 1 ? var1.outline.floatValue() : 0.0F));
            var0.circle(0.0F, 0.0F, var24, var22);
         }
      }

      if (var1.animation.is("Orbit")) {
         float var26 = var6 * 42.0F;
         var0.arc(0.0F, 0.0F, var17 + 4.0F, 1.1F, var26, 65.0F, v.fade(var19, 0.05F), var19, true);
         var0.arc(0.0F, 0.0F, var17 + 4.0F, 1.1F, var26 + 180.0F, 65.0F, v.fade(var18, 0.05F), var18, true);
      }

      if (var12 && var11 < 0.995F) {
         float var27 = var17 + (var1.animation.is("Orbit") ? 8 : 5);
         if (var1.cooldown.is("Bar")) {
            var0.roundRect(-8.0F, var27, 16.0F, 2.2F, 1.1F, x.tint(-1341585645));
            if (var11 > 0.01F) {
               var0.roundRect(-8.0F, var27, 16.0F * var11, 2.2F, 1.1F, var18);
            }
         } else {
            var0.ring(0.0F, 0.0F, var27, 1.8F, x.tint(-1610021101));
            var0.arc(0.0F, 0.0F, var27, 1.5F, -90.0F, var11 * 360.0F, var19, var18, true);
         }
      }

      if (var1.hitMarker.enabled() && var10 > 0.001F) {
         var0.pushAlpha(var10);
         float var28 = var17 + 4.0F + (1.0F - var10) * 3.0F;

         for (int var29 = 0; var29 < 4; var29++) {
            var0.push();
            var0.rotate((float)Math.toRadians(45 + var29 * 90));
            var0.line(var28, 0.0F, var28 + 4.0F, 0.0F, 3.0F, x.tint(-1341585645));
            var0.line(var28, 0.0F, var28 + 4.0F, 0.0F, 1.5F, x.tint(-4865), var19);
            var0.pop();
         }

         var0.popAlpha();
      }

      var0.popAlpha();
      var0.pop();
   }

   private static void shape(w var0, String var1, float var2, float var3, float var4, int var5, int var6) {
      float var7 = var2 + var3;
      switch (var1) {
         case "Vesper":
            for (int var14 = 0; var14 < 4; var14++) {
               var0.push();
               var0.rotate((float)Math.toRadians(var14 * 90));
               var0.line(var2, 0.0F, var7, -var3 * 0.52F, var4, var5, var6);
               var0.pop();
            }
            break;
         case "Cross":
            for (int var13 = 0; var13 < 4; var13++) {
               var0.push();
               var0.rotate((float)Math.toRadians(var13 * 90));
               var0.line(var2 + 1.0F, 0.0F, var2 + var3, 0.0F, var4, var5, var6);
               var0.pop();
            }
            break;
         case "Halo":
            for (int var12 = 0; var12 < 4; var12++) {
               var0.arc(0.0F, 0.0F, var2 + var3 * 0.7F, var4, var12 * 90 + 15, 60.0F, var5, var6, true);
            }
            break;
         case "Diamond":
            for (int var11 = 0; var11 < 4; var11++) {
               var0.push();
               var0.rotate((float)Math.toRadians(var11 * 90));
               var0.line(0.0F, -var7, var7, 0.0F, var4, var5, var6);
               var0.pop();
            }
            break;
         case "Brackets":
            for (int var10 = 0; var10 < 4; var10++) {
               var0.push();
               var0.rotate((float)Math.toRadians(var10 * 90));
               var0.line(var2, -var7, var7, -var7, var4, var5, var6);
               var0.line(var7, -var7, var7, -var2, var4, var6, var5);
               var0.pop();
            }
      }
   }

}
