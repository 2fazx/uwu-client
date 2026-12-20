package dev.uwuclient.c;

final class q {
   static final String OUTLINE = "Outline";
   static final String CORNERS = "Corners";
   static final String WALLS_SOFT = "Soft";
   static final String WALLS_BRIGHT = "Bright";
   static final String WALLS_HIDE = "Hide";
   String style = "Outline";
   float radius = 0.85F;
   float reach = 9.0F;
   float seen = 1.0F;
   float hidden = 0.5F;
   float self = 0.16F;
   float glint = 0.55F;
   float fill = 0.12F;
   float rim = 12.0F;
   float rimWeight = 0.58F;
   float fillSeen = 1.0F;
   float fillHidden = 0.45F;
   float fillSelf = 0.3F;
   float bracket = 0.28F;
   float glowMax = 10.0F;
   float glowWorld = 0.24F;
   float glowPeak = 0.85F;
   boolean tracers = true;
   float tracerRadius = 0.5F;
   float tracerStrength = 1.0F;
   float node = 1.5F;
   boolean arrows;
   float arrowRing = 64.0F;
   float arrowSize = 14.0F;
   float arrowReach = 5.0F;
   float arrowGlow = 0.4F;

   q boxes(i var1) {
      float var2 = var1.glow().floatValue();
      this.fill = Math.max(0.05F, Math.min(0.95F, var1.fill().floatValue()));
      this.glowMax = 2.0F + 16.0F * var2;
      this.glowWorld = 0.04F + 0.4F * var2;
      this.glowPeak = 0.85F;
      this.fillSeen = 1.0F;
      String var3 = var1.walls().get();

      this.fillHidden = switch (var3) {
         case "Bright" -> 1.0F;
         case "Hide" -> 0.0F;
         default -> 0.7F;
      };
      this.tracers(var1.tracers());
      return this;
   }

   q set(
      dev.uwuclient.eb.k.y var1,
      dev.uwuclient.eb.k.t var2,
      dev.uwuclient.eb.k.t var3,
      dev.uwuclient.eb.k.t var4,
      dev.uwuclient.eb.k.y var5,
      dev.uwuclient.eb.k.v var6
   ) {
      this.style = var1.get();
      float var7 = var3.floatValue();
      float var8 = var2.floatValue() * 0.5F;
      float var9 = var4.floatValue();
      this.radius = var8;
      this.reach = var8 + 1.0F + 12.0F * var7;
      this.glint = 0.25F + 0.45F * var7;
      this.rim = 5.0F + 13.0F * var7;
      this.rimWeight = 0.58F;
      this.fill = var9 * 0.5F;
      this.self = 0.16F;
      this.fillSelf = 0.3F;
      if (this.style.equals("Corners")) {
         this.fill = 0.0F;
         this.radius = var8 * 1.15F;
         this.reach = this.radius + 1.0F + 12.0F * var7;
         this.self = 0.12F;
      }

      String var10 = var5.get();
      switch (var10) {
         case "Bright":
            this.hidden = 1.0F;
            this.fillHidden = 1.0F;
            break;
         case "Hide":
            this.hidden = 0.0F;
            this.fillHidden = 0.0F;
            this.self = 0.0F;
            this.fillSelf = 0.0F;
            break;
         default:
            this.hidden = 0.55F;
            this.fillHidden = 0.5F;
      }

      this.tracers(var6);
      return this;
   }

   private void tracers(dev.uwuclient.eb.k.v var1) {
      this.tracers = var1.enabled();
      this.tracerRadius = 0.5F;
      this.node = 1.5F;
      this.arrows = false;
   }

   q arrows(boolean var1, float var2, float var3, float var4) {
      this.arrows = var1;
      this.arrowRing = var2;
      this.arrowSize = var3;
      this.arrowReach = var3 * (0.15F + 0.4F * var4);
      this.arrowGlow = 0.55F * var4;
      return this;
   }
}
