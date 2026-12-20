package dev.uwuclient.ok;

import dev.uwuclient.er.v;
import dev.uwuclient.er.w;
import dev.uwuclient.loader.api.winter.B0;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Map.Entry;

final class g {
   private static final int ROWS = 5;
   private final dev.uwuclient.ex.z[] hover = new dev.uwuclient.ex.z[5];
   private final Object[] keys = new Object[5];

   g() {
      for (int var1 = 0; var1 < 5; var1++) {
         this.hover[var1] = dev.uwuclient.ex.z.smooth(0.0F);
         this.keys[var1] = new Object();
      }
   }

   void render(dev.uwuclient.e7.e.s var1, b var2, float var3, float var4, float var5, float var6, float var7, boolean var8) {
      w var9 = var1.canvas;
      l.card(var9, var3, var4, var5, var6, 0.0F);
      l.title(var9, "Records", "Your personal bests", var3, var4);
      String[] var10 = new String[]{"hourglass", "calendar-days", "flame", "zap", "map-pin"};
      String[] var11 = new String[]{"Longest session", "Busiest day", "Best streak", "Top speed", "Favourite place"};
      String[] var12 = new String[5];
      String[] var13 = new String[5];
      d.z var14 = var2.longest;
      var12[0] = var14 == null ? "—" : B0.m410(var14.totals.play);
      var13[0] = var14 == null ? "" : B0.m91(LocalDate.ofInstant(Instant.ofEpochMilli(var14.start), ZoneId.systemDefault()));
      Entry var15 = var2.busiest;
      var12[1] = var15 == null ? "—" : B0.m410(((p)var15.getValue()).play);
      var13[1] = var15 == null ? "" : B0.m405((LocalDate)var15.getKey());
      var12[2] = var2.bestStreak == 0 ? "—" : var2.bestStreak + (var2.bestStreak == 1 ? " day" : " days");
      var13[2] = var2.streak > 0 && var2.streak == var2.bestStreak ? "Going on now" : "";
      var12[3] = var2.data.topSpeed <= 0.0 ? "—" : B0.m420(var2.data.topSpeed);
      var13[3] = var2.data.topSpeed <= 0.0 ? "" : B0.m415(var2.data.topSpeed) + " a second";
      d.p var16 = var2.favourite;
      var12[4] = var16 == null ? "—" : var16.name;
      var13[4] = var16 == null ? "" : B0.m410(var16.play);
      float var17 = var4 + 60.0F;
      float var18 = Math.min(36.0F, (var6 - 70.0F) / 5.0F);

      for (int var19 = 0; var19 < 5; var19++) {
         float var20 = dev.uwuclient.ex.s.EMPHASIZED.apply(i.clamp01((var7 - 0.15F - var19 * 0.06F) / 0.5F));
         float var21 = var17 + var19 * var18;
         boolean var22 = var8 && var1.hover(this.keys[var19], var3 + 10.0F, var21, var5 - 20.0F, var18, dev.uwuclient.e7.e.s.a.ARROW);
         float var23 = this.hover[var19].target(var22 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
         var9.pushAlpha(var20);
         if (var23 > 0.01F) {
            var9.roundRect(var3 + 10.0F, var21 + 1.0F, var5 - 20.0F, var18 - 2.0F, 10.0F, v.withAlpha(-1, 0.04F * var23));
         }

         float var24 = var21 + var18 / 2.0F + (1.0F - var20) * 6.0F;
         float var25 = 24.0F;
         var9.roundRect(var3 + 20.0F, var24 - var25 / 2.0F, var25, var25, 7.0F, 318767103);
         var9.icon(var10[var19], var3 + 20.0F + var25 / 2.0F, var24, 12.0F, v.lerp(B0.m32(-4611329), B0.m32(-1012489), var19 / 4.0F));
         var9.text(
            dev.uwuclient.er.o.y.MEDIUM,
            var11[var19],
            var3 + 20.0F + var25 + 10.0F,
            var24,
            11.5F,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         float var26 = var3 + var5 - 20.0F;
         float var27 = var13[var19].isEmpty() ? 0.0F : var9.textWidth(dev.uwuclient.er.o.y.REGULAR, var13[var19], 10.0F) + 10.0F;
         float var28 = var5 - 40.0F - var25 - 10.0F - var9.textWidth(dev.uwuclient.er.o.y.MEDIUM, var11[var19], 11.5F) - 16.0F - var27;
         String var29 = B0.m34(dev.uwuclient.er.o.y.SEMIBOLD, var12[var19], 12.5F, Math.max(30.0F, var28), 0.0F);
         var9.text(
            dev.uwuclient.er.o.y.SEMIBOLD, var29, var26 - var27, var24, 12.5F, dev.uwuclient.e7.w.TEXT, dev.uwuclient.er.o.b.RIGHT, dev.uwuclient.er.o.z.MIDDLE
         );
         if (!var13[var19].isEmpty()) {
            var9.text(
               dev.uwuclient.er.o.y.REGULAR,
               var13[var19],
               var26,
               var24,
               10.0F,
               dev.uwuclient.e7.w.TEXT_3,
               dev.uwuclient.er.o.b.RIGHT,
               dev.uwuclient.er.o.z.MIDDLE
            );
         }

         var9.popAlpha();
      }
   }
}
