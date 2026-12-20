package dev.uwuclient.packages.client.ea;

import dev.uwuclient.ea.e;
import dev.uwuclient.eb.y;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.er.w;
import dev.uwuclient.er.o.b;
import dev.uwuclient.loader.vault.NativeModuleVault;
import dev.uwuclient.packages.client.e7.x;
import net.minecraft.class_310;

public final class z {
   private static final float LINGER = 1.1F;
   private static final t.j BLOCKS = t.j.unit(NativeModuleVault.literal(z.class, "qLE9XpbQ1rxN8ZdPFN35J/2NHli4hvdq8OXKxeRup8oWfcg="));
   private static float shown;

   private z() {
   }

   public static void render() {
      e var0 = y.FREELOOK;
      class_310 var1 = class_310.method_1551();
      dev.uwuclient.er.t var2 = dev.uwuclient.er.t.get();
      float var3 = var0.engaged() && var0.sinceScroll() < 1.1F && !y.ZOOM.active() ? 1.0F : 0.0F;
      shown = shown + (var3 - shown) * (1.0F - (float)Math.exp(-var2.delta() * (var3 > shown ? 18 : 9)));
      if (!(shown < 0.01F)
         && var1.field_1687 != null
         && var1.field_1724 != null
         && !var1.field_1690.field_1842
         && var1.field_1755 == null
         && var1.method_18506() == null) {
         w var4 = var2.hudCanvas();
         float var5 = var4.height() / 720.0F;
         double var6 = var0.wantedDistance();
         var4.push();
         var4.translate(var4.width() / 2.0F, var4.height() / 2.0F - 150.0F * var5);
         var4.scale(var5);
         var4.translate(0.0F, (1.0F - shown) * -6.0F);
         var4.pushAlpha(shown * 0.94F);
         var4.roundRect(-78.0F, -17.0F, 156.0F, 34.0F, 12.0F, x.tint(-888139748));
         var4.roundRectOutline(-78.0F, -17.0F, 156.0F, 34.0F, 12.0F, 0.8F, x.tint(852015359));
         var4.icon("scan-eye", -58.0F, -1.0F, 14.0F, dev.uwuclient.e7.w.PURPLE);
         var4.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            BLOCKS.apply(Math.round(var6 * 10.0) / 10.0),
            -42.0F,
            -1.0F,
            12.0F,
            dev.uwuclient.e7.w.TEXT,
            b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         double var8 = Math.log(var6 / 1.5) / Math.log(8.0);

         for (int var10 = 0; var10 < 7; var10++) {
            float var11 = 40 + var10 * 4;
            boolean var12 = var10 / 6.0 <= var8 + 1.0E-6;
            var4.line(var11, 3.0F, var11, 3.0F - (4.0F + var10 * 0.7F), 1.5F, var12 ? dev.uwuclient.e7.w.PURPLE : 905969663);
         }

         var4.popAlpha();
         var4.pop();
      }
   }

}
