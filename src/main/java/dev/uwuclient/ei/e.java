package dev.uwuclient.ei;

final class e {
   static final float RADIUS = 5.2F;
   private static final float REACH = 2.6F;
   private static final float TAU = (float) (Math.PI * 2);
   private static final int CREAM = -2068;
   private static final int NIGHT = -15922666;
   private static final int EMBER = -19833;
   private b mesh;
   private e.m f;
   private e.j look;
   private int core;
   private int glow;
   private int second;
   private int ember;
   private int night;
   private float glowLight;
   private float reach;
   private float flash;
   private float placeX;
   private float placeY;
   private float placeZ;
   private float pending;
   private float pWidth;
   private float pReach;
   private float pCore;
   private float pGlow;
   private float pOpacity;
   private float pWhite;
   private int pCoreColour;
   private int pGlowColour;

   void build(b var1, h var2, e.m var3, e.j var4) {
      this.mesh = var1;
      this.f = var3;
      this.look = var4;
      var1.clear();
      if (!(var4.reveal <= 0.002F)) {
         int var5 = var4.colour | 0xFF000000;
         this.core = e.n.lerp(var5, -2068, 0.52F);
         this.glow = e.n.lerp(e.n.saturate(var5, 0.12F), -2068, 0.12F);
         this.second = e.n.lerp(e.n.hue(var5, 0.075F), -2068, 0.45F);
         this.ember = e.n.lerp(var5, -19833, 0.55F);
         this.night = e.n.lerp(-15922666, var5, 0.13F);
         this.flash = var4.flash * var4.flash;
         this.glowLight = (0.32F + 0.68F * var4.glow) * (1.0F + 0.45F * this.flash);
         this.reach = 2.6F * (0.42F + 0.7F * var4.glow) * (1.0F + 0.25F * this.flash);
         float var6 = 5.2F * var4.size;
         switch (var2) {
            case SERAPH:
               this.seraph(var6);
               break;
            case SIGIL:
               this.sigil(var6);
               break;
            case CROWN:
               this.crown(var6);
               break;
            case STARDUST:
               this.stardust(var6);
               break;
            case ECLIPSE:
               this.eclipse(var6);
               break;
            case FALLEN:
               this.fallen(var6);
         }
      }
   }

   private void seraph(float var1) {
      float var2 = this.look.time;
      float var3 = 0.93F + 0.07F * (float)Math.sin(var2 * 1.25F);
      float var4 = 0.3F * this.look.size;
      this.ring(
         var1,
         0.0F,
         72,
         (var4x, var5) -> {
            float var6 = glint(var4x, var2 * 1.05F) + 0.55F * glint(var4x, -var2 * 0.66F + 2.2F) + this.sweep(var4x) + var5;
            float var7 = 0.5F + 0.5F * (float)Math.sin(var4x + var2 * 0.35F);
            int var8 = e.n.lerp(this.core, this.second, 0.28F * var7);
            this.put(
               var4 * (1.0F + 0.12F * var6),
               this.reach * (1.0F + 0.3F * var6),
               0.95F + 0.45F * var6,
               this.glowLight * 0.62F * var3 * (0.9F + 0.6F * var6),
               1.0F,
               0.55F + 0.35F * Math.min(var6, 1.0F),
               var8,
               e.n.lerp(this.glow, this.second, 0.3F * var7)
            );
         }
      );
   }

   private void sigil(float var1) {
      float var2 = this.look.time;
      float var3 = this.look.size;
      this.ring(
         var1 * 0.74F,
         0.0F,
         64,
         (var3x, var4x) -> {
            float var5x = glint(var3x, -var2 * 1.4F) + this.sweep(var3x) + var4x;
            this.put(
               0.17F * var3 * (1.0F + 0.2F * var5x),
               this.reach * 0.75F * (1.0F + 0.4F * var5x),
               0.82F + 0.5F * var5x,
               this.glowLight * 0.42F * (0.75F + 0.8F * var5x),
               1.0F,
               0.45F + 0.4F * Math.min(var5x, 1.0F),
               this.core,
               this.glow
            );
         }
      );
      float var4 = var2 * 0.32F;

      for (int var5 = 0; var5 < 4; var5++) {
         float var6 = var5 * (float) (Math.PI * 2) / 4.0F + var4;
         float var7 = 0.5F + 0.5F * (float)Math.sin(var2 * 1.7F - var5 * (float) (Math.PI * 2) / 4.0F);
         float var8 = 0.56F;
         int var9 = var5;
         this.arc(
            var1,
            0.0F,
            var6 - var8,
            var6 + var8,
            14,
            (var5x, var6x) -> {
               float var7x = Math.min(var6x, 1.0F - var6x);
               float var8x = 0.45F + 0.55F * smooth(0.0F, 0.2F, var7x);
               float var9x = this.sweep(var5x) + 0.6F * glint(var5x, var6 + (var7 - 0.5F) * 0.6F) * var7;
               this.put(
                  0.27F * var3 * var8x * (1.0F + 0.15F * var9x),
                  this.reach * (1.0F + 0.35F * var9x),
                  (0.88F + 0.32F * var7 + 0.4F * var9x) * (0.75F + 0.25F * var8x),
                  this.glowLight * 0.6F * (0.8F + 0.45F * var7 + 0.6F * var9x),
                  1.0F,
                  0.5F + 0.3F * var7,
                  e.n.lerp(this.core, this.second, 0.18F * (var9 % 2)),
                  this.glow
               );
            }
         );
         float var10 = var6 + (float) (Math.PI / 4);
         float var11 = (float)Math.pow(0.5 + 0.5 * Math.sin(var2 * 2.2F - var5 * (float) (Math.PI * 2) / 4.0F - (float) (Math.PI / 4)), 4.0);
         float var12 = this.shown(var10 + this.f.spin);
         if (var12 > 0.01F) {
            this.dot(
               var1,
               0.0F,
               var10,
               0.3F * var3 * (0.8F + 0.4F * var11),
               this.reach * 0.8F * (1.0F + var11),
               (1.0F + 0.8F * var11) * var12,
               this.glowLight * 0.7F * (0.6F + var11) * var12,
               0.75F + 0.25F * var11,
               this.core,
               this.glow,
               0.35F + 0.55F * var11
            );
         }
      }
   }

   private void crown(float var1) {
      float var2 = this.look.time;
      float var3 = this.look.size;
      this.ring(
         var1,
         0.0F,
         72,
         (var3x, var4x) -> {
            float var5x = wave(var3x, var2);
            float var6x = 0.6F * var5x + this.sweep(var3x) + var4x;
            this.put(
               0.28F * var3 * (1.0F + 0.12F * var6x),
               this.reach * (1.0F + 0.4F * var6x),
               0.92F + 0.5F * var6x,
               this.glowLight * 0.55F * (0.85F + 0.8F * var6x),
               1.0F,
               0.5F + 0.35F * Math.min(var6x, 1.0F),
               this.core,
               this.glow
            );
         }
      );
      byte var4 = 10;

      for (int var5 = 0; var5 < var4; var5++) {
         float var6 = var5 * (float) (Math.PI * 2) / var4;
         float var7 = this.shown(var6 + this.f.spin);
         if (!(var7 <= 0.01F)) {
            boolean var8 = var5 % 2 == 0;
            float var9 = (var8 ? 2.6F : 1.55F) * var3 * smooth(0.0F, 1.0F, var7);
            float var10 = wave(var6, var2);
            float var11 = (0.85F + 0.6F * var10 + this.sweep(var6)) * var7;
            if (!this.mesh.begin(0, false, 0.0F)) {
               return;
            }

            for (int var12 = 0; var12 <= 4; var12++) {
               float var13 = var12 / 4.0F;
               float var14 = var1 + 0.25F * var3 * var13 * var13;
               float var15 = var11 * (1.0F - 0.35F * var13) + 0.5F * var10 * (float)Math.exp(-(var13 - 0.85F) * (var13 - 0.85F) / 0.04F) * var7;
               this.at(var14, var9 * var13, var6 + this.f.spin);
               this.emit(
                  0.3F * var3 * (1.0F - 0.9F * (float)Math.pow(var13, 0.9F)),
                  this.reach * 0.75F * (0.7F + 0.5F * var10),
                  var15,
                  this.glowLight * 0.7F * var15,
                  1.0F,
                  0.55F + 0.35F * var10,
                  e.n.lerp(this.core, this.second, 0.25F * var13),
                  this.glow
               );
            }

            this.mesh.end();
            if (var8) {
               this.dot(
                  var1 + 0.25F * var3,
                  var9 + 0.15F * var3,
                  var6,
                  0.15F * var3 * (0.7F + 0.6F * var10),
                  this.reach * 0.45F,
                  (0.6F + 0.8F * var10) * var7,
                  this.glowLight * 0.45F * (0.4F + var10) * var7,
                  0.6F,
                  this.core,
                  this.glow,
                  0.15F + 0.6F * var10
               );
            }
         }
      }
   }

   private void stardust(float var1) {
      float var2 = this.look.time;
      float var3 = this.look.size;
      this.ring(
         var1,
         0.0F,
         64,
         (var3x, var4x) -> {
            float var5x = 0.5F * glint(var3x, var2 * 0.5F) + this.sweep(var3x) + var4x;
            this.put(
               0.12F * var3 * (1.0F + 0.3F * var5x),
               this.reach * 0.8F * (1.0F + 0.4F * var5x),
               0.55F + 0.45F * var5x,
               this.glowLight * 0.34F * (0.8F + 0.8F * var5x),
               0.8F,
               0.4F + 0.3F * Math.min(var5x, 1.0F),
               this.core,
               this.glow
            );
         }
      );

      for (int var4 = 0; var4 < 26; var4++) {
         float var5 = hash(var4, 1) * (float) (Math.PI * 2) + var2 * (0.16F + 0.3F * hash(var4, 2)) + this.f.spin;
         float var6 = this.shown(var5);
         if (!(var6 <= 0.01F)) {
            float var7 = var1 * (0.88F + 0.24F * hash(var4, 3));
            float var8 = (hash(var4, 4) - 0.5F) * 1.5F * var3;
            float var9 = (float)Math.pow(0.5 + 0.5 * Math.sin(var2 * (1.1F + 2.4F * hash(var4, 5)) + hash(var4, 6) * (float) (Math.PI * 2)), 3.0);
            boolean var10 = var4 % 6 == 0;
            float var11 = (0.15F + 0.22F * hash(var4, 7)) * var3 * (var10 ? 1.35F : 1.0F);
            float var12 = (0.55F + 0.85F * var9 + (var10 ? 0.35F : 0.0F) + this.sweep(var5)) * var6;
            int var13 = e.n.lerp(this.core, hash(var4, 8) > 0.5F ? this.second : -2068, 0.35F);
            this.dot(
               var7,
               var8,
               var5 - this.f.spin,
               var11 * (0.75F + 0.45F * var9),
               this.reach * 0.55F * (0.7F + 0.6F * var9),
               var12,
               this.glowLight * 0.45F * var12,
               0.8F,
               var13,
               this.glow,
               var10 ? 0.25F + 0.75F * var9 : 0.3F * var9
            );
         }
      }
   }

   private void eclipse(float var1) {
      float var2 = this.look.time;
      float var3 = this.look.size;
      float var4 = 0.12F * var3;
      this.ring(
         var1 - 0.44F * var3,
         var4,
         64,
         (var3x, var4x) -> {
            float var5 = 0.6F * (glint(var3x, var2 * 0.4F + 1.2F) + glint(var3x, var2 * 0.4F + 1.2F + (float) Math.PI)) + this.sweep(var3x) + var4x;
            this.put(
               0.07F * var3,
               this.reach * 0.6F * (1.0F + 0.4F * var5),
               0.6F + 0.6F * var5,
               this.glowLight * 0.3F * (0.7F + var5),
               0.9F,
               0.5F,
               this.core,
               this.glow
            );
         }
      );
      this.ring(var1, 0.0F, 64, (var2x, var3x) -> {
         float var4x = this.sweep(var2x) + var3x;
         this.put(0.5F * var3, this.reach * 0.5F, 1.0F, this.glowLight * 0.12F * var4x, 1.0F, 0.0F, e.n.lerp(this.night, this.core, 0.12F * var4x), this.glow);
      });
      this.ring(
         var1 + 0.44F * var3,
         var4,
         72,
         (var3x, var4x) -> {
            float var5 = glint(var3x, var2 * 0.4F + 1.2F) + glint(var3x, var2 * 0.4F + 1.2F + (float) Math.PI) + this.sweep(var3x) + var4x;
            this.put(
               0.11F * var3 * (1.0F + 0.25F * var5),
               this.reach * 1.25F * (1.0F + 0.6F * var5),
               0.9F + 0.8F * var5,
               this.glowLight * 0.8F * (0.75F + 1.1F * var5),
               1.0F,
               0.6F + 0.3F * Math.min(var5, 1.0F),
               e.n.lerp(this.core, -2068, 0.2F),
               this.glow
            );
         }
      );
   }

   private void fallen(float var1) {
      float var2 = this.look.time;
      float var3 = this.look.size;

      for (int var4 = 0; var4 < 3; var4++) {
         float var5 = 0.5F + 0.5F * (float)Math.sin(var2 * 0.75F + var4 * 2.09F);
         float var6 = 0.4F * var3 * var5;
         float var7 = (0.18F * (float)Math.sin(var2 * 0.6F + var4 * 1.7F) - 0.12F) * var3;
         float var8 = 0.08F * (float)Math.sin(var2 * 0.5F + var4 * 2.6F);
         float var9 = var4 * (float) (Math.PI * 2) / 3.0F + 0.1F;
         float var10 = (var4 + 1) * (float) (Math.PI * 2) / 3.0F - 0.1F;
         float var11 = (var9 + var10) / 2.0F;
         this.arc(
            var1 + var6,
            var7,
            var9,
            var10,
            22,
            (var4x, var5x) -> {
               float var6x = Math.min(var5x, 1.0F - var5x);
               float var7x = 1.0F - smooth(0.0F, 0.12F, var6x);
               float var8x = this.sweep(var4x) + 0.35F * glint(var4x, var11 + 0.6F * (float)Math.sin(var2 * 0.4F));
               int var9x = e.n.lerp(this.core, e.n.lerp(this.ember, -2068, 0.3F), var7x);
               this.put(
                  0.3F * var3 * (0.75F + 0.25F * smooth(0.0F, 0.06F, var6x)),
                  this.reach * (1.0F + 0.35F * var7x + 0.3F * var8x),
                  0.88F + 0.42F * var7x + 0.4F * var8x,
                  this.glowLight * 0.55F * (0.8F + 0.7F * var7x + 0.6F * var8x),
                  1.0F,
                  0.35F + 0.3F * var7x,
                  var9x,
                  e.n.lerp(this.glow, this.ember, 0.6F * var7x)
               );
            },
            (var2x, var3x) -> var8 * (var3x - 0.5F) * 2.0F * var3
         );
      }

      for (int var12 = 0; var12 < 3; var12++) {
         float var13 = var12 * (float) (Math.PI * 2) / 3.0F;
         float var14 = this.shown(var13 + this.f.spin);

         for (int var15 = 0; var15 < 2; var15++) {
            float var16 = fract(var2 / 1.8F + var15 * 0.5F + var12 * 0.23F);
            float var17 = smooth(0.0F, 0.12F, var16) * (float)Math.pow(1.0F - var16, 1.5) * var14;
            if (!(var17 <= 0.01F)) {
               float var18 = (float)Math.sin(var16 * 5.0F + var12 + var15 * 2) * 0.35F * var3;
               this.dot(
                  var1 + 0.3F * var3 * var16,
                  (0.2F + 1.5F * var16) * var3,
                  var13 + var18 / var1,
                  0.13F * var3 * (1.0F - 0.6F * var16),
                  this.reach * 0.35F,
                  0.95F * var17,
                  this.glowLight * 0.4F * var17,
                  0.7F,
                  e.n.lerp(this.ember, -2068, 0.35F),
                  this.ember,
                  0.15F * var17
               );
            }
         }
      }
   }

   private void ring(float var1, float var2, int var3, e.a var4) {
      float var5 = drawn(this.look.reveal);
      if (var5 >= 0.999F) {
         if (this.mesh.begin(0, true, 0.0F)) {
            for (int var13 = 0; var13 < var3; var13++) {
               float var14 = var13 * (float) (Math.PI * 2) / var3;
               this.at(var1, var2, var14);
               var4.at(var14 - this.f.spin, 0.0F);
               this.flush();
            }

            this.mesh.end();
         }
      } else {
         float var6 = (float) Math.PI * var5;
         int var7 = Math.max(2, Math.round(var3 * var5) + 1);
         if (this.mesh.begin(0, false, 0.0F)) {
            for (int var8 = 0; var8 <= var7; var8++) {
               float var9 = (float)var8 / var7;
               float var10 = (float) Math.PI - var6 + 2.0F * var6 * var9;
               float var11 = Math.min(var9, 1.0F - var9) * 2.0F * var6;
               float var12 = 1.4F * (float)Math.exp(-var11 * var11 / 0.05F);
               this.at(var1, var2, var10);
               var4.at(var10 - this.f.spin, var12);
               this.flush();
            }

            this.mesh.end();
         }
      }
   }

   private void arc(float var1, float var2, float var3, float var4, int var5, e.g var6) {
      this.arc(var1, var2, var3, var4, var5, var6, null);
   }

   private void arc(float var1, float var2, float var3, float var4, int var5, e.g var6, e.c var7) {
      float var8 = this.f.spin;
      if (this.mesh.begin(0, false, 0.0F)) {
         boolean var9 = false;

         for (int var10 = 0; var10 <= var5; var10++) {
            float var11 = (float)var10 / var5;
            float var12 = var3 + (var4 - var3) * var11;
            float var13 = this.shown(var12 + var8);
            if (var13 <= 0.02F) {
               if (var9) {
                  this.mesh.end();
                  if (!this.mesh.begin(0, false, 0.0F)) {
                     return;
                  }

                  var9 = false;
               }
            } else {
               float var14 = var2 + (var7 == null ? 0.0F : var7.at(var12, var11));
               this.at(var1, var14, var12 + var8);
               var6.at(var12, var11);
               this.scaleLight(var13);
               this.flush();
               var9 = true;
            }
         }

         this.mesh.end();
      }
   }

   private void dot(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, int var10, float var11) {
      if (this.mesh.begin(1, false, Math.clamp(var11, 0.0F, 1.0F))) {
         this.at(var1, var2, var3 + this.f.spin);
         this.emit(var4, var5, var6, var7, var8, 0.75F, var9, var10);
         this.mesh.end();
      }
   }

   private void at(float var1, float var2, float var3) {
      float var4 = (float)Math.cos(var3);
      float var5 = (float)Math.sin(var3);
      float var6 = var1 * var4;
      float var7 = var1 * var5;
      e.m var8 = this.f;
      float var9 = var8.px;
      this.placeX = var8.cx + (var6 * var8.ax + var2 * var8.ux + var7 * var8.bx) * var9;
      this.placeY = var8.cy + (var6 * var8.ay + var2 * var8.uy + var7 * var8.by) * var9;
      this.placeZ = var8.cz + (var6 * var8.az + var2 * var8.uz + var7 * var8.bz) * var9;
   }

   private void put(float var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8) {
      this.pWidth = var1;
      this.pReach = var2;
      this.pCore = var3;
      this.pGlow = var4;
      this.pOpacity = var5;
      this.pWhite = var6;
      this.pCoreColour = var7;
      this.pGlowColour = var8;
      this.pending = 1.0F;
   }

   private void scaleLight(float var1) {
      this.pCore *= var1;
      this.pGlow *= var1;
      this.pWidth *= 0.4F + 0.6F * var1;
   }

   private void flush() {
      if (!(this.pending <= 0.0F)) {
         this.pending = 0.0F;
         this.emit(this.pWidth, this.pReach, this.pCore, this.pGlow, this.pOpacity, this.pWhite, this.pCoreColour, this.pGlowColour);
      }
   }

   private void emit(float var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8) {
      float var9 = this.f.px;
      float var10 = this.flash;
      this.mesh
         .point(
            this.placeX,
            this.placeY,
            this.placeZ,
            var1 * var9,
            var2 * var9,
            var3 * (1.0F + 0.2F * var10),
            var4,
            var5,
            Math.min(1.0F, var6 + 0.25F * var10),
            var7,
            var8
         );
   }

   private float shown(float var1) {
      float var2 = drawn(this.look.reveal);
      if (var2 >= 0.999F) {
         return 1.0F;
      } else {
         float var3 = Math.abs(wrap(var1 - (float) Math.PI));
         float var4 = (float) Math.PI * var2;
         return 1.0F - smooth(var4 - 0.05F, var4 + 0.2F, var3);
      }
   }

   private float sweep(float var1) {
      float var2 = this.look.flourish;
      if (var2 <= 0.001F) {
         return 0.0F;
      } else {
         float var3 = (1.0F - var2) * (float) Math.PI * 1.15F;
         float var4 = Math.abs(wrap(var1 + this.f.spin - (float) Math.PI));
         float var5 = var4 - var3;
         return 1.6F * var2 * (float)Math.exp(-var5 * var5 / 0.06F);
      }
   }

   private static float glint(float var0, float var1) {
      float var2 = wrap(var0 - var1);
      return (float)Math.exp(-var2 * var2 / 0.09F);
   }

   private static float wave(float var0, float var1) {
      return (float)Math.pow(0.5 + 0.5 * Math.cos(var0 - var1 * 1.6F), 5.0);
   }

   private static float drawn(float var0) {
      float var1 = Math.clamp(var0, 0.0F, 1.0F);
      return 1.0F - (1.0F - var1) * (1.0F - var1) * (1.0F - var1);
   }

   static float wrap(float var0) {
      var0 = (var0 + (float) Math.PI) % (float) (Math.PI * 2);
      if (var0 < 0.0F) {
         var0 += (float) (Math.PI * 2);
      }

      return var0 - (float) Math.PI;
   }

   static float smooth(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   private static float fract(float var0) {
      return var0 - (float)Math.floor(var0);
   }

   private static float hash(int var0, int var1) {
      int var2 = var0 * 668265261 + var1 * 374761393;
      var2 ^= var2 >>> 15;
      var2 *= 739982445;
      var2 ^= var2 >>> 12;
      var2 *= 695872825;
      var2 ^= var2 >>> 15;
      return (var2 & 65535) / 65535.0F;
   }

   private interface a {
      void at(float var1, float var2);
   }

   private interface c {
      float at(float var1, float var2);
   }

   private interface g {
      void at(float var1, float var2);
   }

   static final class j {
      int colour = -4222985;
      float glow = 0.7F;
      float size = 1.0F;
      float time;
      float reveal = 1.0F;
      float flash;
      float flourish;
   }

   static final class m {
      float cx;
      float cy;
      float cz;
      float ax = 1.0F;
      float ay;
      float az;
      float bx;
      float by;
      float bz = 1.0F;
      float ux;
      float uy = 1.0F;
      float uz;
      float px = 1.0F;
      float spin;

      void basis(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
         this.ax = var1;
         this.ay = var2;
         this.az = var3;
         this.ux = var4;
         this.uy = var5;
         this.uz = var6;
         this.bx = var7;
         this.by = var8;
         this.bz = var9;
      }
   }

   static final class n {
      private n() {
      }

      static int lerp(int var0, int var1, float var2) {
         var2 = Math.clamp(var2, 0.0F, 1.0F);
         int var3 = Math.round((var0 >>> 24 & 0xFF) + ((var1 >>> 24 & 0xFF) - (var0 >>> 24 & 0xFF)) * var2);
         int var4 = Math.round((var0 >>> 16 & 0xFF) + ((var1 >>> 16 & 0xFF) - (var0 >>> 16 & 0xFF)) * var2);
         int var5 = Math.round((var0 >>> 8 & 0xFF) + ((var1 >>> 8 & 0xFF) - (var0 >>> 8 & 0xFF)) * var2);
         int var6 = Math.round((var0 & 0xFF) + ((var1 & 0xFF) - (var0 & 0xFF)) * var2);
         return var3 << 24 | var4 << 16 | var5 << 8 | var6;
      }

      static int hue(int var0, float var1) {
         float[] var2 = hsv(var0);
         return rgb(var0 >>> 24, (var2[0] + var1 % 1.0F + 1.0F) % 1.0F, var2[1], var2[2]);
      }

      static int saturate(int var0, float var1) {
         float[] var2 = hsv(var0);
         return rgb(var0 >>> 24, var2[0], Math.clamp(var2[1] + var1, 0.0F, 1.0F), var2[2]);
      }

      static float[] hsv(int var0) {
         float var1 = (var0 >>> 16 & 0xFF) / 255.0F;
         float var2 = (var0 >>> 8 & 0xFF) / 255.0F;
         float var3 = (var0 & 0xFF) / 255.0F;
         float var4 = Math.max(var1, Math.max(var2, var3));
         float var5 = Math.min(var1, Math.min(var2, var3));
         float var6 = var4 - var5;
         float var7 = 0.0F;
         if (var6 > 1.0E-5F) {
            if (var4 == var1) {
               var7 = (var2 - var3) / var6 % 6.0F;
            } else if (var4 == var2) {
               var7 = (var3 - var1) / var6 + 2.0F;
            } else {
               var7 = (var1 - var2) / var6 + 4.0F;
            }

            var7 /= 6.0F;
            if (var7 < 0.0F) {
               var7++;
            }
         }

         return new float[]{var7, var4 <= 0.0F ? 0.0F : var6 / var4, var4};
      }

      static int rgb(int var0, float var1, float var2, float var3) {
         float var4 = var3 * var2;
         float var5 = var1 * 6.0F;
         float var6 = var4 * (1.0F - Math.abs(var5 % 2.0F - 1.0F));
         float var7;
         float var8;
         float var9;
         if (var5 < 1.0F) {
            var7 = var4;
            var8 = var6;
            var9 = 0.0F;
         } else if (var5 < 2.0F) {
            var7 = var6;
            var8 = var4;
            var9 = 0.0F;
         } else if (var5 < 3.0F) {
            var7 = 0.0F;
            var8 = var4;
            var9 = var6;
         } else if (var5 < 4.0F) {
            var7 = 0.0F;
            var8 = var6;
            var9 = var4;
         } else if (var5 < 5.0F) {
            var7 = var6;
            var8 = 0.0F;
            var9 = var4;
         } else {
            var7 = var4;
            var8 = 0.0F;
            var9 = var6;
         }

         float var10 = var3 - var4;
         return (var0 & 0xFF) << 24
            | Math.round((var7 + var10) * 255.0F) << 16
            | Math.round((var8 + var10) * 255.0F) << 8
            | Math.round((var9 + var10) * 255.0F);
      }
   }
}
