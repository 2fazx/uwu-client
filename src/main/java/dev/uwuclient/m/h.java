package dev.uwuclient.m;

import java.util.List;

final class h {
   static final int ORB = 0;
   static final int SPARKLE = 1;
   static final int PETAL = 2;
   static final h MOTES = new h("Motes", 0)
      .size(0.018F, 0.036F)
      .life(1.1F, 2.3F)
      .launch(0.12F, 0.32F, 0.3F, 0.7F)
      .motion(0.75F, 1.5F, 0.22F)
      .look(0.25F, 0.95F, 1.0F);
   static final h STARDUST = new h("Stardust", 1)
      .size(0.016F, 0.028F)
      .life(0.8F, 1.8F)
      .launch(0.3F, 0.75F, 0.15F, 0.45F)
      .motion(0.25F, 2.4F, 0.12F)
      .spin(0.4F, 1.6F)
      .look(0.55F, 1.0F, 1.0F);
   static final h PETALS = new h("Petals", 2)
      .size(0.055F, 0.085F)
      .life(1.6F, 2.8F)
      .launch(0.25F, 0.55F, 0.45F, 0.9F)
      .motion(-0.35F, 1.1F, 0.55F)
      .spin(2.0F, 5.5F)
      .look(0.12F, 0.96F, 0.6F);
   static final List<h> ALL = List.of(MOTES, STARDUST, PETALS);
   static final h BLOOM = new h("Bloom", 0)
      .size(0.05F, 0.085F)
      .life(0.3F, 0.55F)
      .launch(0.0F, 0.05F, 0.05F, 0.2F)
      .motion(0.3F, 3.0F, 0.05F)
      .look(0.0F, 0.0F, 0.55F);
   final String name;
   final int shape;
   float sizeMin;
   float sizeMax;
   float lifeMin;
   float lifeMax;
   float outMin;
   float outMax;
   float upMin;
   float upMax;
   float rise;
   float drag;
   float sway;
   float spinMin;
   float spinMax;
   float whiteness;
   float opacity;
   float glow;

   private h(String var1, int var2) {
      this.name = var1;
      this.shape = var2;
   }

   static h byName(String var0) {
      for (h var2 : ALL) {
         if (var2.name.equals(var0)) {
            return var2;
         }
      }

      return MOTES;
   }

   static String[] names() {
      return ALL.stream().map(var0 -> var0.name).toArray(String[]::new);
   }

   private h size(float var1, float var2) {
      this.sizeMin = var1;
      this.sizeMax = var2;
      return this;
   }

   private h life(float var1, float var2) {
      this.lifeMin = var1;
      this.lifeMax = var2;
      return this;
   }

   private h launch(float var1, float var2, float var3, float var4) {
      this.outMin = var1;
      this.outMax = var2;
      this.upMin = var3;
      this.upMax = var4;
      return this;
   }

   private h motion(float var1, float var2, float var3) {
      this.rise = var1;
      this.drag = var2;
      this.sway = var3;
      return this;
   }

   private h spin(float var1, float var2) {
      this.spinMin = var1;
      this.spinMax = var2;
      return this;
   }

   private h look(float var1, float var2, float var3) {
      this.whiteness = var1;
      this.opacity = var2;
      this.glow = var3;
      return this;
   }
}
