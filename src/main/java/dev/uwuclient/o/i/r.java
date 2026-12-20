package dev.uwuclient.o.i;

import java.util.Locale;

public final class r extends q {
   private static final float METER = 40.0F;
   private static final float METER_H = 3.5F;
   private static final float GAP = 7.0F;
   private static final float METER_SECONDS = 1.4F;
   private static final float LIMIT_KICK = 9.0F;
   private static final double PREVIEW_SPEED = 1.4;
   private static final String PREVIEW_DISTANCE = "24 m";
   private final dev.uwuclient.eb.k.y meter = this.mode(
      "meter", "Speed meter", "When the meter next to the speed shows", "On scroll", new String[]{"On scroll", "Always", "Never"}
   );
   private final dev.uwuclient.eb.k.v distance = this.bool("distance", "Distance", "How far the camera is from your body", false);
   private final dev.uwuclient.ex.z open = dev.uwuclient.ex.z.smooth(0.0F);
   private final dev.uwuclient.ex.z fill = dev.uwuclient.ex.z.smooth(0.0F);
   private final dev.uwuclient.ex.z push = new dev.uwuclient.ex.z(0.0F, 320.0F, 12.0F);
   private int seenChanges = -1;
   private int seenLimits = -1;
   private float changedAt = -100.0F;
   private String distanceText = "";
   private float extra;

   public r() {
      super("freecam_speed", "Freecam Speed", "Freecam's speed while the camera flies", "move-3d", 0.5, 0.0);
      this.enabledByDefault();
   }

   private static dev.uwuclient.e1.d freecam() {
      return dev.uwuclient.eb.y.FREECAM;
   }

   @Override
   protected boolean hasContent(dev.uwuclient.o.t var1) {
      return freecam().flying();
   }

   @Override
   protected String value(dev.uwuclient.o.t var1) {
      return speedText(freecam().speed.get());
   }

   @Override
   protected String sample() {
      return speedText(1.4);
   }

   private static String speedText(double var0) {
      int var2 = var0 >= 10.0 ? 0 : (Math.round(var0 * 100.0) % 10L != 0L ? 2 : 1);
      return String.format(Locale.ROOT, "%." + var2 + "f", var0);
   }

   @Override
   protected String label(dev.uwuclient.o.t var1) {
      return "×";
   }

   @Override
   protected void measure(dev.uwuclient.o.t var1, float[] var2) {
      dev.uwuclient.e1.d var3 = freecam();
      boolean var4 = var1.live() && var3.flying();
      if (var3.speedChanges() != this.seenChanges) {
         if (this.seenChanges >= 0) {
            this.changedAt = var1.time;
         }

         this.seenChanges = var3.speedChanges();
      }

      if (var3.limitHits() != this.seenLimits) {
         if (this.seenLimits >= 0) {
            this.changedAt = var1.time;
            this.push.impulse(this.fill.target() > 0.5F ? 9.0F : -9.0F);
         }

         this.seenLimits = var3.limitHits();
      }

      String var6 = this.meter.get();

      boolean var5 = switch (var6) {
         case "Always" -> true;
         case "Never" -> false;
         default -> !var4 || var1.time - this.changedAt < 1.4F;
      };
      float var8 = dev.uwuclient.ex.t.PANEL.dt(var1.dt);
      this.open.target(var5 ? 1.0F : 0.0F).update(var8);
      this.fill.target((float)(var4 ? var3.speedFraction() : dev.uwuclient.e1.d.fractionOf(1.4))).update(var8);
      this.push.update(var8);
      this.distanceText = var4 ? Math.round(var3.distance()) + " m" : "24 m";
      super.measure(var1, var2);
      float var9 = Math.max(0.0F, this.open.value());
      this.extra = 47.0F * var9;
      if (this.distance.enabled()) {
         this.extra = this.extra + (7.0F + dev.uwuclient.er.o.y.MEDIUM.width(stable(this.distanceText), 8.5F));
      }

      var2[0] += this.extra;
   }

   @Override
   protected void render(dev.uwuclient.er.w var1, dev.uwuclient.o.t var2) {
      super.render(var1, var2);
      float var3 = 10.0F;
      float var4 = this.contentWidth() - 7.0F - this.extra;
      if (this.distance.enabled()) {
         var4 += 7.0F;
         var4 += this.text(
            var1,
            dev.uwuclient.er.o.y.MEDIUM,
            this.distanceText,
            var4,
            var3 + 0.3F,
            8.5F,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }

      float var5 = Math.min(1.0F, Math.max(0.0F, this.open.value()));
      if (!(var5 <= 0.01F)) {
         var4 += 7.0F * var5;
         float var6 = 40.0F * var5;
         float var7 = var3 - 1.75F;
         float var8 = Math.max(3.5F, Math.min(var6, var6 * this.fill.value() + this.push.value()));
         var1.pushAlpha(var5);
         var1.roundRect(var4, var7, var6, 3.5F, 1.75F, dev.uwuclient.er.v.withAlpha(-1, 0.12F));
         var1.roundRectGradient(var4, var7, var8, 3.5F, 1.75F, 0.0F, dev.uwuclient.e7.w.VIOLET, dev.uwuclient.e7.w.PINK);
         var1.popAlpha();
      }
   }
}
