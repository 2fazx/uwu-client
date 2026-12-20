package dev.uwuclient.en;

import dev.uwuclient.opt.EnumValues;

public final class h {
   private static final f[] DESIGNS = (f[])((f[])EnumValues.values(f.class));
   private final u studio = new u();
   private final h.j rigs = new h.j();

   public static int count() {
      return DESIGNS.length;
   }

   public static String label(int var0) {
      return DESIGNS[var0].label;
   }

   public static String family(int var0) {
      return DESIGNS[var0].family;
   }

   public static int accent(int var0) {
      return DESIGNS[var0].accent;
   }

   public static boolean tinted(int var0) {
      return true;
   }

   public void draw(dev.uwuclient.er.w var1, int var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      f var9 = DESIGNS[var2];
      a var10 = dev.uwuclient.eb.y.WINGS;
      t var11 = this.rigs.step(var9, var7, var8);
      this.studio.build(var9, var11.left, var11.right, 1.0F, var10.colour.get(), var10.glow.get().floatValue() * 0.8F, 0.0F, var11.time());
      this.studio.card(var1, var9, var3, var4, var5, var6, var7, var8);
   }

   static final class j {
      private final t[] rigs = new t[h.DESIGNS.length];
      private final float[] last = new float[h.DESIGNS.length];
      private final float[] pointed = new float[h.DESIGNS.length];
      private final t.u in = new t.u();

      t step(f var1, float var2, float var3) {
         int var4 = var1.ordinal();
         t var5 = this.rigs[var4];
         if (var5 == null) {
            var5 = this.rigs[var4] = new t();
            this.last[var4] = var3;
         }

         t.u var6 = this.in;
         var6.dt = Math.max(0.0F, Math.min(0.1F, var3 - this.last[var4]));
         this.last[var4] = var3;
         var6.restOpen = true;
         var6.kind = var1.kind;
         var6.ground = true;
         if (var2 > 0.5F && this.pointed[var4] <= 0.5F) {
            var5.act(t.b.FLAP, 0.9F);
         }

         this.pointed[var4] = var2;
         if (var6.dt > 0.0F) {
            var5.update(var6);
         }

         return var5;
      }
   }
}
