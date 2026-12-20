package dev.uwuclient.o.i;


public final class v extends dev.uwuclient.o.p {
   private static final float HEIGHT = 20.0F;
   private static final float PAD = 7.0F;
   private static final float MARK = 12.0F;
   private static final float GLOW_PAD = 0.2F;
   private static final float WORD = 5.6F;
   private static final float WORD_GAP = 5.5F;
   private static dev.uwuclient.er.m.t logo;
   private static dev.uwuclient.er.m.t wordmark;
   private final dev.uwuclient.eb.k.y look = this.mode("look", "Style", null, "Logo", new String[]{"Logo", "Logo & name"});

   public v() {
      super("watermark", "Watermark", "The uwu client logo, small like your other pills", "sparkles", 0.0, 0.0);
      this.enabledByDefault();
   }

   private static void textures() {
      if (logo == null) {
         logo = dev.uwuclient.er.m.t.load("textures/brand/mark_hud.png");
         wordmark = dev.uwuclient.er.m.t.load("textures/brand/wordmark.png");
      }
   }

   private static float markWidth() {
      return 16.8F * logo.aspect() - 4.8F;
   }

   @Override
   protected boolean mergeable() {
      return true;
   }

   @Override
   protected float cornerRadius() {
      return 10.0F;
   }

   private boolean named() {
      return this.look.is("Logo & name");
   }

   @Override
   protected void measure(dev.uwuclient.o.t var1, float[] var2) {
      textures();
      float var3 = 7.0F + markWidth() + 7.0F;
      if (this.named()) {
         var3 += 5.5F + 5.6F * wordmark.aspect();
      }

      var2[0] = var3;
      var2[1] = 20.0F;
   }

   @Override
   protected void render(dev.uwuclient.er.w var1, dev.uwuclient.o.t var2) {
      textures();
      this.panel(var1, 0.0F, 0.0F, this.contentWidth(), 20.0F, 10.0F);
      float var3 = 10.0F;
      float var4 = markWidth();
      boolean var5 = this.needsShadow();
      if (var5) {
         var1.softCircle(7.0F + var4 / 2.0F, var3, 3.6000001F, 9.6F, 1073741824);
      }

      float var6 = 2.4F;
      var1.logo(logo, 7.0F - var6, var3 - 6.0F - var6, var4 + 2.0F * var6, 12.0F + 2.0F * var6, -1);
      if (this.named()) {
         float var7 = 7.0F + var4 + 5.5F;
         float var8 = 5.6F * wordmark.aspect();
         if (var5) {
            var1.shadow(var7 - 1.0F, var3 - 2.8F, var8 + 2.0F, 5.6F, 2.8F, 5.0F, dev.uwuclient.er.v.withAlpha(-16777216, 0.45F));
         }

         var1.image(wordmark, var7, var3 - 2.8F, var8, 5.6F, 0.0F, -218103809);
      }
   }
}
