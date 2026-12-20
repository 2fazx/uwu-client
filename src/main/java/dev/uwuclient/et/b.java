package dev.uwuclient.et;

import java.util.List;

final class b {
   static final int ORB = 0;
   static final int SPARKLE = 1;
   static final int PETAL = 2;
   static final int FLAKE = 3;
   static final b MOTES = new b("Motes", 0)
      .density(1.0F)
      .size(0.03F, 0.065F)
      .life(9.0F, 18.0F)
      .fade(2.2F, 2.8F)
      .motion(0.13F, 0.08F, 0.045F, 0.05F)
      .look(0.32F, 0.95F, 1.0F);
   static final b STARDUST = new b("Stardust", 1)
      .density(1.4F)
      .size(0.02F, 0.04F)
      .life(5.0F, 11.0F)
      .fade(1.4F, 1.8F)
      .motion(0.05F, 0.025F, 0.0F, 0.02F)
      .spin(0.1F, 0.35F)
      .look(0.7F, 1.0F, 1.0F);
   static final b PETALS = new b("Petals", 2)
      .density(1.05F)
      .size(0.11F, 0.16F)
      .life(16.0F, 30.0F)
      .fade(1.2F, 1.5F)
      .motion(0.22F, 0.12F, -0.42F, 0.45F)
      .spin(1.2F, 3.2F)
      .falls(3.5F, 7.0F)
      .look(0.12F, 0.96F, 0.6F);
   static final b SNOW = new b("Snow", 3)
      .density(4.0F)
      .size(0.03F, 0.065F)
      .life(20.0F, 35.0F)
      .fade(1.0F, 1.2F)
      .motion(0.12F, 0.14F, -0.7F, 0.35F)
      .spin(0.2F, 0.9F)
      .falls(0.8F, 2.2F)
      .look(0.8F, 0.92F, 0.6F);
   static final List<b> ALL = List.of(MOTES, STARDUST, PETALS, SNOW);
   final String name;
   final int shape;
   float density;
   float sizeMin;
   float sizeMax;
   float lifeMin;
   float lifeMax;
   float fadeIn;
   float fadeOut;
   float wind;
   float wander;
   float rise;
   float breeze;
   float spinMin;
   float spinMax;
   boolean falls;
   float restMin;
   float restMax;
   float whiteness;
   float opacity;
   float glow;

   private b(String var1, int var2) {
      this.name = var1;
      this.shape = var2;
   }

   static b byName(String var0) {
      for (b var2 : ALL) {
         if (var2.name.equals(var0)) {
            return var2;
         }
      }

      return MOTES;
   }

   static String[] names() {
      return ALL.stream().map(var0 -> var0.name).toArray(String[]::new);
   }

   int index() {
      return ALL.indexOf(this);
   }

   private b density(float var1) {
      this.density = var1;
      return this;
   }

   private b size(float var1, float var2) {
      this.sizeMin = var1;
      this.sizeMax = var2;
      return this;
   }

   private b life(float var1, float var2) {
      this.lifeMin = var1;
      this.lifeMax = var2;
      return this;
   }

   private b fade(float var1, float var2) {
      this.fadeIn = var1;
      this.fadeOut = var2;
      return this;
   }

   private b motion(float var1, float var2, float var3, float var4) {
      this.wind = var1;
      this.wander = var2;
      this.rise = var3;
      this.breeze = var4;
      return this;
   }

   private b spin(float var1, float var2) {
      this.spinMin = var1;
      this.spinMax = var2;
      return this;
   }

   private b falls(float var1, float var2) {
      this.falls = true;
      this.restMin = var1;
      this.restMax = var2;
      return this;
   }

   private b look(float var1, float var2, float var3) {
      this.whiteness = var1;
      this.opacity = var2;
      this.glow = var3;
      return this;
   }
}
