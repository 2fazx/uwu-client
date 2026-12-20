package dev.uwuclient.ox;

import java.util.List;

final class a {
   static final a UWUCLIENT = new a("uwu client")
      .night(459800, 1575486, 3938159, 12733941)
      .day(3808392, 7029707, 13214706, 16762609)
      .nebula(2755435, 8003542, 14831090)
      .aurora(16734937, 6958079)
      .planet(2757222, 13213951, 16743136)
      .ring(9063423, 16743144)
      .light(-0.78F, 0.45F, 0.33F)
      .bodies(15261439, 16774139, 15590399)
      .clouds(14929919)
      .tint(new o.z(11832575, 0.4F, 0.55F, 1.8F, 0.0F, 0.12F, 0.06F));
   static final a NEBULA = new a("Nebula")
      .night(197658, 922950, 2829948, 8097023)
      .day(2437263, 5004495, 11122165, 14213375)
      .nebula(1055324, 4864728, 10389247)
      .aurora(9214975, 7027711)
      .planet(1450078, 11122943, 10469631)
      .ring(5991423, 13148415)
      .light(-0.7F, 0.5F, 0.4F)
      .bodies(14541823, 15988223, 14936319)
      .clouds(14081279)
      .tint(new o.z(9214975, 0.4F, 0.55F, 1.8F, 0.0F, 0.12F, 0.06F));
   static final a ECLIPSE = new a("Eclipse")
      .night(131334, 721944, 2755118, 16727435)
      .day(1706288, 3806288, 9058938, 16751816)
      .nebula(1704992, 6950730, 16727435)
      .aurora(16727406, 8002202)
      .planet(1181206, 4857682, 16734888)
      .ring(9055202, 16731540)
      .light(0.25F, 0.35F, -0.9F)
      .bodies(16770032, 16773366, 16113131)
      .clouds(15255772)
      .tint(new o.z(16727435, 0.4F, 0.55F, 1.8F, 0.0F, 0.12F, 0.06F));
   static final a DREAM = new a("Dream")
      .night(1182771, 3023976, 8018864, 16757734)
      .day(5916856, 10127080, 15779564, 16769266)
      .nebula(3811962, 10516712, 16757734)
      .aurora(16761576, 10139903)
      .planet(7692496, 16179967, 16765424)
      .ring(12890367, 16763116)
      .light(-0.62F, 0.5F, 0.55F)
      .bodies(15919871, 16775164, 16051455)
      .clouds(15785463)
      .tint(new o.z(12890367, 0.4F, 0.55F, 1.8F, 0.0F, 0.12F, 0.06F));
   static final List<a> ALL = List.of(UWUCLIENT, NEBULA, ECLIPSE, DREAM);
   final String name;
   int nightZenith;
   int nightMid;
   int nightHorizon;
   int nightGlow;
   int dayZenith;
   int dayMid;
   int dayHorizon;
   int dayGlow;
   int nebulaA;
   int nebulaB;
   int nebulaC;
   int auroraA;
   int auroraB;
   int planetA;
   int planetB;
   int planetRim;
   int ringA;
   int ringB;
   float lightX;
   float lightY;
   float lightZ;
   int star;
   int sun;
   int moon;
   int clouds;
   o.z tint;

   private a(String var1) {
      this.name = var1;
   }

   a in(o var1) {
      if (var1.original()) {
         return this;
      } else {
         a var2 = new a(this.name)
            .night(var1.carry(this.nightZenith), var1.carry(this.nightMid), var1.carry(this.nightHorizon), var1.carry(this.nightGlow))
            .day(var1.carry(this.dayZenith), var1.carry(this.dayMid), var1.carry(this.dayHorizon), var1.carry(this.dayGlow))
            .nebula(var1.carry(this.nebulaA), var1.carry(this.nebulaB), var1.carry(this.nebulaC))
            .aurora(var1.carry(this.auroraA), var1.carry(this.auroraB))
            .planet(var1.carry(this.planetA), var1.carry(this.planetB), var1.carry(this.planetRim))
            .ring(var1.carry(this.ringA), var1.carry(this.ringB))
            .bodies(var1.carry(this.star), var1.carry(this.sun), var1.carry(this.moon))
            .clouds(var1.carry(this.clouds))
            .tint(this.tint);
         var2.lightX = this.lightX;
         var2.lightY = this.lightY;
         var2.lightZ = this.lightZ;
         return var2;
      }
   }

   static a byName(String var0) {
      for (a var2 : ALL) {
         if (var2.name.equals(var0)) {
            return var2;
         }
      }

      return UWUCLIENT;
   }

   static String[] names() {
      return ALL.stream().map(var0 -> var0.name).toArray(String[]::new);
   }

   private a night(int var1, int var2, int var3, int var4) {
      this.nightZenith = var1;
      this.nightMid = var2;
      this.nightHorizon = var3;
      this.nightGlow = var4;
      return this;
   }

   private a day(int var1, int var2, int var3, int var4) {
      this.dayZenith = var1;
      this.dayMid = var2;
      this.dayHorizon = var3;
      this.dayGlow = var4;
      return this;
   }

   private a nebula(int var1, int var2, int var3) {
      this.nebulaA = var1;
      this.nebulaB = var2;
      this.nebulaC = var3;
      return this;
   }

   private a aurora(int var1, int var2) {
      this.auroraA = var1;
      this.auroraB = var2;
      return this;
   }

   private a planet(int var1, int var2, int var3) {
      this.planetA = var1;
      this.planetB = var2;
      this.planetRim = var3;
      return this;
   }

   private a ring(int var1, int var2) {
      this.ringA = var1;
      this.ringB = var2;
      return this;
   }

   private a light(float var1, float var2, float var3) {
      float var4 = (float)Math.sqrt(var1 * var1 + var2 * var2 + var3 * var3);
      this.lightX = var1 / var4;
      this.lightY = var2 / var4;
      this.lightZ = var3 / var4;
      return this;
   }

   private a bodies(int var1, int var2, int var3) {
      this.star = var1;
      this.sun = var2;
      this.moon = var3;
      return this;
   }

   private a clouds(int var1) {
      this.clouds = var1;
      return this;
   }

   private a tint(o.z var1) {
      this.tint = var1;
      return this;
   }
}
