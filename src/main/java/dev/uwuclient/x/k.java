package dev.uwuclient.x;

import dev.uwuclient.er.v;
import dev.uwuclient.er.o.b;
import java.util.ArrayList;
import java.util.List;

final class k extends dev.uwuclient.o.p {
   private static final float W = 196.0F;
   private static final float PAD = 8.0F;
   private static final float HEAD = 22.0F;
   private static final float ROW = 26.0F;
   private static final int ROWS = 3;
   private static final float DIAL = 18.0F;
   private final h owner;
   private final dev.uwuclient.ex.z rows = dev.uwuclient.ex.z.smooth(1.0F);
   private static final k.e[] SAMPLES = new k.e[]{
      new k.e("Likely base", "scan-search", "214 m north-east", 0.93F, 40.0F, true), new k.e("Hidden portal", "door-open", "480 m west", 0.82F, -95.0F, false)
   };

   k(h var1) {
      super("chunk_finder_card", "Chunk Finder", "The nearest finds and the way to go", "scan-search", 0.012, 0.42, var1, "card_", 0.6);
      this.owner = var1;
   }

   @Override
   protected boolean shown() {
      return this.owner.enabled() && this.owner.list.enabled();
   }

   @Override
   protected boolean hasContent(dev.uwuclient.o.t var1) {
      return var1.live() && !w.shown(var1.mc).isEmpty();
   }

   private int count(dev.uwuclient.o.t var1) {
      if (!var1.live()) {
         return SAMPLES.length;
      } else {
         int var2 = Math.min(3, w.shown(var1.mc).size());
         return var2 == 0 && var1.editing ? SAMPLES.length : var2;
      }
   }

   @Override
   protected void measure(dev.uwuclient.o.t var1, float[] var2) {
      int var3 = Math.max(1, this.count(var1));
      float var4 = this.rows.target(var3).update(dev.uwuclient.ex.t.PANEL.dt(var1.dt));
      var2[0] = 196.0F;
      var2[1] = 30.0F + var4 * 26.0F + 8.0F - 2.0F;
   }

   @Override
   protected void render(dev.uwuclient.er.w var1, dev.uwuclient.o.t var2) {
      float var3 = 30.0F + this.rows.value() * 26.0F + 8.0F - 2.0F;
      this.panel(var1, 0.0F, 0.0F, 196.0F, var3, 9.0F);
      int var4 = 0xFF000000 | this.owner.color.get();
      int var5 = v.lerp(var4, dev.uwuclient.e7.w.PINK, 0.35F) | 0xFF000000;
      float var6 = 16.0F;
      float var7 = 8.0F;
      float var8 = 8.0F + (16.0F - var6) / 2.0F;
      var1.glow(var7, var8, var6, var6, 5.0F, 7.0F, v.withAlpha(var5, 0.25F));
      var1.roundRectGradient(var7, var8, var6, var6, 5.0F, 135.0F, var4, var5);
      this.icon(var1, "scan-search", var7 + var6 / 2.0F, var8 + var6 / 2.0F, 9.5F, dev.uwuclient.e7.w.TEXT);
      this.text(
         var1,
         dev.uwuclient.er.o.y.SEMIBOLD,
         "Chunk Finder",
         var7 + var6 + 7.0F,
         var8 + var6 / 2.0F,
         8.5F,
         dev.uwuclient.e7.w.TEXT,
         b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      t var9 = w.survey();
      String var10 = var9 == null ? "starting" : (var9.masked() ? "hidden below Y " + var9.hideY() : "scanning");
      this.chip(var1, var10, 188.0F, var8 + var6 / 2.0F);
      List<k.d> var11 = this.list(var2);
      float var12 = 30.0F;
      var1.pushClip(0.0F, var12 - 2.0F, 196.0F, Math.max(0.0F, var3 - var12));

      for (k.d var14 : var11) {
         this.row(var1, var14, var12, var4, var5);
         var12 += 26.0F;
      }

      var1.popClip();
   }

   private List<k.d> list(dev.uwuclient.o.t var1) {
      ArrayList var2 = new ArrayList();
      List var3 = var1.live() ? w.shown(var1.mc) : List.of();
      if (!var3.isEmpty()) {
         float var14 = var1.player.method_36454();

         for (int var15 = 0; var15 < Math.min(3, var3.size()); var15++) {
            g var16 = (g)(Object)var3.get(var15);
            boolean var17 = w.tier(var16) == 2;
            double var8 = var16.x - var1.player.method_23317();
            double var10 = var16.z - var1.player.method_23321();
            float var12 = (float)Math.toDegrees(Math.atan2(-var8, var10));
            String var13 = Math.hypot(var8, var10) < 12.0 ? "you are above it" : w.distanceText(var1.mc, var16);
            var2.add(new k.d(var16.title(var17), var17 ? "scan-search" : var16.lead().icon, var13, var16.confidence(), var12 - var14, var17));
         }

         return var2;
      } else {
         if (!var1.live() || var1.editing) {
            for (k.e var7 : SAMPLES) {
               var2.add(new k.d(var7.title(), var7.icon(), var7.info(), var7.confidence(), var7.bearing(), var7.likely()));
            }
         }

         return var2;
      }
   }

   private void row(dev.uwuclient.er.w var1, k.d var2, float var3, int var4, int var5) {
      float var6 = var3 + 13.0F;
      float var7 = 17.0F;
      if (var2.likely()) {
         var1.glow(8.0F, var6 - 9.0F, 18.0F, 18.0F, 9.0F, 7.0F, v.withAlpha(var5, 0.3F));
         var1.roundRectGradient(8.0F, var6 - 9.0F, 18.0F, 18.0F, 9.0F, 135.0F, var4, var5);
      } else {
         var1.roundRect(8.0F, var6 - 9.0F, 18.0F, 18.0F, 9.0F, 486539263);
         var1.roundRectOutline(8.0F, var6 - 9.0F, 18.0F, 18.0F, 9.0F, 1.0F, v.withAlpha(var4, 0.55F));
      }

      var1.push();
      var1.rotateAround((float)Math.toRadians(var2.bearing()), var7, var6);
      this.icon(var1, "navigation-2", var7, var6, 9.0F, dev.uwuclient.e7.w.TEXT);
      var1.pop();
      float var8 = 34.0F;
      this.text(var1, dev.uwuclient.er.o.y.SEMIBOLD, var2.title(), var8, var6 - 5.0F, 8.5F, dev.uwuclient.e7.w.TEXT, b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
      this.text(var1, dev.uwuclient.er.o.y.MEDIUM, var2.info(), var8, var6 + 6.0F, 7.0F, dev.uwuclient.e7.w.TEXT_2, b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
      float var9 = 181.0F;
      var1.ring(var9, var6, 6.5F, 2.0F, 587202559);
      var1.arc(var9, var6, 6.5F, 2.0F, -90.0F, 360.0F * var2.confidence(), var4, var5, true);
   }

   private void chip(dev.uwuclient.er.w var1, String var2, float var3, float var4) {
      float var5 = var1.textWidth(dev.uwuclient.er.o.y.MEDIUM, var2, 6.5F) + 10.0F;
      var1.roundRect(var3 - var5, var4 - 6.0F, var5, 12.0F, 6.0F, 385875967);
      this.text(var1, dev.uwuclient.er.o.y.MEDIUM, var2, var3 - var5 / 2.0F, var4, 6.5F, dev.uwuclient.e7.w.TEXT_2, b.CENTER, dev.uwuclient.er.o.z.MIDDLE);
   }

   private record d(String title, String icon, String info, float confidence, float bearing, boolean likely) {
   }

   private record e(String title, String icon, String info, float confidence, float bearing, boolean likely) {
   }
}